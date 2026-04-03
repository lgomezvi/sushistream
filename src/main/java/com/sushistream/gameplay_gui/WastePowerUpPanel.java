package com.sushistream.gameplay_gui;

// Import Packages:
import java.awt.*;
import java.util.ArrayList;
import javax.swing.JPanel;

import com.sushistream.ImageID;
import com.sushistream.Sprite;
import com.sushistream.SpriteLibrary;
import com.sushistream.UIStyle;

public class WastePowerUpPanel extends JPanel{
    private int maxFoodWaste;
    private int currentFoodWaste;
    private ArrayList<Sprite> foodWasteSprites = new ArrayList<Sprite>();
    private ArrayList<Sprite> lifeSaverSprites = new ArrayList<Sprite>();
    private ArrayList<Sprite> sushiFrenzySprites = new ArrayList<Sprite>();

    public WastePowerUpPanel(Dimension dimensions) {
        // Configure Dimensions:
        setMaximumSize(dimensions);
        setMinimumSize(dimensions);
        setPreferredSize(dimensions);

        // Configure Alignment:
        setAlignmentX(Component.CENTER_ALIGNMENT);

        // Set Opaque:
        setOpaque(true);
        // Set White Background:
        setBackground(UIStyle.WHITE_COLOUR);
    }

    public void startGame(int maxFoodWaste) {
        // Clear Food Waste Sprites:
        foodWasteSprites.clear();
        // Clear Power Up Sprites:
        lifeSaverSprites.clear();
        sushiFrenzySprites.clear();
        // Set Max Food Waste:
        this.maxFoodWaste = maxFoodWaste;
        // Reset Food Waste Strikes:
        currentFoodWaste = 0;
        
        // Add Food Waste Sprites:
        for(int i = 0; i < maxFoodWaste; i++) {
            foodWasteSprites.add(SpriteLibrary.getSprite(ImageID.FOOD_WASTE_2));
        }
    }

    public void setFoodWaste(int foodWasteStrikes) {
        if (foodWasteStrikes == 0) return;
        currentFoodWaste = foodWasteStrikes;
        int spriteIndex = foodWasteSprites.size() - currentFoodWaste;
        if (foodWasteSprites.get(spriteIndex).getCurrentFrameNum() == 0)
            foodWasteSprites.get(spriteIndex).nextFrame();
    }

    public void addPowerUp(ImageID powerUpKey) {
        if (powerUpKey == ImageID.POWER_UP_LIFESAVER_1) lifeSaverSprites.add(SpriteLibrary.getSprite(powerUpKey));
        else if(powerUpKey == ImageID.POWER_UP_SUSHI_FRENZY_1) sushiFrenzySprites.add(SpriteLibrary.getSprite(powerUpKey));
    }

    public void removePowerUp(ImageID powerUpKey) {
        if (powerUpKey == ImageID.POWER_UP_LIFESAVER_1) lifeSaverSprites.remove(lifeSaverSprites.size() - 1);
        else if(powerUpKey == ImageID.POWER_UP_SUSHI_FRENZY_1) sushiFrenzySprites.remove(sushiFrenzySprites.size() - 1);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        int xPosition = 0;

        for (Sprite foodWaste: foodWasteSprites) {
            foodWaste.draw(g, xPosition, 0, this);
            xPosition += 80;
        }

        xPosition = 750;

        for (Sprite lifeSaver: lifeSaverSprites) {
            lifeSaver.draw(g, xPosition, 0, this);
            xPosition -= 80;
        }

        for (Sprite sushiFrenzy: sushiFrenzySprites) {
            sushiFrenzy.draw(g, xPosition, 0, this);
            xPosition -= 80;
        }
    }
    
}
