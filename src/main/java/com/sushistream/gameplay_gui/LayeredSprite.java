package com.sushistream.gameplay_gui;


// Import Packages:
import com.sushistream.*;
import java.awt.Graphics;
import java.awt.image.ImageObserver;
import java.util.ArrayList;

//stores layers of sprites
//should have its own draw class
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
          if (layers.isEmpty()) return;

          // Assumes the first layer is the base (character)
          java.awt.image.BufferedImage baseFrame = layers.get(0).getCurrentFrame();
          int baseW = (baseFrame != null) ? baseFrame.getWidth() : 0;

          for(Sprite layer: layers) {
               java.awt.image.BufferedImage layerFrame = layer.getCurrentFrame();
               if (layerFrame != null && baseW > 0 && layerFrame.getWidth() < baseW) {
                    // Center smaller layers (like accessories) at the top
                    int xOffset = (baseW - layerFrame.getWidth()) / 2;
                    layer.draw(graphics, x + xOffset, y, observor);
               } else {
                    layer.draw(graphics, x, y, observor);
               }
          }
     }
}
