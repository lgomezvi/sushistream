package com.sushistream;

// Import Packages
import java.awt.image.*;
import java.io.*;
import java.util.*;
import java.net.*;
import javax.imageio.*;
import javax.sound.sampled.*;

/**
 * The AssetLibrary class is a static database that stores all the raw image (as BufferedImages) and
 * audio assets (as Clips with AudioInputStreams) from the game resources folder. This class 
 * uses the ImageId enumeration which defines all the image assets and the SoundID enumeration 
 * which defines all the audio assets. This class also contains methods to load all the assets into 
 * the database, and to get any asset from this database using either an ImageID or a SoundID key.
 * @author Anqi Wu
 * @see ImageID
 * @see SoundID
 */
public class AssetLibrary {
    // Library of Images:
    private static HashMap<ImageID, BufferedImage> imageLibrary = new HashMap<ImageID, BufferedImage>();
    // Library of Sounds:
    private static HashMap<SoundID, Clip> soundLibrary = new HashMap<SoundID, Clip>();;

    // Loads An Image Asset from Resources from Key:
    private static void addAsset(ImageID key) {
        // Get Image Path as URL:
        URL pathURL = AssetLibrary.class.getResource("/images/" + key.name() + ".png");
        // Make Temporary Buffered Image:
        BufferedImage image = null;

        try {
            // Try to Get Buffered Image from URL Path:
            image = ImageIO.read(pathURL);
        }
        catch (IOException e) {
            // Error Message if Unable to Get Image:
            System.out.println("File not found! " + key.name() + " " + e.getMessage());
        }

        // Error Message if Buffered Image is Null:
        if (image == null) {System.out.println("File not found! " + key.name());}

        // Put Image in Library:
        imageLibrary.put(key, image);
    }

    // Loads a Sound Asset from Resources from Key:
    private static void addAsset(SoundID key) {
        // Get Sound Path as URL:
        URL pathURL = AssetLibrary.class.getResource("/sounds/" + key.name() + ".wav");
        // Make Temporary Clip:
        Clip player = null;
        // Make Temporary Audio Input Stream:
        AudioInputStream sound = null;

        try {
            // Try to Get New Clip:
            player = AudioSystem.getClip();
            // Try to Get Audio Stream from URL Path:
            sound = AudioSystem.getAudioInputStream(pathURL);
            // Open Clip:
            player.open(sound);
        }
        catch (LineUnavailableException e) {
            // Error Message if No Clip Lines Available:
            System.out.println("No lines available for " + key.name() + ". " + e.getMessage());
        }
        catch(Exception e) {
            // Error Message if Unable to Get Sound:
            System.out.println("Error loading sound! " + key.name() + ". " + e.getMessage());
        }

        // Error Message if Audio Input Stream is Null:
        if (sound == null) {System.out.println("File unable to be loaded! " + key.name());}

        // Put Sound in Library:
        soundLibrary.put(key, player);
    }

    /**
     * Loads all image and sound assets from the resources folder and stores it in this
     * library.
     */
    public static void loadAll() {
        // Load Each Image in ImageID into Library:
        for (ImageID image : ImageID.values()) {
            addAsset(image);
        }

        // Load Each Sound in SoundID into Library:
        for (SoundID sound : SoundID.values()) {
            addAsset(sound);
        }
    }

    /**
     * Gets an image asset from the asset library using the given key
     * @param key The key for the image asset
     * @return The image asset
     * @see ImageID
     */
    public static BufferedImage getImage(ImageID key) {
        // Return Buffered Image by ImageID Key:
        return imageLibrary.get(key);
    }

    /**
     * Gets a sound asset from the asset library using the given key
     * @param key the key for the sound asset
     * @return The sound asset
     * @see SoundID
     */
    public static Clip getSound(SoundID key) {
        // Return Clip by SoundID Key:
        return soundLibrary.get(key);
    }
}
