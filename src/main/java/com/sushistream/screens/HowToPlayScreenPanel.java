package com.sushistream.screens;

import com.sushistream.AppFrame;
import com.sushistream.ButtonPainter;
import com.sushistream.AssetLibrary;
import com.sushistream.ImageID;
import com.sushistream.UIStyle;
import javax.swing.*;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.BorderLayout;
/**
 * The HowToPlayScreenPanel class provides a scrollable instruction manual for the game.
 * It features text-only content styled according to UIStyle, with generous padding on all sides.
 * This panel explains the core mechanics, health system, scoring, and power-ups.
 * 
 * @author Kathy Dong
 */
public class HowToPlayScreenPanel extends JPanel {

    /** The container for the scrollable instruction entries. */
    private final JPanel scrollContent;

    /**
     * Constructs a new HowToPlayScreenPanel.
     * Sets up the scrollable layout, title, and "Back" navigation.
     * 
     * @param frame The main application frame used for screen switching.
     */
    public HowToPlayScreenPanel(AppFrame frame) {
        setLayout(new BorderLayout());
        setBackground(UIStyle.WHITE_COLOUR);

        // Title Area with padding
        JLabel titleLabel = new JLabel("How to Play", SwingConstants.LEFT);
        titleLabel.setFont(UIStyle.TITLE);
        titleLabel.setForeground(UIStyle.ACCENT1_COLOUR);
        titleLabel.setBorder(BorderFactory.createEmptyBorder(40, 60, 20, 60));
        add(titleLabel, BorderLayout.NORTH);

        // Scroll Content Panel with internal padding on all sides
        scrollContent = new JPanel();
        scrollContent.setLayout(new BoxLayout(scrollContent, BoxLayout.Y_AXIS));
        scrollContent.setBackground(UIStyle.WHITE_COLOUR);
        scrollContent.setBorder(BorderFactory.createEmptyBorder(10, 60, 40, 60));

        // Instructions
        addInstructions();

        // Bottom Navigation (Back Button only) with padding
        JPanel bottomBar = new JPanel(new FlowLayout(FlowLayout.LEFT));
        bottomBar.setOpaque(false);
        bottomBar.setBorder(BorderFactory.createEmptyBorder(10, 60, 40, 60));

        JButton backBtn = new JButton();
        backBtn.setOpaque(false);
        backBtn.setContentAreaFilled(false);
        backBtn.setBorder(BorderFactory.createEmptyBorder());
        ButtonPainter.paintButton(backBtn, ImageID.BACK_BUTTON_3);
        backBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        backBtn.addActionListener(e -> frame.showScreen("mainMenu"));
        bottomBar.add(backBtn);

        // Scroll Pane Setup
        JScrollPane scrollPane = new JScrollPane(scrollContent);
        scrollPane.setBorder(null);
        scrollPane.setOpaque(false);
        scrollPane.getViewport().setOpaque(false);
        scrollPane.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);
        add(scrollPane, BorderLayout.CENTER);
        add(bottomBar, BorderLayout.SOUTH);

        getInputMap(javax.swing.JComponent.WHEN_IN_FOCUSED_WINDOW).put(javax.swing.KeyStroke.getKeyStroke("ESCAPE"), "goBack");
        getActionMap().put("goBack", new javax.swing.AbstractAction() {
            @Override
            public void actionPerformed(java.awt.event.ActionEvent e) {
                frame.showScreen("mainMenu");
            }
        });
    }

    /**
     * Populates the scroll content with all game instruction sections.
     */
    private void addInstructions() {
        // The Basics
        addHeader("The Basics", UIStyle.HEADING_ONE);
        addBody("Type the word on the screen.");
        addBody("Correct letters will turn green, and mistakes will turn red.");
        addBody("Press the Enter key to submit the word. If the word is perfectly typed, your character will eat the sushi, and the next plate in line becomes active!");
        addBody("Choose your difficulty! Level 1 is a relaxed pace, Level 2 speeds things up, and Level 3 is for typing masters. You can only move on to the next level once you have completed the previous level.");

        // Health
        addHeader("Health", UIStyle.HEADING_ONE);
        addBody("Time is ticking. If a plate reaches the end of the belt before you type the full word, it shatters on the floor.");
        addBody("Watch your errors. Pressing Enter while your word still has red, incorrect letters will also cause you to fail that plate.");
        addBody("Food Waste Strikes. Every shattered or failed plate gives you a strike. If you collect five strikes, the level ends!");

        // Maximizing Your Score
        addHeader("Maximizing Your Score", UIStyle.HEADING_ONE);
        addBody("The faster you finish a word before it falls off the belt, the more bonus points you get.");
        addBody("You get maximum points for perfect typing. Using the Backspace key once reduces your score slightly, and using it multiple times reduces it further.");

        // Power-Ups
        addHeader("Power-Ups", UIStyle.HEADING_ONE);
        addBody("<b>Lifesaver:</b> Type 10 correct words in a row to earn a Lifesaver. This will automatically block your next Food Waste Strike!");
        addBody("<b>Sushi Frenzy:</b> Type 5 correct words in a row without using the Backspace key to trigger a 10-second frenzy where all points are doubled.");

        // The Shop
        addHeader("The Shop", UIStyle.HEADING_ONE);
        addBody("All those points you earn aren't just for the leaderboard. They also convert into coins! Head to the Item Shop from the main menu to spend your coins on fun accessories for your character!");

        // Keyboard Shortcuts
        addHeader("Keyboard Shortcuts", UIStyle.HEADING_ONE);
        addBody("<b>ESC:</b> Press the Escape key at any time to instantly go back to the previous menu, or to pause and safely quit an active game.");
        addBody("<b>ENTER:</b> Use the Enter key to quickly submit your details on the login and account creation menus, or to submit your typed word during gameplay.");
    }

    /**
     * Adds a header label to the instruction list.
     * 
     * @param text The text to display in the header.
     * @param font The font style to apply to the header.
     */
    private void addHeader(String text, Font font) {
        JLabel label = new JLabel(text, SwingConstants.LEFT);
        label.setFont(font);
        label.setForeground(UIStyle.ACCENT2_COLOUR);
        label.setAlignmentX(Component.LEFT_ALIGNMENT);
        label.setBorder(BorderFactory.createEmptyBorder(25, 0, 10, 0));
        scrollContent.add(label);
    }

    /**
     * Adds a body text paragraph to the instruction list.
     * The text is wrapped in HTML to support word wrapping within a fixed width.
     * 
     * @param text The descriptive text to display.
     */
    private void addBody(String text) {
        // Use a container with horizontal flow to allow the layout to handle centering/padding equally
        JPanel wrapper = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        wrapper.setOpaque(false);
        wrapper.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        // Using a width of 700 to ensure it fits within common 1080p widths with 60px padding
        JLabel label = new JLabel("<html><div style='width: 700px;'>" + text + "</div></html>", SwingConstants.LEFT);
        label.setFont(UIStyle.BODY_TEXT);
        label.setForeground(UIStyle.BLACK_COLOUR);
        label.setBorder(BorderFactory.createEmptyBorder(8, 0, 8, 0));
        
        wrapper.add(label);
        scrollContent.add(wrapper);
    }
}
