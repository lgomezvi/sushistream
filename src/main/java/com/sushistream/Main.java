package com.sushistream;

// Import Packages:
import javax.swing.UIManager;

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

        // Use the system look-and-feel for a more native appearance on each OS.
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {
        }

        // Create New Game Window:
        AppFrame window = new AppFrame();
        // Make Window Not Resizable:
        window.setResizable(false);
    }
}