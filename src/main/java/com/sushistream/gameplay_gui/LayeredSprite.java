package com.sushistream.gameplay_gui;


// Import Packages:
import com.sushistream.*;
import java.awt.Graphics;
import java.awt.image.ImageObserver;
import java.util.ArrayList;

/**
 * Layered Sprite represents sprites that have been layered on top of each other. This class has 
 * methods to get the number of total layers, add a new sprite layer on top of the existing layers, 
 * remove a sprite layer by index, set the visibility of a sprite layer, get the current frame
 * index, get the total number of frames in the layered sprite, set all sprite layers to a certain
 * frame index, reset all sprite layers to the first frame and draw the layered sprite.
 * @see Sprite
 * @author Anqi Wu
 */
public class LayeredSprite {
     // Sprite Layers:
     private ArrayList<Sprite> layers = new ArrayList<Sprite>();
     // Total Number of Sprite Layers:
     private int totalLayers = 0;

     /**
      * Gets the total number of sprite layers in this layered sprite
      */
     public int getTotalLayersNum() {
          // Return Total Layers:
          return totalLayers;
     }

     /**
      * Adds a new sprite layer on top of the existing sprite layers. The new sprite to be added
      * must match the total frame size of the existing layers, otherwise, it will not be added.
      * @param newLayer The sprite layer to be added (Total frames must match existing layers).
      */
     public void addSpriteLayer(Sprite newLayer) {
          // If First Layer or Total Frames Match:
          if (totalLayers == 0 || newLayer.getTotalFramesNum() == layers.get(0).getTotalFramesNum()) {
               // Add Sprite Layer:
               layers.add(newLayer);
               // Increment Total Layer Count:
               totalLayers ++;
          }
     }

     /**
      * Removes a sprite layer by the given index. Will not do anything if index out of bounds
      * @param layer The layer index of the sprite to be removed. Starts at 0
      */
     public void removeSpriteLayer(int layer) {
          // If Layer Index In Bounds:
          if (layer >= 0 && layer < getTotalLayersNum()) {
               // Remove Sprite Layer
               layers.remove(layer);
               // Decrement Total Layer Count:
               totalLayers --;
          }
     }

     /**
      * Sets the visibility of a sprite layer by the given layer index and visibility. Will not
      * do anything if index out of bounds.
      * @param layer The layer index of the sprite to be adjusted
      * @param visible Whether the sprite should be visible or not
      */
     public void setVisibilityOfLayer(int layer, boolean visible) {
          // If Layer Index In Bounds:
          if (layer >= 0 && layer < getTotalLayersNum()) {
               // Set to Visible:
               if (visible) layers.get(layer).visible();
               // Set to Invisible:
               else layers.get(layer).invisible();
          }
     }

     /**
      * Gets the index of the current frame of this layered sprite animation.
      * @return The index of the current frame of this layered sprite
      */
     public int getCurrentFrameNum() {
          // Return Index of Current Frame:
          return layers.get(0).getCurrentFrameNum();
     }

     /**
      * Gets the total number of frames in this layered sprite
      * @return The total number of frames of this layered sprite
      */
     public int getTotalFramesNum() {
          // Return Total Number of Frames:
          return layers.get(0).getTotalFramesNum();
     }

     /**
      * Sets all sprite layers to be at the given frame. Will not do anything if the frame index
      * is out of bounds.
      * @param frame The index of the frame. Starts at 0
      */
     public void setAllSpriteFrame(int frame) {
          // If Frame Index In Bounds:
          if (frame >= 0 && frame < getTotalFramesNum()) {
               // For All Sprite Layers:
               for(Sprite layer: layers) {
                    // Set Frame:
                    layer.setFrame(frame);
               }     
          }
     }

     /**
      * Sets the frame of all sprite layers to be the next frame
      */
     public void nextFrame() {
          // For All Sprite Layers:
          for(Sprite layer: layers) {
               // Set to Next Frame:
               layer.nextFrame();
          }
     }

     /**
      * Resets the frame of all sprite layers to be the first frame
      */
     public void resetAllSpriteFrames() {
          // For All Sprite Layers:
          for (Sprite layer: layers) {
               // Reset Frame to First:
               layer.reset();
          }
     }

     /**
      * Draws this layered sprite with the given graphics, x and y position, and image observor.
      * Will the first layer (layer 0) first.
      * @param graphics The given graphics
      * @param x The given x coordinate
      * @param y The given y coordinate
      * @param observor The given image observor
      */
     public void draw(Graphics graphics, int x, int y, ImageObserver observor) {
          // For All Sprite Layers:
          for(Sprite layer: layers) {
               // Draw Sprite:
               layer.draw(graphics, x, y, observor);
          }
     }
}
