package com.sushistream.screens;

import com.sushistream.AppFrame;
import com.sushistream.ButtonPainter;
import com.sushistream.ImageID;
import com.sushistream.UIStyle;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

/**
 * Level-selection screen that lets the player choose between Easy, Medium, or
 * Hard.
 * 
 * @author Clara Chen
 */
public class ChooseLevelPanel extends JPanel {

    /**
     * Constructs the level-selection screen.
     * <p>
     * Builds a centred row of three level buttons (Easy, Medium, Hard). Each button
     * checks whether the player has unlocked that difficulty before starting the
     * game;
     * if not, it shows an informational dialog and stays on this screen.
     * ESC and the Back button both return to the player home screen.
     *
     * @param frame The main application frame used for navigation and account data
     *              access.
     */
    public ChooseLevelPanel(AppFrame frame) {
        setLayout(new BorderLayout(16, 16));
        setBackground(UIStyle.WHITE_COLOUR);
        setBorder(BorderFactory.createEmptyBorder(40, 48, 40, 48));

        // Title
        JLabel title = new JLabel("Levels", SwingConstants.CENTER);
        title.setFont(UIStyle.getTitle());
        title.setForeground(UIStyle.BLACK_COLOUR);
        add(title, BorderLayout.NORTH);

        // Centre: three level buttons
        JPanel centerWrapper = new JPanel();
        centerWrapper.setLayout(new BoxLayout(centerWrapper, BoxLayout.Y_AXIS));
        centerWrapper.setOpaque(false);
        centerWrapper.add(javax.swing.Box.createVerticalGlue());

        // Horizontal row of level cards
        JPanel levelsPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 40, 0));
        levelsPanel.setOpaque(false);

        ImageID[] buttonImages = { ImageID.EASY_BUTTON_3, ImageID.MEDIUM_BUTTON_3, ImageID.HARD_BUTTON_3 };
        String[] buttonLabels = { "Easy", "Medium", "Hard" };

        // Build one card per difficulty level
        for (int i = 0; i < 3; i++) {
            final int chosenLevel = i + 1; // 1 = Easy, 2 = Medium, 3 = Hard

            JPanel levelHolder = new JPanel(new BorderLayout(0, 20));
            levelHolder.setOpaque(false);

            // Image button
            JButton levelBtn = new JButton();
            ButtonPainter.paintButton(levelBtn, buttonImages[i]);

            // On click: verify the player has unlocked this difficulty before starting
            levelBtn.addActionListener(e -> {
                String username = frame.getCurrentPlayerUsername();
                if (username != null) {
                    com.sushistream.accounts.Player p = frame.getAccountData().getPlayers().get(username);
                    if (p != null) {
                        // Check unlock flag for the chosen level
                        boolean canPlay = false;
                        if (chosenLevel == 1 && p.isEasyUnlocked())
                            canPlay = true;
                        else if (chosenLevel == 2 && p.isMediumUnlocked())
                            canPlay = true;
                        else if (chosenLevel == 3 && p.isHardUnlocked())
                            canPlay = true;

                        if (!canPlay) {
                            javax.swing.JOptionPane.showMessageDialog(ChooseLevelPanel.this,
                                    "Finish the previous levels to unlock this one!");
                            return;
                        }
                    }
                }
                // Store the chosen level in the frame and navigate to gameplay
                frame.setCurrentLevel(chosenLevel);
                frame.showScreen("gameplay");
            });

            // Text label displayed below the button image
            JLabel textLabel = new JLabel(buttonLabels[i], SwingConstants.CENTER);
            textLabel.setFont(UIStyle.getHeadingOne());
            textLabel.setForeground(UIStyle.BLACK_COLOUR);

            levelHolder.add(levelBtn, BorderLayout.CENTER);
            levelHolder.add(textLabel, BorderLayout.SOUTH);
            levelsPanel.add(levelHolder);
        }

        centerWrapper.add(levelsPanel);
        centerWrapper.add(javax.swing.Box.createVerticalGlue());
        add(centerWrapper, BorderLayout.CENTER);

        // Bottom - Back button
        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        bottomPanel.setOpaque(false);

        JButton backBtn = new JButton();
        ButtonPainter.paintButton(backBtn, ImageID.BACK_BUTTON_3);
        backBtn.addActionListener(e -> frame.showScreen("playerScreen"));

        // ESC key also returns to the player home screen
        getInputMap(javax.swing.JComponent.WHEN_IN_FOCUSED_WINDOW)
                .put(javax.swing.KeyStroke.getKeyStroke("ESCAPE"), "goBack");
        getActionMap().put("goBack", new javax.swing.AbstractAction() {
            @Override
            public void actionPerformed(java.awt.event.ActionEvent e) {
                frame.showScreen("playerScreen");
            }
        });

        bottomPanel.add(backBtn);
        add(bottomPanel, BorderLayout.SOUTH);
    }
}
