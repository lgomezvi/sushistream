package com.sushistream.gameplay_gui;


// Import Packages:
import com.sushistream.*;
import java.awt.Graphics;
import java.awt.image.ImageObserver;
import java.util.ArrayList;

//stores layers of sprites
//should have its own draw class
/**
 * Layered Sprite represents a sprites that have been layered on top of each other. This class
 * has methods to add a new sprite layer on top of the existing layers, remove a sprite layer
 * by layer index, set the visibility of a layer by layer index, get
 * @see Sprite
 * @author Anqi Wu
 */
public class LayeredSprite {
     private ArrayList<Sprite> layers = new ArrayList<Sprite>();
     private int totalLayers = 0;
     private int currentLayer = 0;

     public void addSpriteLayer(Sprite newLayer) {
          layers.add(newLayer);
          totalLayers ++;
     }

     public void removeSpriteLayer(int layer) {
          layers.remove(layer);
          totalLayers --;
          currentLayer = 0;
     }

     public void setVisibilityOfLayer(int layer, boolean visible) {
          if (visible) layers.get(layer).visible();
          else layers.get(layer).invisible();
     }

     public Sprite getCurrentSpriteLayer() {
          if (totalLayers == 0) return null;

          return layers.get(currentLayer);
     }
    
     public Sprite nextLayer() {
          if (totalLayers == 0) return null;

          currentLayer ++;
          if (currentLayer == totalLayers) currentLayer = 0;

          return layers.get(currentLayer);
          }

     public void resetLayer() {
          currentLayer = 0;
     }

     public void resetAllSpriteFrames() {
          for (Sprite layer: layers) layer.reset();
     }

     public void setLayer(int layer) {
          if (layer >= 0 && layer < totalLayers) currentLayer = layer;
     }

     public int getCurrentLayerNum() {
          return currentLayer;
     }

     public int getTotalLayersNum() {
          return totalLayers;
     }

     public void nextFrame() {
        for(Sprite layer: layers) {
          layer.nextFrame();
        }
     }

     public void setAllSpriteFrame(int frame) {
        for(Sprite layer: layers) {
          layer.setFrame(frame);
        }     
     }

     public int getCurrentFrameNum() {
          return layers.get(0).getCurrentFrameNum();
     }

     public int getTotalFramesNum() {
          return layers.get(0).getTotalFramesNum();
     }

     public void draw(Graphics graphics, int x, int y, ImageObserver observor) {
          for(Sprite layer: layers) {
               layer.draw(graphics, x, y, observor);
          }
     }
}
