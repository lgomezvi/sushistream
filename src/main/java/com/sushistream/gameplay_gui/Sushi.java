package com.sushistream.gameplay_gui;

// Import Packages:
import java.awt.Graphics;
import java.awt.image.ImageObserver;
import com.sushistream.Sprite;

/**
 * Represents a sushi with a layered sprite (contains the plate sprite at the bottom and a
 * sushi sprite at the top). Keeps track of it's eaten state (and updates the sprite) and 
 * location. Contains methods to construct a sushi with a given layered sprite, get the 
 * layered sprite of the sushi, check if the sushi has been eaten, set whether the sushi has
 * been eaten, get and set the x and y positions, move the sushi to a preset slot position,
 * get the slot position index, and draw the sushi.
 * @see Sprite
 * @see LayeredSprite
 * @author Anqi Wu
 */
public class Sushi {
    // Layered Sprite: Sushi and Plate
    private LayeredSprite sprite;

    // Whether Sushi is Eaten:
    private boolean isEaten = false;

    // Predetermined Slot Positions:
    private static final int[] SLOT_POSITIONS = {10, 135, 260, 385, 510, 635, 760};
    // Current Slot Position:
    private int slotPosition = 0;

    // x Position:
    private int xPosition = SLOT_POSITIONS[slotPosition];
    // y Position:
    private int yPosition = 125;

    /**
     * Constructs a sushi with the given layered sprite
     * @param sprite The given layered sprite
     */
    public Sushi(LayeredSprite sprite) {
        // Set Layered Sprite:
        this.sprite = sprite;
    }

    /**
     * Gets the layered sprite for the sushi
     * @return The layered sprite for the sushi
     */
    public LayeredSprite getLayeredSprites() {
        // Return Layered Sprite:
        return sprite;
    }

    /**
     * Gets whether the sushi has been eaten
     * @return Whether the sushi has been eaten
     */
    public boolean isEaten() {
        // Return Is Eaten:
        return isEaten;
    }

    /**
     * Sets whether the sushi has been eaten
     * @param isEaten Whether the sushi has been eaten
     */
    public void setEaten(boolean isEaten) {
        // Sets Eaten State:
        this.isEaten = isEaten;
        // Set Sprite Visibility
        sprite.setVisibilityOfLayer(1, !isEaten);
    }

    /**
     * Gets the x position for this sushi
     * @return The x position for this sushi
     */
    public int getXPosition() {
        // Return X Position:
        return xPosition;
    }

    /**
     * Gets the x position for this sushi
     * @return The x position for this sushi
     */
    public int getYPosition() {
        // Return Y Position:
        return yPosition;
    }

    /**
     * Sets the x position for this sushi. Will only change if >= 0
     * @param newXPosition The new x position
     */
    public void setXPosition(int newXPosition) {
        // If New X Position In Bounds: Set New X Position
        if (newXPosition >= 0) xPosition = newXPosition;
    }

    /**
     * Sets the y position for this sushi. Will only change if >= 0
     * @param newYPosition The new y position
     */
    public void setYPosition(int newYPosition) {
        // If New Y Position In Bounds: Set New Y Position
        if (newYPosition >= 0) yPosition = newYPosition;
    }

    /**
     * Sets the position of this sushi to the next slot (max = 6). Will only move forwards
     * and will not do anything if at last slot position.
     */
    public void nextSlotPosition() {
        // If Can Move:
        if (slotPosition != 6) {
            // Increment Slot Position:
            slotPosition ++;
            // Set New Position:
            xPosition = SLOT_POSITIONS[slotPosition];
        }
    }

    /**
     * Gets the slot position of the sushi (0 to 6).
     * @return The slot position of the sushi (from 0 to 6)
     */
    public int getSlotPosition() {
        // Return Slot Position:
        return slotPosition;
    }

    /**
     * Draws the sushi (with the plate) with the given graphics and image observor
     * @param graphics The given graphics
     * @param observor The given image observor
     */
    public void draw(Graphics graphics, ImageObserver observor) {
        // Draw Layered Sprite:
        sprite.draw(graphics, xPosition, yPosition, observor);
    }
}
