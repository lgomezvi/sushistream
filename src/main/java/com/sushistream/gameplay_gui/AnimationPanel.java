package com.sushistream.gameplay_gui;

// Import Packages:
import java.awt.*;
import java.util.*;
import javax.swing.JPanel;
import com.sushistream.*;
import com.sushistream.gameplay_logic.*;

public class AnimationPanel extends JPanel{
    // Animation Maker:
    private AnimationMaker creator = new AnimationMaker();

    // Sushi Box: Contains All Sushi
    private HashMap<String, Sushi> sushiBox;
    // Active Sushi on Conveyor Belt:
    private ArrayList<Sushi> activeSushi = new ArrayList<Sushi>();
    // Character:
    private Character character;
    // Timer:
    private ConveyorTimer timer;
    // Background:
    private LayeredSprite background;
    // Overlay of Machines:
    private Sprite machines;

    public AnimationPanel(Dimension dimensions) {
        // Set Dimensions:
        setMaximumSize(dimensions);
        setMinimumSize(dimensions);
        setPreferredSize(dimensions);

        // Set Alignment:
        setAlignmentX(Component.CENTER_ALIGNMENT);

        // Get Machines:
        machines = SpriteLibrary.getSprite(ImageID.MACHINES_1);
    }

    public void startGame(Level level, ImageID accessory) {
        // Make Sushi for Level:
        sushiBox = creator.makeAllSushi(level);
        // Make Character for Level:
        character = creator.createCharacter(level, accessory);
        // Create Timer:
        timer = creator.createTimer();
        // Make Background for Level:
        background = creator.createBackground(level);
        // Make Sure Active Sushi is Clear:
        activeSushi.clear();
    }

    public void loadSushi(String key) {
        if (key != null) activeSushi.add(sushiBox.get(key));

        Iterator<Sushi> sushiList = activeSushi.iterator();

        while (sushiList.hasNext()) {
            Sushi sushi = sushiList.next();
            sushi.nextSlotPosition();
            if (sushi.getSlotPosition() == 6) sushiList.remove();
        }
    }

    public void nextCharacterFrame() {
        character.nextFrame();
    }

    public void setTimerFrame(int frame) {
        timer.setState(frame);
    }

    public void resetTimer() {
        timer.setState(0);
    }

    public void setCharacterAnimation(int frame) {
        character.setFrame(frame);
    }

    public void setIsEating(boolean isEating) {
        character.setEating(isEating);
    }

    public void setSushiEaten(String word) {
        sushiBox.get(word).setEaten(true);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        if (background == null) return; 
    
        // Draw Background:
        background.draw(g, 0, 0, this);

        // Draw Character:
        character.draw(g, this);

        // Draw Active Sushi:
        if (!activeSushi.isEmpty()) {
            for(Sushi sushi: activeSushi) {
                sushi.draw(g, this);
            }
        }

        // Draw Machines:
        machines.draw(g, 0, 0, this);

        // Draw Timer:
        timer.draw(g, this);
    }
}
