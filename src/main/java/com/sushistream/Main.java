package com.sushistream;

// Import Packages:
import com.sushistream.gameplay_logic.LevelLibrary;

/**
 * Application entry point that loads assets, sprites and levels before opening the main window.
 * @author Sarina Cheng, Anqi Wu
 */
public class Main {

    /**
     * Boots the application by loading runtime assets and opening the primary window.
     *
     * @param args command-line arguments (unused)
     */
    public static void main(String[] args) {
        // Load All Assets into Library: Images and Sound
        AssetLibrary.loadAll();
        // Load All Sprites into Library:
        SpriteLibrary.loadAll();
        // Load All Levels into Library:
        LevelLibrary.loadAll();

        // Create New Game Window:
        AppFrame window = new AppFrame();
        // Make Window Not Resizable:
        window.setResizable(false);
    }
}
