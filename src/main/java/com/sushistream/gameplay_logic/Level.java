package com.sushistream.gameplay_logic;

// Import Packages:
import java.util.ArrayList;
import com.sushistream.*;

public class Level {
    private LevelID levelID;
    private ArrayList<String> wordList;
    private int timeLimitSeconds;
    private int maxFoodWaste;
    private ImageID character;
    private ImageID background;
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