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
     * Constructs the MainMenuPanel and wires all navigation buttons to the given frame.
     * @param frame the main application frame used for screen navigation and font scale control
     */
    public MainMenuPanel(AppFrame frame) {
        setLayout(new BorderLayout(24, 24));
        setBackground(UIStyle.WHITE_COLOUR);
        setBorder(BorderFactory.createEmptyBorder(48, 48, 48, 48));

        // ---- Title ----
        JLabel title = new JLabel("SushiStream!", SwingConstants.CENTER);
        title.setFont(UIStyle.getTitle());
        title.setForeground(UIStyle.BLACK_COLOUR);

        // ---- Font-size accessibility bar ----
        JPanel fontBar = new JPanel();
        fontBar.setOpaque(false);
        fontBar.setLayout(new BoxLayout(fontBar, BoxLayout.X_AXIS));

        JLabel fontLabel = new JLabel("Text size:  ");
        fontLabel.setFont(UIStyle.getBodyText());
        fontLabel.setForeground(UIStyle.BLACK_COLOUR);
        fontBar.add(fontLabel);

        UIStyle.FontScale active = UIStyle.getScale();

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
     * Creates a small text button for selecting a font size preset.
     * The currently active preset is highlighted in the green accent colour.
     */
    private JButton createFontSizeBtn(AppFrame frame, String label,
            UIStyle.FontScale scale, UIStyle.FontScale active) {
        JButton btn = new JButton(label);
        btn.setFont(UIStyle.getBodyText());
        btn.setFocusable(false);
        btn.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));

        if (scale == active) {
            // Highlight the currently selected size
            btn.setForeground(UIStyle.ACCENT1_COLOUR);
            btn.setFont(UIStyle.getBodyText().deriveFont(java.awt.Font.BOLD));
        } else {
            btn.setForeground(UIStyle.BLACK_COLOUR);
        }

        btn.addActionListener(e -> frame.applyFontScale(scale));
        return btn;
    }

    /**
     * Creates a menu item composed of an icon button and a text label.
     * @param labelText the text to display below the button
     * @param iconKey the ImageID of the icon to paint on the button
     * @param action the action to perform when the button is clicked
     * @return a JPanel containing the icon button and label
     */
    private JPanel createMenuItem(String labelText, ImageID iconKey, java.awt.event.ActionListener action) {
        JPanel item = new JPanel();
        item.setOpaque(false);
        item.setLayout(new BoxLayout(item, BoxLayout.Y_AXIS));

        JButton button = new JButton();
        button.setOpaque(false);
        button.setContentAreaFilled(false);
        button.setBorder(BorderFactory.createEmptyBorder());
        ButtonPainter.paintButton(button, iconKey);
        button.setAlignmentX(Component.CENTER_ALIGNMENT);
        button.addActionListener(action);

        JLabel label = new JLabel(labelText, SwingConstants.CENTER);
        label.setFont(UIStyle.getBodyText());
        label.setForeground(UIStyle.BLACK_COLOUR);
        label.setAlignmentX(Component.CENTER_ALIGNMENT);
        label.setPreferredSize(new Dimension(140, 52));
        label.setMaximumSize(new Dimension(140, 52));

        item.add(button);
        item.add(Box.createRigidArea(new Dimension(0, 12)));
        item.add(label);
        return item;
    }

    /**
     * Confirms if the user wants to exit the application.
     */
    private void confirmExit() {
        JLabel message = new JLabel("Are you sure you want to exit SushiStream?", SwingConstants.CENTER);
        message.setFont(UIStyle.getBodyText());
        message.setForeground(UIStyle.BLACK_COLOUR);

        int choice = JOptionPane.showOptionDialog(
            this,
            message,
            "Confirm Exit",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.QUESTION_MESSAGE,
            null,
            new String[] {"Exit", "Cancel"},
            "Cancel");

        if (choice == JOptionPane.YES_OPTION) {
            System.exit(0);
        }
    }
}
