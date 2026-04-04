package com.sushistream.gameplay_gui;

// Import Packages:
import java.awt.Graphics;
import java.awt.image.ImageObserver;
import com.sushistream.Sprite;

/**
 * Conveyor Timer represents the timer animation on the conveyor belt that
 */
public class ConveyorTimer {
    private Sprite timerSprite;
    private int state = 0;
    private int xPosition = 0;
    private int yPosition = 0;

    public ConveyorTimer(Sprite timerSprite) {
        this.timerSprite = timerSprite;
    }
    
    public void setState(int state) {
        if (state >= 0 && state < 6) this.state = state;
        timerSprite.setFrame(state);
    }

    public void nextState() {
        state ++;
        if (state == 6) state = 0;
        timerSprite.nextFrame();
    }

    public int getState() {
        return state;
    }

    public void draw(Graphics graphics, ImageObserver observor) {
        timerSprite.draw(graphics, xPosition, yPosition, observor);
    }
}
