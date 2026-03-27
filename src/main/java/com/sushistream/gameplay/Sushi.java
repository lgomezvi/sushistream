package com.sushistream.gameplay;

import java.awt.Graphics;
import java.awt.image.ImageObserver;

public class Sushi {
    private LayeredSprite sprite;
    private String word;
    private boolean isEaten = false;
    public static final int[] SLOT_POSITIONS = {11, 136, 261, 386, 511, 636, 761};
    private int xPosition = SLOT_POSITIONS[0];
    private int yPosition = 126;

    public Sushi(LayeredSprite sprite, String word) {
        this.sprite = sprite;
        this.word = word;
    }

    public LayeredSprite getLayeredSprites() {
        return sprite;
    }

    public String getWord() {
        return word;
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

    public void draw(Graphics graphics, ImageObserver observor) {
        sprite.draw(graphics, xPosition, yPosition, observor);
    }
}
