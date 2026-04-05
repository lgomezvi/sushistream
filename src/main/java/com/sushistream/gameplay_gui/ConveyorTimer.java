package com.sushistream.gameplay_gui;

// Import Packages:
import java.awt.Graphics;
import java.awt.image.ImageObserver;
import com.sushistream.Sprite;

/**
 * Conveyor Timer represents the timer animation on the conveyor belt. Contains a constructor
 * to create a conveyor timer with the given sprite and methods to get the state of the timer
 * (from 0 to 5), set the state of the timer, set the frame to the next state (loops back 
 * around), and draw the conveyor timer.
 * @see Sprite
 * @author Anqi Wu
 */
public class ConveyorTimer {
    // Sprite:
    private Sprite timerSprite;
    // State (Current Animation Frame):
    private int state = 0;
    // X Position:
    private int xPosition = 0;
    // Y Position:
    private int yPosition = 0;

    /**
     * Constructs a new conveyor timer animation with the given sprite
     * @param timerSprite The given sprite. Should contain exactly 6 frames!
     * @see Sprite
     */
    public ConveyorTimer(Sprite timerSprite) {
        // If 6 Frames: Set Sprite
        if (timerSprite.getTotalFramesNum() == 6) this.timerSprite = timerSprite;
    }

    /**
     * Gets the current state of the timer, equivalent to the current animation frame for
     * the timer, from 0 to 5.
     * @return The current state of the timer
     */
    public int getState() {
        // Set State:
        return state;
    }
    
    /**
     * Sets the new state of the timer, equivalent to the current animation frame for
     * the timer, from 0 to 5. Will not do anything if the state is out of bounds.
     * @param state The new state of the timer
     */
    public void setState(int state) {
        // If State In Bounds: Set State
        if (state >= 0 && state < 6) this.state = state;
        // Set Sprite Frame:
        timerSprite.setFrame(state);
    }

    /**
     * Sets the frame of the timer animation to be the next frame. Will loop around if at the
     * last frame.
     */
    public void nextState() {
        // Increment Frame:
        state ++;
        // If Last Frame: Go Back to 0
        if (state == 6) state = 0;
        // Set Sprite Frame:
        timerSprite.nextFrame();
    }

    /**
     * Draws the conveyor timer animation with the given graphics and image observor
     * @param graphics The given graphics
     * @param observor The given image observor
     */
    public void draw(Graphics graphics, ImageObserver observor) {
        // Draw Sprite:
        timerSprite.draw(graphics, xPosition, yPosition, observor);
    }
}
