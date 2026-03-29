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

    private static HashMap<ImageID, BufferedImage> imageLibrary = new HashMap<ImageID, BufferedImage>();
    private static HashMap<SoundID, Clip> soundLibrary = new HashMap<SoundID, Clip>();;

    // Loads An Image Asset from Resources from Key:
    private static void addAsset(ImageID key) {
        URL pathURL = AssetLibrary.class.getResource("/images/" + key.name() + ".png");
        BufferedImage image = null;

        try {
            image = ImageIO.read(pathURL);
        }
        catch (IOException e) {
            System.out.println("File not found! " + key.name() + " " + e.getMessage());
        }

        if (image == null) {System.out.println("File not found! " + key.name());}
        else {System.out.println("Success loading image! " + key.name());};

        imageLibrary.put(key, image);
    }

    // Loads A sound Asset from Resources from Key:
    private static void addAsset(SoundID key) {
        URL pathURL = AssetLibrary.class.getResource("/sounds/" + key.name() + ".wav");
        Clip player = null;
        AudioInputStream sound = null;

        try {
            player = AudioSystem.getClip();
            sound = AudioSystem.getAudioInputStream(pathURL);
            player.open(sound);
        }
        catch (LineUnavailableException e) {
            System.out.println("No lines available for " + key.name() + ". " + e.getMessage());
        }
        catch(Exception e) {
            System.out.println("Error loading sound! " + key.name() + ". " + e.getMessage());
        }

        if (sound == null) {System.out.println("File unable to be loaded! " + key.name());}
        else {System.out.println("Success loading sound!");};

        soundLibrary.put(key, player);
    }

    /**
     * Loads all image and sound assets from the resources folder and stores it in this
     * library.
     */
    public static void loadAll() {
        for (ImageID image : ImageID.values()) {
            addAsset(image);
        }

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
        return imageLibrary.get(key);
    }

    /**
     * Gets a sound asset from the asset library using the given key
     * @param key the key for the sound asset
     * @return The sound asset
     * @see SoundID
     */
    public static Clip getSound(SoundID key) {
        return soundLibrary.get(key);
    }
}
