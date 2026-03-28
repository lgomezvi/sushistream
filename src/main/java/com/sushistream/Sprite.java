package com.sushistream;

// Import Libraries
import java.awt.Graphics;
import java.awt.image.*;
import java.util.ArrayList;

/**
 * The Sprite class represents a sprite with animation frames. This class contains methods
 * to add a new frame (after the last one), get the current frame, get the next frame (which
 * increments the current frame), reset to the first frame, set the frame, get the current frame
 * number, get the total number of frames for this sprite, set the visibility and draw this sprite
 * at the current frame.
 * Note: A graphic with one frame is still considered a sprite.
 * @see SpriteLibrary
 * @author Anqi Wu
 */
public class Sprite {
    private ArrayList<BufferedImage> frames = new ArrayList<BufferedImage>();
    private int totalFrames = 0;
    private int currentFrame = 0;
    private boolean visible = true;

    /**
     * Default constructor for the sprite, creating an empty sprite.
     */
    public Sprite() {
    }

    /**
     * Constructs this sprite as a copy of another sprite.
     * @param other The sprite to be copied
     */
    public Sprite(Sprite other) {
        this.frames = other.frames;
        this.totalFrames = other.totalFrames;
    }

    /**
     * Adds a frame at the end to this sprite
     * @param newFrame The new frame to be added
     */
    public void addFrame(BufferedImage newFrame) {
        frames.add(newFrame);
        totalFrames ++;
    }

    /**
     * Gets the current frame of this sprite
     * @return The current frame of this sprite
     */
    public BufferedImage getCurrentFrame() {
        if (totalFrames == 0) return null;

        return frames.get(currentFrame);
    }
    
    /**
     * Sets the current frame to the next frame. Automatically loops back to the start.
     */
    public void nextFrame() {
        currentFrame ++;
        if (currentFrame == totalFrames) currentFrame = 0;
    }

    /** 
     * Resets the current frame to the first frame
     */
    public void reset() {
        currentFrame = 0;
    }

    /**
     * Sets the current frame to the given frame. The frame indices start at 0.
     * 0 = First frame. Will not change the frame if outside bounds.
     * @param frame
     */
    public void setFrame(int frame) {
        if (frame >= 0 && frame < totalFrames) currentFrame = frame;
    }

    /**
     * Gets the current frame index
     */
    public int getCurrentFrameNum() {
        return currentFrame;
    }

    /**
     * Gets the total number of frames of this sprite.
     */
    public int getTotalFramesNum() {
        return totalFrames;
    }

    /**
     * Sets the sprite to be invisible
     */
    public void invisible() {
        visible = false;
    }

    /**
     * Sets the sprite to be visible
     */
    public void visible() {
        visible = true;
    }

    /**
     * Draws the current frame of the sprite (if the sprite is visible) with the given coordinates 
     * and observor
     * @param graphics The graphics painter (can be found in the paintComponent method of a component, like JPanel)
     * @param x The x coordinate of the first pixel on the top lefthand corner
     * @param y The y coordinate of the first pixel on the top lefthand corner
     * @param observor The observor (usually the parent component (e.g. if a JPanel, type this))
     */
    public void draw(Graphics graphics, int x, int y, ImageObserver observor) {
        if (visible) graphics.drawImage(frames.get(currentFrame), x, y, observor);
    }
}
