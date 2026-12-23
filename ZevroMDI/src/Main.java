import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.*;
import java.util.List;
import java.util.function.Consumer;

/** Zevro: game discovery app as a Swing MDI application. */
public class Main {
    static final String[] STATUS = {"Want to Play", "Playing", "Completed", "On Hold"};

    static class User {
        String name, email, password, genres = "", platforms = ""; boolean active = true;
        final Map<String, String> library = new LinkedHashMap<>();
        final Map<String, Integer> ratings = new HashMap<>();
        User(String n, String e, String p) { name = n; email = e; password = p; }
    }

    static final Map<String, User> USERS = new LinkedHashMap<>();
    static User user;
    static boolean admin;
    static JFrame frame;
    static final JDesktopPane desk = new JDesktopPane();
    static final Map<String, Runnable> refreshers = new HashMap<>();

    public static void main(String[] args) {
        User d = new User("Demo Player", "demo@zevro.app", "Demo@123");
        d.genres = "Action, RPG, Adventure"; d.platforms = "PC, PlayStation";
        d.library.put("elden_ring", "Completed"); d.library.put("god_of_war", "Completed"); d.library.put("cyberpunk_2077", "Playing");
        d.ratings.put("elden_ring", 5); d.ratings.put("god_of_war", 5); d.ratings.put("cyberpunk_2077", 4);
        USERS.put(d.email, d);
        SwingUtilities.invokeLater(() -> { if (login()) show(); else System.exit(0); });
    }

    // ---------- login / register ----------
    static boolean login() {
        JTextField email = new JTextField("demo@zevro.app", 20), name = new JTextField();
        JPasswordField pass = new JPasswordField("Demo@123");
        while (true) {
            Object[] form = {"Email", email, "Password", pass, "Name (only to register)", name,
                    "Demo: demo@zevro.app / Demo@123", "Admin: admin@zevro.app / Admin@123"};
            String[] buttons = {"Login", "Register", "Exit"};
            int c = JOptionPane.showOptionDialog(frame, form, "Zevro", JOptionPane.DEFAULT_OPTION,
                    JOptionPane.PLAIN_MESSAGE, null, buttons, buttons[0]);
            String e = email.getText().trim().toLowerCase(), p = new String(pass.getPassword());
            if (c == 0) {
                if (e.equals("admin@zevro.app") && p.equals("Admin@123")) { admin = true; user = null; return true; }
                User u = USERS.get(e);
                if (u != null && u.password.equals(p) && u.active) { admin = false; user = u; return true; }
                msg("Incorrect email or password.");
            } else if (c == 1) {
                if (!e.matches("\\S+@\\S+\\.\\S+") || p.length() < 8 || name.getText().isBlank()) msg("Enter a name, a valid email and a password of 8+ characters.");
                else if (USERS.containsKey(e) || e.equals("admin@zevro.app")) msg("That email is already used.");
                else { user = new User(name.getText().trim(), e, p); USERS.put(e, user); admin = false; return true; }
            } else return false;
        }
    }

    static void msg(String s) { JOptionPane.showMessageDialog(frame, s); }

    // ---------- main MDI frame ----------
    static void show() {
        if (frame != null) frame.dispose();
        desk.removeAll(); refreshers.clear();
        frame = new JFrame("Zevro - " + (admin ? "Admin" : user.name));
        JMenuBar bar = new JMenuBar();
        if (admin) {
            bar.add(menu("Admin", item("Dashboard", Main::dashboard), item("Users", Main::users), item("Game Catalog", Main::catalog)));
        } else {
            bar.add(menu("Games", item("For You", Main::recommendations), item("Discover", Main::discover), item("My Library", Main::library)));
            bar.add(menu("More", item("News", Main::news), item("Profile", Main::profile)));
        }
        bar.add(menu("Window", item("Cascade", Main::cascade), item("Tile", Main::tile),
                item("Close All", () -> { for (JInternalFrame f : desk.getAllFrames()) f.dispose(); })));
        bar.add(menu("Account", item("Logout", () -> { frame.setVisible(false); if (login()) show(); else System.exit(0); }),
                item("Exit", () -> System.exit(0))));
        frame.setJMenuBar(bar);
        frame.setContentPane(desk);
        frame.setSize(1100, 750);
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
        if (admin) dashboard(); else recommendations();
    }

    static JMenu menu(String name, JMenuItem... items) { JMenu m = new JMenu(name); for (JMenuItem i : items) m.add(i); return m; }
    static JMenuItem item(String name, Runnable r) { JMenuItem i = new JMenuItem(name); i.addActionListener(e -> r.run()); return i; }
    static JButton button(String name, Runnable r) { JButton b = new JButton(name); b.addActionListener(e -> r.run()); return b; }
    static JPanel row(Component... c) { JPanel p = new JPanel(new FlowLayout(FlowLayout.LEFT)); for (Component x : c) p.add(x); return p; }

    /** Opens one child window per title, or brings the open one to the front. */
    static void open(String title, Component top, Component center, Component bottom, Runnable refresh) {
        refresh.run();
        for (JInternalFrame f : desk.getAllFrames())
            if (f.getTitle().equals(title)) { try { f.setIcon(false); f.setSelected(true); } catch (Exception ignored) { } f.toFront(); return; }
        JInternalFrame f = new JInternalFrame(title, true, true, true, true);
        if (top != null) f.add(top, BorderLayout.NORTH);
        f.add(center);
        if (bottom != null) f.add(bottom, BorderLayout.SOUTH);
        refreshers.put(title, refresh);
        int n = desk.getAllFrames().length % 8;
        f.setBounds(20 + n * 28, 20 + n * 28, 720, 460);
        desk.add(f);
        f.setVisible(true);
        f.toFront();
    }

    static void refreshAll() { refreshers.values().forEach(Runnable::run); }

    static void cascade() {
        int n = 0;
        for (JInternalFrame f : desk.getAllFrames()) { restore(f); f.setBounds(n * 28, n * 28, 720, 460); f.toFront(); n++; }
    }

    static void tile() {
        JInternalFrame[] all = desk.getAllFrames();
        if (all.length == 0) return;
        int cols = (int) Math.ceil(Math.sqrt(all.length)), rows = (int) Math.ceil(all.length / (double) cols);
        int w = desk.getWidth() / cols, h = desk.getHeight() / rows;
        for (int i = 0; i < all.length; i++) { restore(all[i]); all[i].setBounds((i % cols) * w, (i / cols) * h, w, h); }
    }

    static void restore(JInternalFrame f) { try { f.setIcon(false); f.setMaximum(false); } catch (Exception ignored) { } }

    // ---------- tables ----------
    static DefaultTableModel model(String... cols) {
        return new DefaultTableModel(cols, 0) { public boolean isCellEditable(int r, int c) { return false; } };
    }

    static JTable table(DefaultTableModel m) {
        JTable t = new JTable(m);
        t.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        t.setRowHeight(24);
        return t;
    }

    static <T> void selected(JTable t, List<T> rows, Consumer<T> action) {
        int i = t.getSelectedRow();
        if (i < 0 || i >= rows.size()) msg("Select a row first."); else action.accept(rows.get(i));
    }

    // ---------- user windows ----------
    static void recommendations() {
        DefaultTableModel m = model("Game", "Match", "Why");
        JTable t = table(m);
        List<Data.Game> rows = new ArrayList<>();
        Runnable load = () -> {
            m.setRowCount(0); rows.clear();
            List<Data.Game> liked = Data.GAMES.stream().filter(g -> user.ratings.getOrDefault(g.id, 0) >= 4
                    || List.of("Playing", "Completed").contains(user.library.getOrDefault(g.id, ""))).toList();
            List<String> genres = Data.split(user.genres), platforms = Data.split(user.platforms);
            List<Object[]> scored = new ArrayList<>();
            for (Data.Game g : Data.GAMES) {
                int myRating = user.ratings.getOrDefault(g.id, 0);
                if (g.excluded || user.library.containsKey(g.id) || (myRating > 0 && myRating <= 2)) continue;
                long overlap = g.genreList().stream().filter(genres::contains).count();
                Data.Game best = null; double sim = 0;
                for (Data.Game l : liked) {
                    double s = g.genreList().stream().filter(l.genreList()::contains).count()
                            + 0.5 * Data.split(g.tags).stream().filter(Data.split(l.tags)::contains).count();
                    if (s / 4 > sim) { sim = s / 4; best = l; }
                }
                sim = Math.min(sim, 1);
                boolean onPlatform = Data.split(g.platforms).stream().anyMatch(platforms::contains);
                double score = Math.min(1, 0.55 * (genres.isEmpty() ? 0 : (double) overlap / genres.size())
                        + 0.55 * sim + (onPlatform ? 0.15 : 0) + 0.25 * g.rating / 5);
                String why = best != null && sim >= 0.3 ? "Because you liked " + best.title
                        : overlap > 0 ? "Matches your favorite genres"
                        : onPlatform ? "Available on your preferred platform" : "Popular on Zevro";
                scored.add(new Object[]{g, score, why});
            }
            scored.sort((a, b) -> Double.compare((double) b[1], (double) a[1]));
            for (Object[] s : scored.subList(0, Math.min(10, scored.size()))) {
                rows.add((Data.Game) s[0]);
                m.addRow(new Object[]{s[0], Math.round((double) s[1] * 100) + "%", s[2]});
            }
        };
        open("For You", null, new JScrollPane(t), row(button("View Details", () -> selected(t, rows, Main::details))), load);
    }

    static void discover() {
        JTextField search = new JTextField(18);
        TreeSet<String> genres = new TreeSet<>();
        Data.GAMES.forEach(g -> genres.addAll(g.genreList()));
        JComboBox<String> genre = new JComboBox<>();
        genre.addItem("All genres"); genres.forEach(genre::addItem);
        DefaultTableModel m = model("Game", "Genres", "Platforms", "Rating");
        JTable t = table(m);
        List<Data.Game> rows = new ArrayList<>();
        Runnable load = () -> {
            m.setRowCount(0); rows.clear();
            String q = search.getText().trim().toLowerCase(), gen = (String) genre.getSelectedItem();
            for (Data.Game g : Data.GAMES) {
                if (g.excluded || !g.title.toLowerCase().contains(q)) continue;
                if (!gen.equals("All genres") && !g.genreList().contains(gen)) continue;
                rows.add(g);
                m.addRow(new Object[]{g, g.genres, g.platforms, g.rating});
            }
        };
        search.addActionListener(e -> load.run());
        genre.addActionListener(e -> load.run());
        open("Discover", row(new JLabel("Search"), search, genre, button("Go", load)), new JScrollPane(t),
                row(button("View Details", () -> selected(t, rows, Main::details))), load);
    }

    static JTextArea text() {
        JTextArea a = new JTextArea();
        a.setEditable(false); a.setLineWrap(true); a.setWrapStyleWord(true);
        a.setMargin(new Insets(10, 10, 10, 10));
        return a;
    }

    static void details(Data.Game g) {
        JTextArea a = text();
        JComboBox<String> status = new JComboBox<>(STATUS);
        JComboBox<Integer> stars = new JComboBox<>(new Integer[]{1, 2, 3, 4, 5});
        stars.setSelectedItem(user.ratings.getOrDefault(g.id, 5));
        if (user.library.containsKey(g.id)) status.setSelectedItem(user.library.get(g.id));
        Runnable load = () -> {
            a.setText(g.title + "\n\n" + g.description + "\n\nGenres: " + g.genres + "\nTags: " + g.tags
                    + "\nPlatforms: " + g.platforms + "\nReleased: " + g.release + "\nDeveloper: " + g.developer
                    + "\nPublisher: " + g.publisher + "\nRAWG: " + g.rawg + "\nZevro users: " + g.rating + " (" + g.count + ")"
                    + "\nSteam: https://store.steampowered.com/app/" + g.steamId
                    + "\n\nIn library: " + user.library.getOrDefault(g.id, "No")
                    + "\nYour rating: " + (user.ratings.containsKey(g.id) ? user.ratings.get(g.id) + "/5" : "None"));
            a.setCaretPosition(0);
        };
        open(g.title, null, new JScrollPane(a), row(status,
                button("Save to Library", () -> { user.library.put(g.id, (String) status.getSelectedItem()); refreshAll(); }),
                stars, button("Rate", () -> { user.ratings.put(g.id, (Integer) stars.getSelectedItem()); refreshAll(); })), load);
    }

    static void library() {
        DefaultTableModel m = model("Game", "Status", "Your Rating");
        JTable t = table(m);
        List<Data.Game> rows = new ArrayList<>();
        Runnable load = () -> {
            m.setRowCount(0); rows.clear();
            for (Data.Game g : Data.GAMES) {
                if (!user.library.containsKey(g.id)) continue;
                rows.add(g);
                m.addRow(new Object[]{g, user.library.get(g.id), user.ratings.containsKey(g.id) ? user.ratings.get(g.id) : "-"});
            }
        };
        open("My Library", null, new JScrollPane(t), row(button("View Details", () -> selected(t, rows, Main::details)),
                button("Remove", () -> selected(t, rows, g -> { user.library.remove(g.id); refreshAll(); }))), load);
    }

    static void news() {
        DefaultListModel<Data.News> m = new DefaultListModel<>();
        JList<Data.News> list = new JList<>(m);
        JTextArea a = text();
        list.addListSelectionListener(e -> {
            Data.News n = list.getSelectedValue();
            a.setText(n == null ? "" : n.title + "\n" + n.category + " | " + n.source + "\n\n" + n.content);
        });
        JSplitPane split = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, new JScrollPane(list), new JScrollPane(a));
        split.setDividerLocation(300);
        open("News", null, split, null, () -> { m.clear(); Data.NEWS.stream().filter(n -> n.published).forEach(m::addElement); });
    }

    static void profile() {
        JTextField name = new JTextField(), genres = new JTextField(), platforms = new JTextField();
        JPasswordField pass = new JPasswordField();
        JPanel form = new JPanel(new GridLayout(0, 2, 8, 8));
        form.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        Object[][] fields = {{"Name", name}, {"Favorite genres (comma separated)", genres}, {"Platforms (comma separated)", platforms}, {"New password (optional)", pass}};
        for (Object[] f : fields) { form.add(new JLabel((String) f[0])); form.add((Component) f[1]); }
        JPanel wrap = new JPanel(new BorderLayout());
        wrap.add(form, BorderLayout.NORTH);
        open("Profile", null, wrap, row(button("Save", () -> {
            String p = new String(pass.getPassword());
            if (name.getText().isBlank() || (!p.isEmpty() && p.length() < 8)) { msg("Name is required; password needs 8+ characters."); return; }
            user.name = name.getText().trim();
            user.genres = String.join(", ", genres.getText().trim().split("\\s*,\\s*"));
            user.platforms = String.join(", ", platforms.getText().trim().split("\\s*,\\s*"));
            if (!p.isEmpty()) user.password = p;
            pass.setText("");
            refreshAll();
            msg("Saved.");
        })), () -> { name.setText(user.name); genres.setText(user.genres); platforms.setText(user.platforms); });
    }

    // ---------- admin windows ----------
    static void dashboard() {
        JTextArea a = text();
        open("Dashboard", null, a, null, () -> a.setText("Users: " + USERS.size()
                + "\nGames: " + Data.GAMES.size()
                + "\nHidden games: " + Data.GAMES.stream().filter(g -> g.excluded).count()
                + "\nFlagged games: " + Data.GAMES.stream().filter(g -> g.flagged).count()
                + "\nNews articles: " + Data.NEWS.size()));
    }

    static void users() {
        DefaultTableModel m = model("Name", "Email", "Status");
        JTable t = table(m);
        List<User> rows = new ArrayList<>();
        Runnable load = () -> {
            m.setRowCount(0); rows.clear();
            for (User u : USERS.values()) { rows.add(u); m.addRow(new Object[]{u.name, u.email, u.active ? "Active" : "Deactivated"}); }
        };
        open("Users", null, new JScrollPane(t), row(button("Activate / Deactivate",
                () -> selected(t, rows, u -> { u.active = !u.active; refreshAll(); }))), load);
    }

    static void catalog() {
        DefaultTableModel m = model("Game", "Visible", "Flag reason");
        JTable t = table(m);
        Runnable load = () -> {
            m.setRowCount(0);
            for (Data.Game g : Data.GAMES) m.addRow(new Object[]{g, g.excluded ? "No" : "Yes", g.flagged ? g.flagReason : ""});
        };
        open("Game Catalog", null, new JScrollPane(t), row(
                button("Hide / Show", () -> selected(t, Data.GAMES, g -> { g.excluded = !g.excluded; refreshAll(); })),
                button("Flag / Unflag", () -> selected(t, Data.GAMES, g -> {
                    if (g.flagged) g.flagged = false;
                    else {
                        String r = JOptionPane.showInputDialog(frame, "Reason");
                        if (r == null || r.isBlank()) return;
                        g.flagged = true; g.flagReason = r.trim();
                    }
                    refreshAll();
                }))), load);
    }
}
