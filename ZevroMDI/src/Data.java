import java.util.*;

/** In-memory data, generated from the Flutter mock files. */
class Data {
    static final List<Game> GAMES = new ArrayList<>();
    static final List<News> NEWS = new ArrayList<>();

    static class Game {
        String id, title, description, genres, tags, platforms, release, developer, publisher, flagReason;
        double rawg, rating; int count, steamId; boolean flagged, excluded;
        List<String> genreList() { return split(genres); }
        public String toString() { return title; }
    }

    static class News {
        String title, category, source, content; boolean published;
        News(String t, String c, String s, String body, boolean p) { title = t; category = c; source = s; content = body; published = p; }
        public String toString() { return title; }
    }

    static List<String> split(String s) { return s.isEmpty() ? new ArrayList<>() : Arrays.asList(s.split(", ")); }

    private static void g(String id, String title, String desc, String genres, String tags, String platforms, String release,
                          String dev, String pub, double rawg, double avg, int count, int steamId, boolean flagged, String reason) {
        Game x = new Game();
        x.id = id; x.title = title; x.description = desc; x.genres = genres; x.tags = tags; x.platforms = platforms;
        x.release = release; x.developer = dev; x.publisher = pub; x.rawg = rawg; x.rating = avg; x.count = count;
        x.steamId = steamId; x.flagged = flagged; x.flagReason = reason;
        GAMES.add(x);
    }

    static {
        g("elden_ring","Elden Ring","Rise, Tarnished, and explore the Lands Between in a vast open world full of dangerous bosses, hidden dungeons and strange allies. Build your character your way and take on challenges at your own pace.","Action, RPG, Adventure","Open World, Souls-like, Fantasy, Singleplayer","PC, PlayStation, Xbox","2022-02-25","FromSoftware","Bandai Namco",4.4,4.8,1284,1245620,false,"");
        g("rdr2","Red Dead Redemption 2","Follow Arthur Morgan and the Van der Linde gang as they run from the law across a living, breathing American frontier. A slow, story-rich western with a huge open world.","Action, Adventure","Open World, Western, Story Rich, Singleplayer","PC, PlayStation, Xbox","2018-10-26","Rockstar Games","Rockstar Games",4.6,4.8,1102,1174180,false,"");
        g("god_of_war","God of War","Kratos and his son Atreus travel through Norse realms in a personal, cinematic adventure with weighty combat. A story about fatherhood wrapped in mythology.","Action, Adventure","Mythology, Story Rich, Hack and Slash, Singleplayer","PC, PlayStation","2018-04-20","Santa Monica Studio","Sony Interactive Entertainment",4.6,4.7,987,1593500,false,"");
        g("cyberpunk_2077","Cyberpunk 2077","Play as V, a mercenary chasing a one-of-a-kind implant in the neon-lit sprawl of Night City. Mix gunplay, hacking and melee in a branching story.","Action, RPG, Shooter","Open World, Sci-fi, Futuristic, Singleplayer","PC, PlayStation, Xbox","2020-12-10","CD PROJEKT RED","CD PROJEKT RED",4.1,4.1,1530,1091500,false,"");
        g("witcher_3","The Witcher 3: Wild Hunt","Hunt monsters and search for your adopted daughter as Geralt of Rivia in a huge, choice-driven fantasy world. Known for its side quests as much as its main story.","RPG, Adventure, Action","Open World, Fantasy, Story Rich, Singleplayer","PC, PlayStation, Xbox, Nintendo Switch","2015-05-19","CD PROJEKT RED","CD PROJEKT RED",4.7,4.9,1744,292030,false,"");
        g("hogwarts_legacy","Hogwarts Legacy","Attend Hogwarts as a student with a rare gift in the 1800s wizarding world. Learn spells, brew potions and explore the castle and its surroundings.","RPG, Action, Adventure","Open World, Fantasy, Magic, Singleplayer","PC, PlayStation, Xbox, Nintendo Switch","2023-02-10","Avalanche Software","Warner Bros. Games",4.0,4.2,812,990080,false,"");
        g("hades","Hades","Fight your way out of the Underworld as Zagreus in a fast roguelike where every escape attempt adds to the story. Tight combat and a huge cast of characters.","Action, Indie, RPG","Roguelike, Mythology, Fast-Paced, Singleplayer","PC, PlayStation, Xbox, Nintendo Switch","2020-09-17","Supergiant Games","Supergiant Games",4.4,4.7,903,1145360,false,"");
        g("stardew_valley","Stardew Valley","Inherit a run-down farm and turn it into a home. Grow crops, raise animals, mine caves and get to know the townsfolk at a relaxed pace.","Simulation, RPG, Indie","Farming, Relaxing, Pixel Graphics, Co-op","PC, PlayStation, Xbox, Nintendo Switch, Mobile","2016-02-26","ConcernedApe","ConcernedApe",4.4,4.8,1210,413150,false,"");
        g("hollow_knight","Hollow Knight","Descend into the ruined insect kingdom of Hallownest in a hand-drawn side-scrolling adventure. Explore connected caverns, learn abilities and face tough bosses.","Platformer, Action, Indie, Adventure","Metroidvania, Atmospheric, Hand-drawn, Singleplayer","PC, PlayStation, Xbox, Nintendo Switch","2017-02-24","Team Cherry","Team Cherry",4.4,4.7,780,367520,false,"");
        g("baldurs_gate_3","Baldur's Gate 3","Gather a party and face a mind-flayer threat in a deep turn-based role-playing game. Your choices change the story, and almost every problem has several solutions.","RPG, Strategy, Adventure","Turn-Based, Fantasy, Co-op, Story Rich","PC, PlayStation, Xbox","2023-08-03","Larian Studios","Larian Studios",4.5,4.9,1650,1086940,false,"");
        g("sekiro","Sekiro: Shadows Die Twice","Play as a shinobi in a reimagined Sengoku Japan. Focus on precise sword duels, stealth and a grappling hook in a demanding action game.","Action, Adventure","Souls-like, Samurai, Difficult, Singleplayer","PC, PlayStation, Xbox","2019-03-22","FromSoftware","Activision",4.4,4.5,690,814380,false,"");
        g("celeste","Celeste","Help Madeline climb a mountain in a tight, hard platformer with a kind story. Short levels, generous assist options and a great soundtrack.","Platformer, Indie","Precision, Pixel Graphics, Story Rich, Singleplayer","PC, PlayStation, Xbox, Nintendo Switch","2018-01-25","Maddy Makes Games","Maddy Makes Games",4.3,4.6,540,504230,true,"Missing cover image");
        g("portal_2","Portal 2","Use a portal gun to solve physics puzzles inside a decaying research facility. Funny writing, clever level design and a co-op mode for two.","Puzzle, Adventure","Co-op, Sci-fi, Funny, First-Person","PC","2011-04-18","Valve","Valve",4.6,4.8,990,620,false,"");
        g("doom_eternal","DOOM Eternal","Rip and tear through demons in a very fast first-person shooter. Keep moving, switch weapons often and manage your ammo and health through combat.","Shooter, Action","Fast-Paced, Gore, Sci-fi, Singleplayer","PC, PlayStation, Xbox, Nintendo Switch","2020-03-20","id Software","Bethesda Softworks",4.4,4.4,610,782330,false,"");
        g("forza_horizon_5","Forza Horizon 5","Race through a large, colourful open world inspired by Mexico. Pick from hundreds of cars and join road races, off-road events and seasonal challenges.","Racing, Simulation","Open World, Cars, Multiplayer, Relaxing","PC, Xbox","2021-11-09","Playground Games","Xbox Game Studios",4.2,4.3,420,1551360,false,"");
        g("resident_evil_4","Resident Evil 4","Leon S. Kennedy travels to a remote village to rescue the president's daughter. A modern remake of a survival horror classic with tense, close-quarters combat.","Horror, Action, Shooter","Survival Horror, Remake, Third-Person, Singleplayer","PC, PlayStation, Xbox","2023-03-24","Capcom","Capcom",4.5,4.6,730,2050650,false,"");
        g("civilization_6","Sid Meier's Civilization VI","Build an empire from the stone age to the space age. Expand your cities, manage your people and choose between science, culture, religion or conquest.","Strategy, Simulation","Turn-Based, 4X, History, Multiplayer","PC, PlayStation, Xbox, Nintendo Switch, Mobile","2016-10-21","Firaxis Games","2K",4.0,4.2,510,289070,true,"Incorrect genres");
        g("street_fighter_6","Street Fighter 6","A modern fighting game with a single-player World Tour mode, ranked online battles and a roster of classic and new fighters. Easy control options help new players get started.","Fighting, Action","Competitive, Multiplayer, 2D Fighter, Local Play","PC, PlayStation, Xbox","2023-06-02","Capcom","Capcom",4.1,4.1,360,1364780,false,"");
        NEWS.add(new News("Why Roguelikes Keep Winning Players Over","Features","Pixel Chronicle","Roguelikes have moved from a niche corner to the mainstream. Short runs mean you can play for twenty minutes or two hours, and every attempt feels a little different.\n\nProgress also carries over between runs, so even a failed attempt teaches you something or unlocks a new option. That loop is a big reason players keep coming back.\n\nIf you are new to the genre, start with a game that offers assist options and a clear story reason to try again.",true));
        NEWS.add(new News("Open-World RPGs to Play This Winter","Guides","Joystick Daily","When the weather turns cold, a large open-world role-playing game is hard to beat. These worlds reward curiosity and let you play at your own speed.\n\nLook for games with strong side quests, since those often end up being the most memorable parts. Also check how much the game respects your time, with fast travel and clear quest logs.\n\nPick one, clear your schedule and enjoy the trip.",true));
        NEWS.add(new News("Cozy Games: Small Worlds, Big Audiences","Features","Save Point","Cozy games focus on comfort. There is little pressure, no real way to lose and plenty of small goals to enjoy.\n\nMany players say these games help them wind down after a busy day. Developers are responding with gentle pacing, soft art and friendly characters.\n\nIf you like to plan, grow and decorate, this is a good place to start.",true));
        NEWS.add(new News("How to Build a Backlog You Will Actually Finish","Guides","Level Up Weekly","A big backlog can feel like homework. The fix is to keep it small and honest.\n\nPick two or three games you really want to play, move the rest to a wishlist and set a loose order. Finishing a short game first can give you a boost.\n\nIt is fine to drop a game that is not working for you. Your time is the real budget.",true));
        NEWS.add(new News("Strategy Games Are Getting Friendlier","Opinion","Pixel Chronicle","Strategy games used to ask a lot of new players. Today many include guided tutorials, advisors and adjustable difficulty.\n\nThat makes it easier to learn the systems without feeling lost. Turn-based games in particular let you take your time and think through each move.\n\nIf you tried the genre years ago and bounced off, it may be worth another look.",true));
        NEWS.add(new News("Action RPG Roundup for Newcomers","Guides","Joystick Daily","Action RPGs mix fast combat with character growth. They can look intimidating, but many offer ways to tune the challenge.\n\nChoose a game with a clear tutorial and a build system you can change as you go. Do not be afraid to experiment.\n\nMost of all, play the way that feels fun to you.",true));
        NEWS.add(new News("The Return of Short Games","Features","Save Point","Not every game needs a hundred hours. Shorter games respect busy schedules and often have a tighter story.\n\nPlayers also finish them, which feels good. Many short games are easy to replay, too.\n\nExpect to see more of them in the coming year.",true));
        NEWS.add(new News("Draft: Racing Games Without the Grind","Guides","Level Up Weekly","This article is unpublished and should never appear in the user news feed.",false));
    }
}
