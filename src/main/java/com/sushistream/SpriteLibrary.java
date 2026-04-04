package com.sushistream;

// Import Libraries
import java.awt.image.BufferedImage;
import java.util.HashMap;

/**
 * This SpriteLibrary class is a static database that contains all the Sprites to be used for the
 * game. This class contains methods to load all the sprites from the images in the AssetLibrary
 * by chopping up their frames, and a method to get a specific Sprite from the database using an 
 * ImageID enumeration key.
 * @see Sprite
 * @see ImageID
 * @author Anqi Wu
 */
public class SpriteLibrary {
    // Sprite Hash Map Library:
    private static HashMap <ImageID, Sprite> spriteLibrary = new HashMap <ImageID, Sprite>();

    // Loads A Sprite from Given Key into Library:
    private static void addSprite(ImageID key) {
        // Convert Key Info into Number of Frames:
        String id = key.name();
        char totalFramesChar = id.charAt(id.length() - 1);
        int totalFrames = ((int) totalFramesChar) - 48;

        // Get Spread Sheet:
        BufferedImage spriteSheet = AssetLibrary.getImage(key);

        // Get Spreadsheet Dimensions:
        int width = spriteSheet.getWidth();
        int height = spriteSheet.getHeight();

        // Determine Width of Each Frame:
        int frameWidth = (int) width/totalFrames;

        // Create New Sprite:
        Sprite newAnimation = new Sprite();
        // Stores Temporary Frames:
        BufferedImage tempFrame;

        // Add Each Frame to Sprite:
        for (int i = 0; i < totalFrames; i++) {
            tempFrame = spriteSheet.getSubimage(i * frameWidth, 0, frameWidth, height);
            newAnimation.addFrame(tempFrame);
        }

        // Add Sprite to Library:
        spriteLibrary.put(key, newAnimation);
    }

    /**
     * Loads all the image assets stored in the asset library as sprites (cuts sprite
     * sheets and stores them as sprite frames) and stores them in this sprite library
     */
    public static void loadAll() {
        // Adds Sprite for Each Image Asset:
        for (ImageID spriteSheet : ImageID.values()) {
            addSprite(spriteSheet);
        }
    }

    /**
     * Gets a sprite from this library with the given image key of the sprite from the asset library
     * @param key The key of the sprite
     * @return The sprite
     */
    public static Sprite getSprite(ImageID key) {
        // Return Copy of Sprite:
        return new Sprite(spriteLibrary.get(key));
    }
}
