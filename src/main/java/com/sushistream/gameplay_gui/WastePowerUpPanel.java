package com.sushistream.gameplay_gui;

// Import Packages:
import java.awt.*;
import java.util.ArrayList;
import javax.swing.JPanel;
import com.sushistream.*;

/**
 * Waste Power Up Panel is a JPanel that contains and creates all the food waste strike 
 * sprites and power up sprites (lifesaver and sushi frenzy) at the top of the gameplay panel.
 * Contains a constructor to create a waste and power up panel with the given dimensions and
 * methods to start a new game with the given maximum food waste strikes, set amount of food
 * waste strikes, add power ups, remove power ups and paint the panel.
 * @see Sprite
 * @author Anqi Wu
 */
public class WastePowerUpPanel extends JPanel{
    // Current Food Waste:
    private int currentFoodWaste;
    // Food Waste Sprites:
    private ArrayList<Sprite> foodWasteSprites = new ArrayList<Sprite>();
    // Lifesaver Power Up Sprites:
    private ArrayList<Sprite> lifeSaverSprites = new ArrayList<Sprite>();
    // Sushi Frenzy Power Up Sprites:
    private ArrayList<Sprite> sushiFrenzySprites = new ArrayList<Sprite>();

    /**
     * Constructs a food waste strike and power up panel with the given dimensions.
     * @param dimensions The given dimensions
     */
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

    /**
     * Starts a new game with the given maximum food waste strikes.
     * @param maxFoodWaste The maximum amount of food waste strikes for this game
     */
    public void startGame(int maxFoodWaste) {
        // Clear Food Waste Sprites:
        foodWasteSprites.clear();

        // Clear Power Up Sprites:
        lifeSaverSprites.clear();
        sushiFrenzySprites.clear();

        // Reset Food Waste Strikes:
        currentFoodWaste = 0;
        
        // Add Food Waste Sprites:
        for(int i = 0; i < maxFoodWaste; i++) {
            foodWasteSprites.add(SpriteLibrary.getSprite(ImageID.FOOD_WASTE_2));
        }
    }

    /**
     * Sets the amount of food waste strikes
     * @param foodWasteStrikes The amount of food waste strikes
     */
    public void setFoodWaste(int foodWasteStrikes) {
        // If None: Return
        if (foodWasteStrikes == 0) return;
        // Set Current Food Waste
        currentFoodWaste = foodWasteStrikes;
        // Calculate Index of Sprite to Update:
        int spriteIndex = foodWasteSprites.size() - currentFoodWaste;
        // If Sprite Not Set to Striked: Set to Striked
        if (foodWasteSprites.get(spriteIndex).getCurrentFrameNum() == 0)
            foodWasteSprites.get(spriteIndex).nextFrame();
    }

    /**
     * Adds a new power up to the list by the given power up asset key
     * @param powerUpKey The power up asset key
     */
    public void addPowerUp(ImageID powerUpKey) {
        // If Lifesaver: Add Lifesaver Sprite
        if (powerUpKey == ImageID.POWER_UP_LIFESAVER_1) lifeSaverSprites.add(SpriteLibrary.getSprite(powerUpKey));
        // If Sushi Frenzy: Add Sushi Frenzy Sprite
        else if(powerUpKey == ImageID.POWER_UP_SUSHI_FRENZY_1) sushiFrenzySprites.add(SpriteLibrary.getSprite(powerUpKey));
    }

    /**
     * Removes a power up from the list by the given power up asset key if there is one
     * @param powerUpKey The power up asset key
     */
    public void removePowerUp(ImageID powerUpKey) {
        // If Lifesaver: 
        if (powerUpKey == ImageID.POWER_UP_LIFESAVER_1) {
            // If Lifesaver Exists: Remove Lifesaver Sprite
            if (lifeSaverSprites.size() > 0) lifeSaverSprites.remove(lifeSaverSprites.size() - 1);
        }
        // If Sushi Frenzy:
        else if(powerUpKey == ImageID.POWER_UP_SUSHI_FRENZY_1) {
            // If Sushi Frenzy Exists: Remove Sushi Frenzy Sprite
            if (sushiFrenzySprites.size() > 0) sushiFrenzySprites.remove(sushiFrenzySprites.size() - 1);
        }
    }

    /**
     * Paints the food waste strike and power up panel with the given graphics. Will draw 
     * the food waste strikes on the left side and the power ups on the right side, with the
     * lifesavers always on the right of the sushi frenzy.
     * @param graphics The graphics
     */
    @Override
    protected void paintComponent(Graphics g) {
        // Call Super:
        super.paintComponent(g);

        // Set X Position to Far Left:
        int xPosition = 0;

        // For All Food Waste Sprites:
        for (Sprite foodWaste: foodWasteSprites) {
            // Draw Sprite:
            foodWaste.draw(g, xPosition, 0, this);
            // Increment Position:
            xPosition += 80;
        }

        // Set X Position to Far Right:
        xPosition = 750;

        // For All Lifesaver Sprites:
        for (Sprite lifeSaver: lifeSaverSprites) {
            // Draw Sprite:
            lifeSaver.draw(g, xPosition, 0, this);
            // Increment Position
            xPosition -= 80;
        }

        // For All Sushi Frenzy Sprites:
        for (Sprite sushiFrenzy: sushiFrenzySprites) {
            // Draw Sprite:
            sushiFrenzy.draw(g, xPosition, 0, this);
            // Increment Position:
            xPosition -= 80;
        }
    }
    
}
