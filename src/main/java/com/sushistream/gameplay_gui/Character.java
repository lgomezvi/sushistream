package com.sushistream.gameplay_gui;

// Import Packages:
import java.awt.Graphics;
import java.awt.image.ImageObserver;

/**
 * Character represents the character animation on the animation panel of the game,
 * with a layered sprite containing the animal character, the accessor(ies), and the 
 * eating overlay. Contains a constructor to create a character with a given layered
 * sprite (the eating layer should always be on top). Contains methods to get and set
 * the eating state, the current frame of the animation (including reset), and the
 * x and y position of the animation. Also contains a method to get the layered
 * sprite and draw the character.
 * @see LayeredSprite
 * @author Anqi Wu
 */
public class Character {
    // Character Layered Sprite:
    private LayeredSprite sprite;
    // Whether Character is Eating:
    private boolean isEating = false;
    // x Position:
    private int xPosition = 0;
    // y Position:
    private int yPosition = 0;

    /**
     * Constructs a character with the given layered sprite
     * @param sprite The given layered sprite
     * @see LayeredSprite
     */
    public Character(LayeredSprite sprite) {
        // Set Layered Sprite:
        this.sprite = sprite;
    }

    /**
     * Gets the layered sprite for this character
     * @return The layered sprite for this character
     */
    public LayeredSprite getLayeredSprites() {
        // Return Character Layered Sprite
        return sprite;
    }

    /**
     * Gets whether this character is eating or not
     * @return Whether this character is eating
     */
    public boolean isEating() {
        // Return Eating State:
        return isEating;
    }

    /**
     * Sets whether this character is eating. Will automatically change the animation
     * to reflect this state.
     * @param isEating Whether this character is eating (true = yes, false = no)
     */
    public void setEating(boolean isEating) {
        // Set Eating State
        this.isEating = isEating;
        // If Eating: Set Eating Layer to Visible
        if (isEating == true) sprite.setVisibilityOfLayer(sprite.getTotalLayersNum() - 1, true);
        // If Not Eating: Set Eating Layer to Invisible
        else sprite.setVisibilityOfLayer(sprite.getTotalLayersNum() - 1, false);
    }
    
    /**
     * Gets the index of the current frame of this animation
     * @return The index of the current animation frame (starts at 0)
     */
    public int getCurrentFrameNum() {
        // Return Current Frame Index:
        return sprite.getCurrentFrameNum();
    }

    /**
     * Sets the current frame of this animation to the given index
     * @param frame The given index of this animation to be set
     */
    public void setFrame(int frameIndex) {
        // Set Current Frame Index:
        sprite.setAllSpriteFrame(frameIndex);
    }

    /**
     * Sets the frame of this animation to the next frame.
     */
    public void nextFrame() {
        // Set Next Frame
        sprite.nextFrame();
    }

    /**
     * Resets this animation back to the first frame.
     */
    public void resetAnimation() {
        // Reset Animation:
        sprite.resetAllSpriteFrames();
    }

    /**
     * Gets the x position of this animation
     * @return The x position of this animation
     */
    public int getXPosition() {
        // Return X Position:
        return xPosition;
    }

    /**
     * Gets the y position of this animation
     * @return The y position of this animation
     */
    public int getYPosition() {
        // Return Y Position:
        return yPosition;
    }

    /**
     * Set the x position of this animation. Will only work if >= 0
     * @param newXPosition Sets the x position of this animation
     */
    public void setXPosition(int newXPosition) {
        // If Positive X Position: Set New X Position
        if (newXPosition >= 0) xPosition = newXPosition;
    }

    /**
     * Set the y position of this animation. Will only work if >= 0
     * @param newYPosition Sets the y position of this animation
     */
    public void setYPosition(int newYPosition) {
        // If Positive Y Position: Set New Y Position
        if (newYPosition >= 0) yPosition = newYPosition;
    }

    /**
     * Draws the character with the given graphics and image observor
     * @param graphics The given graphics
     * @param observor The given image observor
     */
    public void draw(Graphics graphics, ImageObserver observor) {
        // Draw Layered Sprite:
        sprite.draw(graphics, xPosition, yPosition, observor);
    }
}
