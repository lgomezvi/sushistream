package com.sushistream.gameplay_gui;

// Import Packages:
import java.awt.Graphics;
import java.awt.image.ImageObserver;

public class Character {
    private LayeredSprite sprite;
    private boolean isEating = false;
    private int xPosition = 0;
    private int yPosition = 0;

    public Character(LayeredSprite sprite) {
        this.sprite = sprite;
    }

    public LayeredSprite getLayeredSprites() {
        return sprite;
    }

    public boolean isEating() {
        return isEating;
    }

    public void setEating(boolean isEating) {
        this.isEating = isEating;
        if (isEating == true) sprite.setVisibilityOfLayer(sprite.getTotalLayersNum() - 1, true);
        else sprite.setVisibilityOfLayer(sprite.getTotalLayersNum() - 1, false);
    }
    
    public void resetAnimation() {
        sprite.resetAllSpriteFrames();
    }
    
    public void setFrame(int frame) {
        sprite.setAllSpriteFrame(frame);
    }

    public void nextFrame() {
        sprite.nextFrame();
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
