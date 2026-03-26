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
 * contains the ImageId enumeration which defines all the image assets and the SoundID enumeration 
 * which defines all the audio assets. This class also contains methods to load all the assets into 
 * the database, and to get any asset from this database using either an ImageID or a SoundID key.
 * @author Anqi Wu
 */
public class AssetLibrary {

    private static HashMap<ImageID, BufferedImage> imageLibrary = new HashMap<ImageID, BufferedImage>();
    private static HashMap<SoundID, Clip> soundLibrary = new HashMap<SoundID, Clip>();;

    /** The keys for the asset library images. */
    public enum ImageID {
        BACK_BUTTON_3, NEXT_BUTTON_3, //good
        BEAR_BUTTON_3, 
        //STAR_BUTTON_3, FISH_BUTTON_3, LOCK_BUTTON_3, HEART_BUTTON_3, DOOR_BUTTON_3, RETRY_BUTTON_3,
        //EASY_BUTTON_3, MEDIUM_BUTTON_3, HARD_BUTTON_3,
        EASY_TANUKI_IDLE_2, MEDIUM_BEAR_IDLE_2, HARD_CAT_IDLE_2, // good
        EATING_2, //good
        TOP_HAT_2, BOW_YELLOW_2, CROWN_2, //good
        //ICON_TOP_HAT_3, ICON_BOW_YELLOW_3, ICON_CROWN_3,
        MONOCLE_2,  //good
        //ICON_MONOCLE_3,
        //FOOD_WASTE_2, //good
        //POWER_UP_LIFESAVER_1, POWER_UP_SUSHI_FRENZY,
        BACKGROUND_EASY_1, BACKGROUND_MEDIUM_1, BACKGROUND_HARD_1, //good
        CONVEYOR_BELT_1, TIMER_7, MACHINES_1, //good
        PLATE_RED_1, PLATE_ORANGE_1, PLATE_YELLOW_1, PLATE_GREEN_1, PLATE_BLUE_1,
        SUSHI_SALMON_1, SUSHI_OCTOPUS_1, SUSHI_SHRIMP_1, SUSHI_INARI_1, SUSHI_EGG_1, //good
    }

    /** The keys for the asset library sounds/audio */
    public enum SoundID {
        POWER_UP_GET, POWER_UP_USE,
        LEVEL_COMPLETE, SAVE,
        TIMER,
        BITE,
        PURCHASE_SUCCESS,
        //BUTTON,
        EASY, MEDIUM, HARD,
        BACKGROUND
    }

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
     */
    public static BufferedImage getImage(ImageID key) {
        return imageLibrary.get(key);
    }

    /**
     * Gets a sound asset from the asset library using the given key
     * @param key the key for the sound asset
     * @return The sound asset
     */
    public static Clip getSound(SoundID key) {
        return soundLibrary.get(key);
    }
}
