package com.sushistream;

// Import Libraries
import java.awt.image.BufferedImage;
import java.util.HashMap;

/**
 * This SpriteLibrary class is a static database that contains all the Sprites to be used for the
 * game. This class contains methods to load all the sprites from the images in the AssetLibrary
 * by chopping up their frames, and to get a specific Sprite from the database using an ImageID
 * enumeration key from the AssetLibrary.
 * @see Sprite
 * @see AssetLibrary.ImageID
 * @author Anqi Wu
 */
public class SpriteLibrary {
    private static HashMap <AssetLibrary.ImageID, Sprite> spriteLibrary = new HashMap <AssetLibrary.ImageID, Sprite>();

    // Loads A Sprite from Given Key into Library:
    private static void addSprite(AssetLibrary.ImageID key) {
        String id = key.name();
        char totalFramesChar = id.charAt(id.length() - 1);
        int totalFrames = ((int) totalFramesChar) - 48;

        BufferedImage spriteSheet = AssetLibrary.getImage(key);
        int width = spriteSheet.getWidth();
        int height = spriteSheet.getHeight();

        int frameWidth = (int) width/totalFrames;

        Sprite newAnimation = new Sprite();
        BufferedImage tempFrame;

        for (int i = 0; i < totalFrames; i++) {
            tempFrame = spriteSheet.getSubimage(i * frameWidth, 0, frameWidth, height);
            newAnimation.addFrame(tempFrame);
        }

        spriteLibrary.put(key, newAnimation);
        System.out.println("Success adding sprite! " + key.name());
    }

    /**
     * Loads all the image assets stored in the asset library as sprites (cuts sprite
     * sheets and stores them as sprite frames) and stores them in this sprite library
     */
    public static void loadAll() {
        for (AssetLibrary.ImageID spriteSheet : AssetLibrary.ImageID.values()) {
            addSprite(spriteSheet);
        }
    }

    /**
     * Gets a sprite from this library with the given image key of the sprite from the asset library
     * @param key The key of the sprite
     * @return The sprite
     */
    public static Sprite getSprite(AssetLibrary.ImageID key) {
        return new Sprite(spriteLibrary.get(key));
    }
}
