package com.sushistream.gameplay_logic;

// Import Packages:
import com.sushistream.*;
import java.net.URL;
import java.util.*;

/**
 * Level Library is a static database that stores all the levels ({@link Level})for the game.
 * Contains a method to load all the levels into the database (which will read all the words from
 * the resoures folder and store them into the levels), and a method to get the level from a
 * LevelID key.
 * @see Level
 * @see LevelID
 * @author Anqi Wu
 */
public class LevelLibrary {
    // Library of Levels:
    private static HashMap<LevelID, Level> levels = new HashMap<LevelID, Level>();

    // Loads Level from Resources by Level ID Key:
    private static void loadLevel(LevelID level) {
        // Get Text Path as URL:
        URL pathURL = LevelLibrary.class.getResource("/text/" + level.name() + ".txt");
        // Make Array List of Words:
        ArrayList<String> words = new ArrayList<String>();

        try {
            // Try to Create Scanner from URL Path Stream:
            Scanner scanner = new Scanner(pathURL.openStream());

            // While More Lines: Add Word to Array List:
            while (scanner.hasNext()) words.add(scanner.next());

            // Close Scanner:
            scanner.close();
        }
        catch (Exception e) {
            // Error Message if Unable to Load Text:
            System.out.println("Unable to load level file! " + level.name() + " " + e.getMessage());
        }

        // If Load Easy: Create and Add Easy Level
        if (level == LevelID.EASY) levels.put(level, new Level(level, words, 10, 5, ImageID.EASY_TANUKI_IDLE_2, ImageID.BACKGROUND_EASY_1, SoundID.EASY));
        // If Load Medium: Create and Add Medium Level
        else if (level == LevelID.MEDIUM) levels.put(level, new Level(level, words,8, 4, ImageID.MEDIUM_BEAR_IDLE_2, ImageID.BACKGROUND_MEDIUM_1, SoundID.MEDIUM));
        // If Load Hard: Create and Add Hard Level
        else levels.put(level, new Level(level, words, 6, 3, ImageID.HARD_CAT_IDLE_2, ImageID.BACKGROUND_HARD_1, SoundID.HARD));
    }

    /**
     * Loads all words from the resources folder, creates all levels and stores it in this library.
     */
    public static void loadAll() {
        // For All Levels:
        for (LevelID level : LevelID.values()) {
            // Load Level:
            loadLevel(level);
        }
    }

    /**
     * Gets the level from this level library using the given key
     * @param level The key for the level
     * @return The level
     * @see LevelID
     */
    public static Level getLevel(LevelID level) {
        // Return Level:
        return levels.get(level);
    }
}
