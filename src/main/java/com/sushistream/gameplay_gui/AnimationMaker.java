package com.sushistream.gameplay_gui;

// Import Packages
import com.sushistream.*;
import com.sushistream.gameplay_logic.*;

import java.util.*;

/**
 * AnimationMaker makes all the animations and layered sprites for the gameplay graphical 
 * user interface. This class contains methods to create the character, timer and background 
 * for the game.
 * @see Character
 * @see ConveyorTimer
 * @see LayeredSprite
 * @author Anqi Wu
 */
public class AnimationMaker {

        /**
         * Creates all the sushi for the given level and returns a hash map of the created sushi
         * @param level The given level
         * @return The created sushi, with the associated word as a key
         */
        public HashMap<String, Sushi> makeAllSushi(Level level) {
                // Hash
                HashMap<String, Sushi> sushiBox = new HashMap<String, Sushi>();
                ArrayList<String> wordList = level.getWordList();

                Random randomGenerator = new Random();

                for(String word: wordList) {
                int sushi = randomGenerator.nextInt(5);
                int plateColour = randomGenerator.nextInt(5);
                ImageID sushiID;
                ImageID plateID;

                switch (sushi) {
                        case 0: sushiID = ImageID.SUSHI_EGG_1;
                                break;
                        case 1: sushiID = ImageID.SUSHI_INARI_1;
                                break;
                        case 2: sushiID = ImageID.SUSHI_OCTOPUS_1;
                                break;
                        case 3: sushiID = ImageID.SUSHI_SALMON_1;
                                break;
                        default: sushiID = ImageID.SUSHI_SHRIMP_1;
                                break;
                }

                switch (plateColour) {
                        case 0: plateID = ImageID.PLATE_RED_1;
                                break;
                        case 1: plateID = ImageID.PLATE_ORANGE_1;
                                break;
                        case 2: plateID = ImageID.PLATE_YELLOW_1;
                                break;
                        case 3: plateID = ImageID.PLATE_GREEN_1;
                                break;
                        default: plateID = ImageID.PLATE_BLUE_1;
                                break;
                }

                LayeredSprite tempSprite = new LayeredSprite();
                tempSprite.addSpriteLayer(SpriteLibrary.getSprite(plateID));
                tempSprite.addSpriteLayer(SpriteLibrary.getSprite(sushiID));

                sushiBox.put(word, new Sushi(tempSprite));
                }

                return sushiBox;
        }

        public Character createCharacter(Level level, ImageID accessory)
        {
                // Make Layered Sprite
                LayeredSprite charSprite = new LayeredSprite();
                
                // Add Character:
                charSprite.addSpriteLayer(SpriteLibrary.getSprite(level.getCharacter()));
                // Add Accessory:
                if (accessory != null) charSprite.addSpriteLayer(SpriteLibrary.getSprite(accessory));
                // Add Eating Overlay:
                charSprite.addSpriteLayer(SpriteLibrary.getSprite(ImageID.EATING_2));
                // Set Visibility of Eating to False Initially:
                charSprite.setVisibilityOfLayer(charSprite.getTotalLayersNum() - 1, false);

                // Make New Character:
                Character character = new Character(charSprite);
                
                // Return Character:
                return character;
        }

        public ConveyorTimer createTimer() {
                Sprite timerSprite = SpriteLibrary.getSprite(ImageID.TIMER_6);
                ConveyorTimer timer = new ConveyorTimer(timerSprite);

                return timer;
        }

        public LayeredSprite createBackground(Level level) {
                LayeredSprite backgroundSprite = new LayeredSprite();

                backgroundSprite.addSpriteLayer(SpriteLibrary.getSprite(level.getBackground()));
                backgroundSprite.addSpriteLayer(SpriteLibrary.getSprite(ImageID.CONVEYOR_BELT_1));

                return backgroundSprite;
        }
        }