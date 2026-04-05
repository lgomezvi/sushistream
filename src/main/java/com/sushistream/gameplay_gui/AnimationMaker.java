package com.sushistream.gameplay_gui;

// Import Packages
import com.sushistream.*;
import com.sushistream.gameplay_logic.*;
import java.util.*;

/**
 * AnimationMaker makes all the animations and layered sprites for the gameplay graphical 
 * user interface. This class contains methods to create all the sushi, and the character, 
 * timer and background for the game.
 * @see Sushi
 * @see Character
 * @see ConveyorTimer
 * @see LayeredSprite
 * @author Anqi Wu
 */
public class AnimationMaker {

        /**
         * Creates all the sushi for the given level and returns a hash map of the created 
         * sushi.
         * @param level The given level
         * @return The created sushi, with the associated word as a key
         * @see Sushi
         * @see Level
         */
        public HashMap<String, Sushi> makeAllSushi(Level level) {
                // Hash Map of Sushi:
                HashMap<String, Sushi> sushiBox = new HashMap<String, Sushi>();
                // Word List of Level:
                ArrayList<String> wordList = level.getWordList();

                // Create Random Number Generator:
                Random randomGenerator = new Random();

                // For Each Word:
                for (String word : wordList) {
                        // Get Random Sushi Asset:
                        int sushi = randomGenerator.nextInt(5);
                        // Get Random Plate Colour:
                        int plateColour = randomGenerator.nextInt(5);
                        // Temporary Sushi Asset Key:
                        ImageID sushiID;
                        // Temporary Plate Asset Key:
                        ImageID plateID;

                        // Set Sushi Asset By Number:
                        switch (sushi) {
                                case 0:
                                        // If 0: Egg Sushi
                                        sushiID = ImageID.SUSHI_EGG_1;
                                        break;
                                case 1:
                                        // If 1: Inari (Tofu) Sushi
                                        sushiID = ImageID.SUSHI_INARI_1;
                                        break;
                                case 2:
                                        // If 2: Octopus Sushi
                                        sushiID = ImageID.SUSHI_OCTOPUS_1;
                                        break;
                                case 3:
                                        // If 3: Salmon Sushi
                                        sushiID = ImageID.SUSHI_SALMON_1;
                                        break;
                                default:
                                        // If 4: Shrimp Sushi
                                        sushiID = ImageID.SUSHI_SHRIMP_1;
                                        break;
                        }

                        // Set Plate Colour Asset By Number:
                        switch (plateColour) {
                                case 0:
                                        // If 1: Red Plate
                                        plateID = ImageID.PLATE_RED_1;
                                        break;
                                case 1:
                                        // If 2: Orange Plate
                                        plateID = ImageID.PLATE_ORANGE_1;
                                        break;
                                case 2:
                                        // If 3: Yellow Plate
                                        plateID = ImageID.PLATE_YELLOW_1;
                                        break;
                                case 3:
                                        // If 4: Green Plate
                                        plateID = ImageID.PLATE_GREEN_1;
                                        break;
                                default:
                                        // If 5: Blue Plate
                                        plateID = ImageID.PLATE_BLUE_1;
                                        break;
                        }

                        // Create Temporary Layered Sprite:
                        LayeredSprite tempSprite = new LayeredSprite();
                        // Add Plate Sprite:
                        tempSprite.addSpriteLayer(SpriteLibrary.getSprite(plateID));
                        // Add Sushi Sprite:
                        tempSprite.addSpriteLayer(SpriteLibrary.getSprite(sushiID));
                        // Create Sushi and Add to Sushi Box:
                        sushiBox.put(word, new Sushi(tempSprite));
                }

                // Return All Created Sushi:
                return sushiBox;
        }

        /**
         * Creates a character for the given level with the given accessory asset key.
         * @param level The given level
         * @param accessory The given accessory
         * @return The character
         * @see Level
         * @see ImageID
         */
        public Character createCharacter(Level level, ImageID accessory) {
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

        /**
         * Creates a new conveyor belt timer
         * @return The conveyor belt timer
         * @see ConveyorTimer
         */
        public ConveyorTimer createTimer() {
                // Create Sprite:
                Sprite timerSprite = SpriteLibrary.getSprite(ImageID.TIMER_6);
                // Create Conveyor Timer:
                ConveyorTimer timer = new ConveyorTimer(timerSprite);

                // Return Conveyor Timer:
                return timer;
        }

        /**
         * Creates the background for the given level. Will create a layered sprite with the
         * background and conveyor belt assets together.
         * @param level The given level
         * @return The layered sprite of the background
         * @see LayeredSprite
         * @see Level
         */
        public LayeredSprite createBackground(Level level) {
                // Create Background Layered Sprite:
                LayeredSprite backgroundSprite = new LayeredSprite();

                // Add Background Sprite:
                backgroundSprite.addSpriteLayer(SpriteLibrary.getSprite(level.getBackground()));
                // Add Conveyor Belt Sprite:
                backgroundSprite.addSpriteLayer(SpriteLibrary.getSprite(ImageID.CONVEYOR_BELT_1));

                // Return Background Layered Sprite:
                return backgroundSprite;
        }
}