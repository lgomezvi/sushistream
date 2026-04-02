package com.sushistream.gameplay_gui;

// Import Packages:
import java.awt.Graphics;
import java.awt.image.ImageObserver;

public class Sushi {
    private LayeredSprite sprite;
    private boolean isEaten = false;
    public static final int[] SLOT_POSITIONS = {10, 135, 260, 385, 510, 635, 760};
    private int slotPosition = 0;
    private int xPosition = SLOT_POSITIONS[slotPosition];
    private int yPosition = 125;

    public Sushi(LayeredSprite sprite) {
        this.sprite = sprite;
    }

    public LayeredSprite getLayeredSprites() {
        return sprite;
    }

    public boolean isEaten() {
        return isEaten;
    }

    public void setEaten(boolean isEaten) {
        this.isEaten = isEaten;
        if (isEaten == true) sprite.removeSpriteLayer(1);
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
