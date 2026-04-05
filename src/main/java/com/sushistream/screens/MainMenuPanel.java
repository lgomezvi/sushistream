package com.sushistream.screens;

import com.sushistream.AppFrame;
import com.sushistream.AssetLibrary;
import com.sushistream.ButtonPainter;
import com.sushistream.ImageID;
import com.sushistream.UIStyle;
import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.GridLayout;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

/**
 * Main landing page that routes the player to login, help, leaderboard, and admin pages.
 * Also hosts the accessibility font-size controls (Small / Normal / Large).
 * 
 * @author Sarina Cheng
 */
public class MainMenuPanel extends JPanel {

    /**
     * Builds the main menu layout and wires all primary navigation actions.
     *
     * @param frame root application frame used for screen transitions
     */
    public MainMenuPanel(AppFrame frame) {
    // Set up the main menu panel shell (layout, background, and padding).
    setLayout(new BorderLayout(24, 24));
        setBackground(UIStyle.WHITE_COLOUR);
        setBorder(BorderFactory.createEmptyBorder(48, 48, 48, 48));

    // Add the page title.
    JLabel title = new JLabel("SushiStream!", SwingConstants.CENTER);
        title.setFont(UIStyle.TITLE);
        title.setForeground(UIStyle.BLACK_COLOUR);

    // Add the decorative main menu image in the center area.
    JLabel imageLabel = new JLabel(new ImageIcon(AssetLibrary.getImage(ImageID.MAIN_MENU_1)), SwingConstants.CENTER);
    add(imageLabel, BorderLayout.CENTER);

    // Create the bottom row that holds all menu actions.
    JPanel buttonsRow = new JPanel(new GridLayout(1, 6, 28, 0));
    buttonsRow.setOpaque(false);

    // Add each menu action as an icon + label item.
    buttonsRow.add(createMenuItem(
        "Login",
        ImageID.BEAR_BUTTON_3,
        e -> frame.showScreen("login")));
    buttonsRow.add(createMenuItem(
        "High Scores",
        ImageID.STAR_BUTTON_3,
        e -> frame.showScreen("viewHighScores")));
    buttonsRow.add(createMenuItem(
        "How to Play",
        ImageID.FISH_BUTTON_3,
        e -> frame.showScreen("howToPlay")));
    buttonsRow.add(createMenuItem(
        "Admin Controls",
        ImageID.LOCK_BUTTON_3,
        e -> frame.showScreen("adminLogin")));
    buttonsRow.add(createMenuItem(
        "Learn More",
        ImageID.HEART_BUTTON_3,
        e -> frame.showScreen("mainMenuData")));
    buttonsRow.add(createMenuItem(
        "Exit",
        ImageID.DOOR_BUTTON_3,
        e -> confirmExit()));

        fontBar.add(createFontSizeBtn(frame, "Small",  UIStyle.FontScale.SMALL,  active));
        fontBar.add(Box.createRigidArea(new Dimension(6, 0)));
        fontBar.add(createFontSizeBtn(frame, "Normal", UIStyle.FontScale.NORMAL, active));
        fontBar.add(Box.createRigidArea(new Dimension(6, 0)));
        fontBar.add(createFontSizeBtn(frame, "Large",  UIStyle.FontScale.LARGE,  active));

        // Wrap title + font bar together in the NORTH slot
        JPanel northArea = new JPanel(new BorderLayout(0, 8));
        northArea.setOpaque(false);
        northArea.add(title, BorderLayout.CENTER);
        northArea.add(fontBar, BorderLayout.SOUTH);

        add(northArea, BorderLayout.NORTH);

        // ---- Centre image ----
        JLabel imageLabel = new JLabel(new ImageIcon(AssetLibrary.getImage(ImageID.MAIN_MENU_1)), SwingConstants.CENTER);
        add(imageLabel, BorderLayout.CENTER);

        // ---- Navigation buttons ----
        JPanel buttonsRow = new JPanel(new GridLayout(1, 6, 28, 0));
        buttonsRow.setOpaque(false);

        buttonsRow.add(createMenuItem(
            "Login",
            ImageID.BEAR_BUTTON_3,
            e -> frame.showScreen("login")));
        buttonsRow.add(createMenuItem(
            "High Scores",
            ImageID.STAR_BUTTON_3,
            e -> frame.showScreen("viewHighScores")));
        buttonsRow.add(createMenuItem(
            "How to Play",
            ImageID.FISH_BUTTON_3,
            e -> frame.showScreen("howToPlay")));
        buttonsRow.add(createMenuItem(
            "Admin Controls",
            ImageID.LOCK_BUTTON_3,
            e -> frame.showScreen("adminLogin")));
        buttonsRow.add(createMenuItem(
            "Learn More",
            ImageID.HEART_BUTTON_3,
            e -> frame.showScreen("mainMenuData")));
        buttonsRow.add(createMenuItem(
            "Exit",
            ImageID.DOOR_BUTTON_3,
            e -> confirmExit()));

        add(buttonsRow, BorderLayout.SOUTH);
    }

    /**
     * Creates a vertically-stacked menu item with a sprite button and caption label.
     *
     * @param labelText visible caption shown under the icon button
     * @param iconKey image id used to paint the menu button states
     * @param action click handler to execute when the button is pressed
     * @return panel containing a configured menu button and text label
     */
    private JPanel createMenuItem(String labelText, ImageID iconKey, java.awt.event.ActionListener action) {
    // Create transparent vertical container for button and caption.
    JPanel item = new JPanel();
    item.setOpaque(false);
    item.setLayout(new BoxLayout(item, BoxLayout.Y_AXIS));

    // Create icon-only button and connect its click action.
    JButton button = new JButton();
    button.setOpaque(false);
    button.setContentAreaFilled(false);
    button.setBorder(BorderFactory.createEmptyBorder());
    ButtonPainter.paintButton(button, iconKey);
    button.setAlignmentX(Component.CENTER_ALIGNMENT);
    button.addActionListener(action);

    // Create text label below the icon button.
    JLabel label = new JLabel(labelText, SwingConstants.CENTER);
    label.setFont(UIStyle.BODY_TEXT);
    label.setForeground(UIStyle.BLACK_COLOUR);
    label.setAlignmentX(Component.CENTER_ALIGNMENT);
    label.setPreferredSize(new Dimension(140, 52));
    label.setMaximumSize(new Dimension(140, 52));

    // Assemble and return one complete menu item.
    item.add(button);
    item.add(Box.createRigidArea(new Dimension(0, 12)));
    item.add(label);
    return item;
    }

    /**
     * Confirms if the user wants to exit the application.
     */
    private void confirmExit() {
    // Build a styled confirmation message for the dialog body.
    JLabel message = new JLabel("Are you sure you want to exit SushiStream?", SwingConstants.CENTER);
    message.setFont(UIStyle.BODY_TEXT);
    message.setForeground(UIStyle.BLACK_COLOUR);

    // Show a two-option confirmation dialog and capture the selection.
    int choice = JOptionPane.showOptionDialog(
        this,
        message,
        "Confirm Exit",
        JOptionPane.YES_NO_OPTION,
        JOptionPane.QUESTION_MESSAGE,
        null,
        new String[] {"Exit", "Cancel"},
        "Cancel");

    // Exit the process only when the user explicitly confirms.
    if (choice == JOptionPane.YES_OPTION) {
        System.exit(0);
    }
    }
}
