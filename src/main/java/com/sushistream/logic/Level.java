package com.sushistream.logic;

// Import Packages:
import java.util.ArrayList;
import com.sushistream.*;

public class Level {
    private LevelID levelID;
    private ArrayList<String> wordList;
    private int timeLimitSeconds;
    private int maxFoodWaste;
    private AssetLibrary.ImageID character;
    private AssetLibrary.ImageID background;
    private AssetLibrary.SoundID music;

    public Level(LevelID levelID, ArrayList<String> wordList, int timeLimitSeconds, int maxFoodWaste, AssetLibrary.ImageID character, AssetLibrary.ImageID background, AssetLibrary.SoundID music) {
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

    public AssetLibrary.ImageID getCharacter() {
        return character;
    }

    public AssetLibrary.ImageID getBackground() {
        return background;
    }

    public AssetLibrary.SoundID getMusic() {
        return music;
    }
}