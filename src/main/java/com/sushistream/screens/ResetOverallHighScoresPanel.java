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

    public ResetOverallHighScoresPanel(AppFrame frame){
        setLayout(new BorderLayout(16, 16));
        setBackground(UIStyle.WHITE_COLOUR);
        setBorder(BorderFactory.createEmptyBorder(36, 48, 36, 48));

        JPanel center = new JPanel();
        center.setOpaque(false);
        center.setLayout(new BoxLayout(center, BoxLayout.Y_AXIS));

        JLabel title = new JLabel("<html><div style='text-align: center;'>Reset Overall<br>High Scores</div></html>", SwingConstants.CENTER);
        title.setFont(UIStyle.getTitle());
        title.setForeground(UIStyle.BLACK_COLOUR);
        title.setAlignmentX(CENTER_ALIGNMENT);

        JLabel prompt = new JLabel("Are you sure?", SwingConstants.CENTER);
        prompt.setFont(UIStyle.getBodyText());
        prompt.setForeground(UIStyle.BLACK_COLOUR);
        prompt.setAlignmentX(CENTER_ALIGNMENT);

        JButton yesButton = new JButton("Yes");
        yesButton.setFont(UIStyle.getBodyText());
        yesButton.setBackground(UIStyle.BUTTON_COLOUR);
        yesButton.setForeground(UIStyle.BLACK_COLOUR);
        yesButton.setOpaque(true);
        yesButton.setContentAreaFilled(true);
        yesButton.setBorder(BorderFactory.createEmptyBorder(10, 28, 10, 28));
        yesButton.setAlignmentX(CENTER_ALIGNMENT);
        yesButton.addActionListener(e -> {
            frame.getAccountData().clearGlobalHighScores();
            for (com.sushistream.accounts.Player player : frame.getAccountData().getPlayers().values()) {
                player.setHighScore(0);
            }
            try {
                frame.getAccountStore().save(frame.getAccountData());
                confirmationLabel.setText("Overall high scores reset successfully.");
            } catch (java.io.IOException ex) {
                confirmationLabel.setText("Error: could not reset high scores.");
            }
        });

        confirmationLabel.setFont(UIStyle.getBodyText());
        confirmationLabel.setOpaque(false);
        confirmationLabel.setHorizontalAlignment(SwingConstants.CENTER);
        confirmationLabel.setAlignmentX(CENTER_ALIGNMENT);
        confirmationLabel.setPreferredSize(new Dimension(380, 42));
        confirmationLabel.setMaximumSize(new Dimension(380, 42));

        center.add(Box.createVerticalGlue());
        center.add(title);
        center.add(Box.createRigidArea(new Dimension(0, 16)));
        center.add(prompt);
        center.add(Box.createRigidArea(new Dimension(0, 18)));
        center.add(yesButton);
        center.add(Box.createRigidArea(new Dimension(0, 20)));
        center.add(confirmationLabel);
        center.add(Box.createVerticalGlue());

        add(center, BorderLayout.CENTER);

        JPanel bottomBar = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        bottomBar.setOpaque(false);
        JButton backBtn = new JButton();
        ButtonPainter.paintButton(backBtn, ImageID.BACK_BUTTON_3);
        backBtn.addActionListener(e -> frame.showScreen("adminControls"));

        getInputMap(javax.swing.JComponent.WHEN_IN_FOCUSED_WINDOW).put(javax.swing.KeyStroke.getKeyStroke("ESCAPE"), "goBack");
        getActionMap().put("goBack", new javax.swing.AbstractAction() {
            @Override
            public void actionPerformed(java.awt.event.ActionEvent e) {
                frame.showScreen("adminControls");
            }
        });
        bottomBar.add(backBtn);
        add(bottomBar, BorderLayout.SOUTH);
    }
}
