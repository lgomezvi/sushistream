package com.sushistream.logic;

// Import Packages:
import com.sushistream.*;
import java.io.File;
import java.net.URL;
import java.util.*;

public class LevelLibrary {
    private static ArrayList<Level> levels = new ArrayList<Level>();

    private static void loadLevel(LevelID level) {
        URL pathURL = LevelLibrary.class.getResource("/text/" + level.name() + ".txt");
        ArrayList<String> words = new ArrayList<String>();

        try {
            File file = new File(pathURL.toURI());
            Scanner scanner = new Scanner(file);

            while (scanner.hasNext()) words.add(scanner.next());

            scanner.close();
        }
        catch (Exception e) {
            System.out.println("Unable to load level file! " + level.name() + " " + e.getMessage());
        }

        if (level == LevelID.EASY) levels.add(new Level(level, words, 10, 5, AssetLibrary.ImageID.EASY_TANUKI_IDLE_2, AssetLibrary.ImageID.BACKGROUND_EASY_1, AssetLibrary.SoundID.EASY));
        else if (level == LevelID.MEDIUM) levels.add(new Level(level, words,8, 4, AssetLibrary.ImageID.MEDIUM_BEAR_IDLE_2, AssetLibrary.ImageID.BACKGROUND_MEDIUM_1, AssetLibrary.SoundID.MEDIUM));
        else levels.add(new Level(level, words, 6, 3, AssetLibrary.ImageID.HARD_CAT_IDLE_2, AssetLibrary.ImageID.BACKGROUND_HARD_1, AssetLibrary.SoundID.HARD));

        System.out.println("Success loading level: " + level);
    }

    public static void loadAll() {
        for (LevelID level : LevelID.values()) {
            loadLevel(level);
        }
    }

    public static Level getLevel(LevelID level) {
        if (level == LevelID.EASY)
            return levels.get(0);
        else if (level == LevelID.MEDIUM)
            return levels.get(1);
        else return levels.get(2);
    }
}
