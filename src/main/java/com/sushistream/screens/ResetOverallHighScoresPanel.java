package com.sushistream.screens;

import com.sushistream.AppFrame;
import com.sushistream.ButtonPainter;
import com.sushistream.ImageID;
import com.sushistream.UIStyle;
import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

/**
 * Confirmation screen that clears the global leaderboard and player high scores.
 * 
 * @author Sarina Cheng
 */
public class ResetOverallHighScoresPanel extends JPanel {

    private JLabel confirmationLabel = new JLabel(" ", SwingConstants.CENTER);

    /**
     * Builds the high-score reset confirmation UI and wires reset/save behavior.
     *
     * @param frame root frame used to mutate and persist account data
     */
    public ResetOverallHighScoresPanel(AppFrame frame){
        // Configure panel shell styling.
        setLayout(new BorderLayout(16, 16));
        setBackground(UIStyle.WHITE_COLOUR);
        setBorder(BorderFactory.createEmptyBorder(36, 48, 36, 48));

        // Build center stack that holds title, prompt, action, and feedback.
        JPanel center = new JPanel();
        center.setOpaque(false);
        center.setLayout(new BoxLayout(center, BoxLayout.Y_AXIS));

        // Create screen title.
        JLabel title = new JLabel("<html><div style='text-align: center;'>Reset Overall<br>High Scores</div></html>", SwingConstants.CENTER);
        title.setFont(UIStyle.getTitle());
        title.setForeground(UIStyle.BLACK_COLOUR);
        title.setAlignmentX(CENTER_ALIGNMENT);

        // Create confirmation prompt text.
        JLabel prompt = new JLabel("Are you sure?", SwingConstants.CENTER);
        prompt.setFont(UIStyle.getBodyText());
        prompt.setForeground(UIStyle.BLACK_COLOUR);
        prompt.setAlignmentX(CENTER_ALIGNMENT);

        // Build and style the destructive confirmation button.
        JButton yesButton = new JButton("Yes");
        yesButton.setFont(UIStyle.getBodyText());
        yesButton.setBackground(UIStyle.BUTTON_COLOUR);
        yesButton.setForeground(UIStyle.BLACK_COLOUR);
        yesButton.setOpaque(true);
        yesButton.setContentAreaFilled(true);
        yesButton.setBorder(BorderFactory.createEmptyBorder(10, 28, 10, 28));
        yesButton.setAlignmentX(CENTER_ALIGNMENT);
        yesButton.addActionListener(e -> {
            // Keep leaderboard and per-player high scores consistent after reset.
            frame.getAccountData().clearGlobalHighScores();
            for (com.sushistream.accounts.Player player : frame.getAccountData().getPlayers().values()) {
                // Clear each player's personal high score alongside global entries.
                player.setHighScore(0);
            }
            try {
                // Persist reset changes so they survive app restart.
                frame.getAccountStore().save(frame.getAccountData());
                confirmationLabel.setText("Overall high scores reset successfully.");
            } catch (java.io.IOException ex) {
                // Show inline error feedback when save fails.
                confirmationLabel.setText("Error: could not reset high scores.");
            }
        });

        // Configure the status label that reports reset success/failure.
        confirmationLabel.setFont(UIStyle.BODY_TEXT);
        confirmationLabel.setOpaque(false);
        confirmationLabel.setHorizontalAlignment(SwingConstants.CENTER);
        confirmationLabel.setAlignmentX(CENTER_ALIGNMENT);
        confirmationLabel.setPreferredSize(new Dimension(380, 42));
        confirmationLabel.setMaximumSize(new Dimension(380, 42));

        // Assemble center content with spacing for visual rhythm.
        center.add(Box.createVerticalGlue());
        center.add(title);
        center.add(Box.createRigidArea(new Dimension(0, 16)));
        center.add(prompt);
        center.add(Box.createRigidArea(new Dimension(0, 18)));
        center.add(yesButton);
        center.add(Box.createRigidArea(new Dimension(0, 20)));
        center.add(confirmationLabel);
        center.add(Box.createVerticalGlue());

        // Mount center content.
        add(center, BorderLayout.CENTER);

        // Build bottom bar with back navigation.
        JPanel bottomBar = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        bottomBar.setOpaque(false);
        JButton backBtn = new JButton();
        ButtonPainter.paintButton(backBtn, ImageID.BACK_BUTTON_3);
        backBtn.addActionListener(e -> frame.showScreen("adminControls"));

        getInputMap(javax.swing.JComponent.WHEN_IN_FOCUSED_WINDOW).put(javax.swing.KeyStroke.getKeyStroke("ESCAPE"), "goBack");
        getActionMap().put("goBack", new javax.swing.AbstractAction() {
            @Override
            public void actionPerformed(java.awt.event.ActionEvent e) {
                // Allow keyboard navigation back to the admin controls page.
                frame.showScreen("adminControls");
            }
        });
        bottomBar.add(backBtn);
        add(bottomBar, BorderLayout.SOUTH);
    }
}
