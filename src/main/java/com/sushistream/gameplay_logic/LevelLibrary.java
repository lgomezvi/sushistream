package com.sushistream.gameplay_logic;

// Import Packages:
import com.sushistream.*;
import java.net.URL;
import java.util.*;

public class LevelLibrary {
    private static HashMap<LevelID, Level> levels = new HashMap<LevelID, Level>();

    private static void loadLevel(LevelID level) {
        URL pathURL = LevelLibrary.class.getResource("/text/" + level.name() + ".txt");
        ArrayList<String> words = new ArrayList<String>();

        try {
            Scanner scanner = new Scanner(pathURL.openStream());

            while (scanner.hasNext()) words.add(scanner.next());

            scanner.close();
        }
        catch (Exception e) {
            System.out.println("Unable to load level file! " + level.name() + " " + e.getMessage());
        }

        if (level == LevelID.EASY) levels.put(level, new Level(level, words, 10, 5, ImageID.EASY_TANUKI_IDLE_2, ImageID.BACKGROUND_EASY_1, SoundID.EASY));
        else if (level == LevelID.MEDIUM) levels.put(level, new Level(level, words,8, 4, ImageID.MEDIUM_BEAR_IDLE_2, ImageID.BACKGROUND_MEDIUM_1, SoundID.MEDIUM));
        else levels.put(level, new Level(level, words, 6, 3, ImageID.HARD_CAT_IDLE_2, ImageID.BACKGROUND_HARD_1, SoundID.HARD));
    }

    public static void loadAll() {
        for (LevelID level : LevelID.values()) {
            loadLevel(level);
        }
    }

    public static Level getLevel(LevelID level) {
        return levels.get(level);
    }
}
