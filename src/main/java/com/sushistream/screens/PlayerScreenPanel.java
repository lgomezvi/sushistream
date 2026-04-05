package com.sushistream.screens;

import com.sushistream.AppFrame;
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
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

/**
 * Player home screen that provides access to gameplay, stats, shop, and logout actions.
 * 
 * @author Sarina Cheng
 */
public class PlayerScreenPanel extends JPanel {

    private final AppFrame frame;
    private final JLabel welcomeLabel;

    /**
     * Creates the player home screen and wires navigation to gameplay and profile actions.
     *
     * @param frame root application frame used for session state and screen routing
     */
    public PlayerScreenPanel(AppFrame frame){
        this.frame = frame;

        // Configure top-level panel layout and spacing.
        setLayout(new BorderLayout(24, 24));
        setBackground(UIStyle.WHITE_COLOUR);
        setBorder(BorderFactory.createEmptyBorder(48, 48, 48, 48));

        // Build and initialize the dynamic welcome heading.
        welcomeLabel = new JLabel("Welcome,<br>[username]", SwingConstants.CENTER);
        welcomeLabel.setFont(UIStyle.getTitle());
        welcomeLabel.setForeground(UIStyle.BLACK_COLOUR);
        welcomeLabel.setHorizontalAlignment(SwingConstants.CENTER);
        refreshWelcomeText();
        add(welcomeLabel, BorderLayout.NORTH);

        // Build the central action row with five player options.
        JPanel buttonsRow = new JPanel(new GridLayout(1, 5, 28, 0));
        buttonsRow.setOpaque(false);

        // Add all player actions (new game, level select, stats, shop, logout).
        buttonsRow.add(createMenuItem(
                "New<br>Game",
                ImageID.BEAR_BUTTON_3,
                e -> {
                    frame.setCurrentLevel(1);
                    frame.showScreen("gameplay");
                }));
        buttonsRow.add(createMenuItem(
                "Select a<br>Level",
                ImageID.STAR_BUTTON_3,
                e -> frame.showScreen("chooseLevel")));
        buttonsRow.add(createMenuItem(
                "Typing<br>Stats",
                ImageID.FISH_BUTTON_3,
                e -> frame.showScreen("typingStatistics")));
        buttonsRow.add(createMenuItem(
                "Item<br>Shop",
                ImageID.LOCK_BUTTON_3,
                e -> frame.showScreen("itemShop")));
        buttonsRow.add(createMenuItem(
                "Logout",
                ImageID.DOOR_BUTTON_3,
                e -> {
                    // Clear active player session before returning to main menu.
                    frame.setCurrentPlayerUsername(null);
                    frame.showScreen("mainMenu");
                }));

        add(buttonsRow, BorderLayout.CENTER);
    }

    /**
     * Refreshes the welcome header using the currently logged-in username.
     */
    public void refreshWelcomeText() {
        // Pull current username from session state.
        String username = frame.getCurrentPlayerUsername();

        // Show placeholder text when no user is logged in.
        if (username == null || username.isBlank()) {
            username = "[username]";
        }

        // Render welcome text with centered, multiline HTML formatting.
        welcomeLabel.setText("<html><div style='text-align: center;'>Welcome,<br>" + username + "</div></html>");
    }

    /**
     * Creates one icon-based menu option with a centered, potentially multi-line label.
     *
     * @param labelText html-capable text shown below the icon
     * @param iconKey image id used for button rendering
     * @param action click handler for the menu option
     * @return assembled menu item panel
     */
    private JPanel createMenuItem(String labelText, ImageID iconKey, java.awt.event.ActionListener action) {
        // Create transparent vertical wrapper for icon button and label.
        JPanel item = new JPanel();
        item.setOpaque(false);
        item.setLayout(new BoxLayout(item, BoxLayout.Y_AXIS));

        // Build the icon-style button and connect its click action.
        JButton button = new JButton();
        button.setOpaque(false);
        button.setContentAreaFilled(false);
        button.setBorder(BorderFactory.createEmptyBorder());
        ButtonPainter.paintButton(button, iconKey);
        button.setAlignmentX(Component.CENTER_ALIGNMENT);
        button.addActionListener(action);

        // Build centered HTML label under the icon.
        JLabel label = new JLabel("<html><div style='text-align: center;'>" + labelText + "</div></html>", SwingConstants.CENTER);
        label.setFont(UIStyle.getBodyText());
        label.setForeground(UIStyle.BLACK_COLOUR);
        label.setAlignmentX(Component.CENTER_ALIGNMENT);
        label.setPreferredSize(new Dimension(140, 52));
        label.setMaximumSize(new Dimension(140, 52));

        // Assemble and return the completed menu item.
        item.add(button);
        item.add(Box.createRigidArea(new Dimension(0, 12)));
        item.add(label);
        return item;
    }
}
