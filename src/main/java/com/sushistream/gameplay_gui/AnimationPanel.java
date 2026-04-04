package com.sushistream.gameplay_gui;

// Import Packages:
import java.awt.*;
import java.util.*;
import javax.swing.JPanel;
import com.sushistream.*;
import com.sushistream.gameplay_logic.*;

/**
 * Animation Panel is a JPanel which creates all the animations located in the middle of the
 * gameplay panel. This class contains a contructor, and methods to a start new game, load 
 * a sushi onto the conveyor belt by word, get the next character frame, set the character
 * frame to a certain index, set the eating state of the character, set a sushi to be eaten,
 * set the timer frame to a certain index, reset the timer back to the first frame and paint
 * the panel.
 * @see Sushi
 * @see Character
 * @see ConveyorTimer
 * @see LayeredSprite
 * @author Anqi Wu
 */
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

    /**
     * Constructs the animation panel with the given dimensions. Aligns the panel to be in
     * the center of the parent component and also preloads the machines sprite.
     * @param dimensions The given dimensions
     */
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

    /**
     * Starts a new game with the given level and accessory
     * @param level The level of the game session
     * @param accessory The key of the accessory to be put on the character
     */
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

    /**
     * Loads a sushi with the given word onto the conveyor belt and shifts all active sushi
     * on the conveyor belt up by one. If the sushi reaches the end of the conveyor belt, the
     * sushi will be removed from the active sushi.
     * @param key The word associated with the sushi
     */
    public void loadSushi(String key) {
        // Add Sushi to Belt if Not Null:
        if (key != null) activeSushi.add(sushiBox.get(key));

        // Create Active Sushi Iterator:
        Iterator<Sushi> sushiList = activeSushi.iterator();

        // Loop Through Active Sushi:
        while (sushiList.hasNext()) {
            // Get Sushi:
            Sushi sushi = sushiList.next();
            // Move Sushi to Next Position:
            sushi.nextSlotPosition();
            // If Sushi At End: Remove Sushi from Active List
            if (sushi.getSlotPosition() == 6) sushiList.remove();
        }
    }

    /**
     * Updates the frame to the next one on the character. The character animation loops.
     */
    public void nextCharacterFrame() {
        // Set to Next Frame:
        character.nextFrame();
    }

    /**
     * Sets the character animation to a specific frame.
     * @param frame The frame of the animation to be set. Index starts at 0.
     */
    public void setCharacterAnimation(int frame) {
        // Set Character Frame:
        character.setFrame(frame);
    }

    /**
     * Sets whether the character is eating or not
     * @param isEating Whether the character is eating
     */
    public void setIsEating(boolean isEating) {
        // Set Eating State:
        character.setEating(isEating);
    }

    /**
     * Permanently modifies the sushi of the given word to have been eaten and will be 
     * reflected in the animation.
     * @param word The word of the sushi
     */
    public void setSushiEaten(String word) {
        // Set Given Sushi to be Eaten:
        sushiBox.get(word).setEaten(true);
    }

    /**
     * Sets the frame of the timer animation.
     * @param frame The given frame index. Index starts at 0
     */
    public void setTimerFrame(int frame) {
        // Set Timer Frame:
        timer.setState(frame);
    }

    /**
     * Resets the timer frame to the first frame (index = 0)
     */
    public void resetTimer() {
        // Reset Timer State:
        timer.setState(0);
    }

    /**
     * Paints the animation panel with the given graphics. Will draw the background,
     * character animation, all active sushi (includes the plates), the machines overlay and
     * the timer animation. Will not draw anything if the graphics have not been initiated
     * yet.
     * @param graphics The graphics
     */
    @Override
    protected void paintComponent(Graphics graphics) {
        // Call Super:
        super.paintComponent(graphics);

        // Return if No Background:
        if (background == null) return; 
    
        // Draw Background:
        background.draw(graphics, 0, 0, this);

        // Draw Character:
        character.draw(graphics, this);

        // Draw Active Sushi:
        if (!activeSushi.isEmpty()) {
            for(Sushi sushi: activeSushi) {
                sushi.draw(graphics, this);
            }
        }

        // Draw Machines:
        machines.draw(graphics, 0, 0, this);

        // Draw Timer:
        timer.draw(graphics, this);
    }
}
