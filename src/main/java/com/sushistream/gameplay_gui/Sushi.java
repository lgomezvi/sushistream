package com.sushistream.gameplay_gui;

// Import Packages:
import java.awt.Graphics;
import java.awt.image.ImageObserver;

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

    public int getXPosition() {
        return xPosition;
    }

    public int getYPosition() {
        return yPosition;
    }

    public void setXPosition(int newXPosition) {
        if (newXPosition >= 0) xPosition = newXPosition;
    }

    public void setYPosition(int newYPosition) {
        if (newYPosition >= 0) yPosition = newYPosition;
    }

    public void nextSlotPosition() {
        if (slotPosition != 6) {
            slotPosition ++;
            xPosition = SLOT_POSITIONS[slotPosition];
        }
        else System.out.println("Trying to get out of bounds position");
    }

    public int getSlotPosition() {
        return slotPosition;
    }

    public void draw(Graphics graphics, ImageObserver observor) {
        sprite.draw(graphics, xPosition, yPosition, observor);
    }
}
