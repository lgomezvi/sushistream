package com.sushistream;

import com.sushistream.gameplay.LevelLibrary;

public class Main {

    public static void main(String[] args) {
        // Load All Assets into Library: Images and Sound
        AssetLibrary.loadAll();
        // Load All Sprites into Library:
        SpriteLibrary.loadAll();
        // Load All Levels into Library:
        LevelLibrary.loadAll();

        AppFrame window = new AppFrame();
        // Make Window Not Resizable:
        window.setResizable(false);
    }
}
