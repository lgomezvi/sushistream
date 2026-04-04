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

    public Level(LevelID levelID, ArrayList<String> wordList, int timeLimitSeconds, int maxFoodWaste, ImageID character, ImageID background, SoundID music) {
        this.levelID = levelID;
        this.wordList = wordList;
        this.timeLimitSeconds = timeLimitSeconds;
        this.maxFoodWaste = maxFoodWaste;
        this.character = character;
        this.background = background;
        this.music = music;
    }

    public LevelID getLevelID() {
        return levelID;
    }
    
    public ArrayList<String> getWordList() {
        return wordList;
    }

    public int getTimeLimit() {
        return timeLimitSeconds;
    }

    public int getMaxFoodWaste() {
        return maxFoodWaste;
    }

    public ImageID getCharacter() {
        return character;
    }

    public ImageID getBackground() {
        return background;
    }

    public SoundID getMusic() {
        return music;
    }
}