package com.sushistream.gameplay_gui;

// Import Packages
import com.sushistream.*;
import com.sushistream.logic.*;
import java.util.*;

public class AnimationMaker {
    public HashMap<String, Sushi> makeAllSushi(Level level) {
        HashMap<String, Sushi> sushiBox = new HashMap<String, Sushi>();
        ArrayList<String> wordList = level.getWordList();

        Random randomGenerator = new Random();

        for(String word: wordList) {
            int sushi = randomGenerator.nextInt(5);
            int plateColour = randomGenerator.nextInt(5);
            AssetLibrary.ImageID sushiID;
            AssetLibrary.ImageID plateID;

            switch (sushi) {
                case 0: sushiID = AssetLibrary.ImageID.SUSHI_EGG_1;
                        break;
                case 1: sushiID = AssetLibrary.ImageID.SUSHI_INARI_1;
                        break;
                case 2: sushiID = AssetLibrary.ImageID.SUSHI_OCTOPUS_1;
                        break;
                case 3: sushiID = AssetLibrary.ImageID.SUSHI_SALMON_1;
                        break;
                default: sushiID = AssetLibrary.ImageID.SUSHI_SHRIMP_1;
                        break;
            }

            switch (plateColour) {
                case 0: plateID = AssetLibrary.ImageID.PLATE_RED_1;
                        break;
                case 1: plateID = AssetLibrary.ImageID.PLATE_ORANGE_1;
                        break;
                case 2: plateID = AssetLibrary.ImageID.PLATE_YELLOW_1;
                        break;
                case 3: plateID = AssetLibrary.ImageID.PLATE_GREEN_1;
                        break;
                default: plateID = AssetLibrary.ImageID.PLATE_BLUE_1;
                        break;
            }

            LayeredSprite tempSprite = new LayeredSprite();
            tempSprite.addSpriteLayer(SpriteLibrary.getSprite(plateID));
            tempSprite.addSpriteLayer(SpriteLibrary.getSprite(sushiID));

            sushiBox.put(word, new Sushi(tempSprite));
        }

        return sushiBox;
    }

    public Character createCharacter(Level level)
    {
        LayeredSprite charSprite = new LayeredSprite();
        
        charSprite.addSpriteLayer(SpriteLibrary.getSprite(level.getCharacter()));
        charSprite.addSpriteLayer(SpriteLibrary.getSprite(AssetLibrary.ImageID.EATING_2));
        charSprite.setVisibilityOfLayer(charSprite.getTotalLayersNum() - 1, false);

        Character character = new Character(charSprite);
        
        return character;
    }

    public ConveyorTimer createTimer() {
        Sprite timerSprite = SpriteLibrary.getSprite(AssetLibrary.ImageID.TIMER_6);
        ConveyorTimer timer = new ConveyorTimer(timerSprite);

        return timer;
    }

    public LayeredSprite createBackground(Level level) {
        LayeredSprite backgroundSprite = new LayeredSprite();

        backgroundSprite.addSpriteLayer(SpriteLibrary.getSprite(level.getBackground()));
        backgroundSprite.addSpriteLayer(SpriteLibrary.getSprite(AssetLibrary.ImageID.CONVEYOR_BELT_1));

        return backgroundSprite;
    }
}