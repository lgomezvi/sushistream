package com.sushistream.gameplay_gui;

import java.awt.Graphics;
import java.awt.image.ImageObserver;
import java.util.ArrayList;
import java.util.HashMap;

import com.sushistream.logic.Level;

public class AnimationManager {
    private HashMap<String, Sushi> sushiBox;
    private ArrayList<Sushi> activeSushi = new ArrayList<Sushi>();
    private Character character;

    public AnimationManager(Level level) {
        AnimationMaker creator = new AnimationMaker();
        sushiBox = creator.makeAllSushi(level);
        character = creator.createCharacter(level);
    }

    public void loadSushi(String key) {
        activeSushi.add(sushiBox.get(key));

        for(Sushi sushi: activeSushi) {
            sushi.nextSlotPosition();
            if (sushi.getSlotPositions() == 6) activeSushi.remove(sushi);
        }
    }

    public void draw(Graphics graphics, ImageObserver observor) {
        character.draw(graphics, observor);

        if (!activeSushi.isEmpty()) {
            for(Sushi sushi: activeSushi) {
                sushi.draw(graphics, observor);
            }
        }  
    }

}
