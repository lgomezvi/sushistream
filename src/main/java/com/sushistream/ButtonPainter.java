package com.sushistream;

// Import Packages
import javax.swing.ImageIcon;
import javax.swing.JButton;
import com.sushistream.AssetLibrary.ImageID;

/**
 * The ButtonPainter class paints buttons with a given JButton and the ImageID of the
 * asset that you want for the button.
 * @see AssetLibrary.ImageID
 */
public class ButtonPainter {
    /**
     * Paints the given button with the image asset with the given key. Will add icons
     * for the default state, rollover state and pressed state.
     * @param button The button to be painted
     * @param key The key for the button asset
     */
    public static void paintButton(JButton button, ImageID key) {
        // Get Key as String:
        String id = key.name();
        // Check if Button Asset:
        if (!id.endsWith("BUTTON_3")) System.out.println("Please choose a button asset with 3 frames!");

        // Get Button Sprite:
        Sprite buttonSprite = SpriteLibrary.getSprite(key);
        // Reset Button Sprite to First Frame:
        buttonSprite.reset();

        // Configure Button:
        button.setBorderPainted(false);
        button.setFocusPainted(false);

        // Set Default Button Icon:
        ImageIcon tempIcon = new ImageIcon(buttonSprite.getCurrentFrame());
        button.setIcon(tempIcon);

        // Get Rollover Button Icon:
        buttonSprite.nextFrame();
        tempIcon = new ImageIcon(buttonSprite.getCurrentFrame());
        button.setRolloverIcon(tempIcon);

        // Get Pressed Button Icon
        buttonSprite.nextFrame();
        tempIcon = new ImageIcon(buttonSprite.getCurrentFrame());
        button.setPressedIcon(tempIcon);

        // Reset Sprite:
        buttonSprite.reset();
    }
}
