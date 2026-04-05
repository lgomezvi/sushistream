package com.sushistream.gameplay_logic;

// Import Packages:
import java.util.ArrayList;
import com.sushistream.*;

/**
 * Level represents a level which contains all the information required to configure a level of 
 * the game. Contains a constructor to create a new level, which will store the level ID, 
 * @see LevelID
 * @see ImageID
 * @see SoundID
 * @author Anqi Wu
 */
public class Level {
    // Level ID:
    private LevelID levelID;
    // Word List:
    private ArrayList<String> wordList;
    // Time Limit in Seconds:
    private int timeLimitSeconds;
    // Maximum Food Waste Strikes:
    private int maxFoodWaste;
    // Character Asset Key:
    private ImageID character;
    // Background Asset Key:
    private ImageID background;
    // Music Asset Key:
    private SoundID music;

    /**
     * Constructs a new level with the given information
     * @param levelID The level key
     * @param wordList The word list
     * @param timeLimitSeconds The time limit of each word in seconds
     * @param maxFoodWaste The maximum food waste strikes
     * @param character The character asset key
     * @param background The background asset key
     * @param music The music asset key
     */
    public Level(LevelID levelID, ArrayList<String> wordList, int timeLimitSeconds, int maxFoodWaste, ImageID character, ImageID background, SoundID music) {
        // Set Level ID:
        this.levelID = levelID;
        // Set Word List:
        this.wordList = wordList;
        // Set Word Time Limit in Seconds:
        this.timeLimitSeconds = timeLimitSeconds;
        // Set Maximum Food Waste Strikes:
        this.maxFoodWaste = maxFoodWaste;
        // Set Character Asset:
        this.character = character;
        // Set Background Asset:
        this.background = background;
        // Set Music Asset:
        this.music = music;
    }

    /**
     * Gets the level ID for this level
     * @return The level ID
     */
    public LevelID getLevelID() {
        // Return Level ID:
        return levelID;
    }
    
    /**
     * Gets the word list for this level
     * @return The word list
     */
    public ArrayList<String> getWordList() {
        // Return Word List:
        return wordList;
    }

    /**
     * Gets the time limit for this level in seconds
     * @return The time limit in seconds
     */
    public int getTimeLimit() {
        // Return Time Limit:
        return timeLimitSeconds;
    }

    /**
     * Gets the maximum food waste strikes for this level
     * @return The maximum food waste strikes
     */
    public int getMaxFoodWaste() {
        // Return Maximum Food Waste Strikes:
        return maxFoodWaste;
    }

    /**
     * Gets the character asset key for this level
     * @return The character asset key
     * @see ImageID
     */
    public ImageID getCharacter() {
        // Return Character Asset Key:
        return character;
    }

    /**
     * Gets the background asset key for this level
     * @return The background asset key
     * @see ImageID
     */
    public ImageID getBackground() {
        // Return Background Asset Key:
        return background;
    }

    /**
     * Gets the music asset key for this level
     * @return The music asset key
     * @see SoundID
     */
    public SoundID getMusic() {
        // Return Music Asset Key:
        return music;
    }
}