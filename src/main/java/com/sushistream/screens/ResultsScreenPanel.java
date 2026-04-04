package com.sushistream.screens;

import com.sushistream.AppFrame;
import com.sushistream.ButtonPainter;
import com.sushistream.ImageID;
import com.sushistream.UIStyle;
import com.sushistream.gameplay_logic.SessionStats;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.GridLayout;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import java.util.Locale;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

/**
 * Post-game summary screen that displays the session score, stats, and navigation options.
 * 
 * @author Clara Chen
 */
public class ResultsScreenPanel extends JPanel {

    private final AppFrame frame;
    private final JLabel title;
    private final JLabel scoreLabel;
    private final JLabel highScoreLabel;
    private final JLabel wordsTypedLabel;
    private final JLabel accuracyLabel;
    private final JLabel peakWpmLabel;
    private final JLabel timePlayedLabel;
    private final JLabel coinsEarnedLabel;

    public ResultsScreenPanel(AppFrame frame) {
        this.frame = frame;
        setLayout(new BorderLayout(24, 24));
        setBackground(new Color(245, 245, 245));
        setBorder(BorderFactory.createEmptyBorder(64, 64, 64, 64));

        // Center Wrapper
        JPanel centerWrapper = new JPanel();
        centerWrapper.setOpaque(false);
        centerWrapper.setLayout(new BoxLayout(centerWrapper, BoxLayout.Y_AXIS));
        centerWrapper.add(Box.createVerticalGlue());
        
        // 1. Title
        title = new JLabel("[results message]", SwingConstants.CENTER);
        title.setFont(new java.awt.Font("SansSerif", java.awt.Font.BOLD, 64));
        title.setForeground(UIStyle.BLACK_COLOUR);
        title.setAlignmentX(Component.CENTER_ALIGNMENT);
        centerWrapper.add(title);
        
        centerWrapper.add(Box.createRigidArea(new Dimension(0, 48)));

        // 2. Stats Lines
        scoreLabel = createStatLine("Score: -");
        centerWrapper.add(scoreLabel);
        centerWrapper.add(Box.createRigidArea(new Dimension(0, 16)));
        highScoreLabel = createStatLine("High Score: -");
        centerWrapper.add(highScoreLabel);
        centerWrapper.add(Box.createRigidArea(new Dimension(0, 16)));
        wordsTypedLabel = createStatLine("Words Typed: -");
        centerWrapper.add(wordsTypedLabel);
        centerWrapper.add(Box.createRigidArea(new Dimension(0, 12)));
        accuracyLabel = createStatLine("Accuracy: -");
        centerWrapper.add(accuracyLabel);
        centerWrapper.add(Box.createRigidArea(new Dimension(0, 12)));
        peakWpmLabel = createStatLine("Peak WPM: -");
        centerWrapper.add(peakWpmLabel);
        centerWrapper.add(Box.createRigidArea(new Dimension(0, 12)));
        timePlayedLabel = createStatLine("Time Played: -");
        centerWrapper.add(timePlayedLabel);
        centerWrapper.add(Box.createRigidArea(new Dimension(0, 12)));
        coinsEarnedLabel = createStatLine("Coins Earned: -");
        centerWrapper.add(coinsEarnedLabel);

        centerWrapper.add(Box.createRigidArea(new Dimension(0, 64)));

        // 3. Buttons Row
        JPanel buttonsRow = new JPanel(new GridLayout(1, 3, 48, 0));
        buttonsRow.setOpaque(false);
        buttonsRow.setMaximumSize(new Dimension(500, 180));

        buttonsRow.add(createRectangleItem(ImageID.NEXT_BUTTON_3, "Next Level", e -> {
            String message = frame.getGameplayResultMessage();
            if (message != null && message.trim().toLowerCase().startsWith("level completed")) {
                int currentLevel = frame.getCurrentLevel();
                int nextLevel = currentLevel + 1;
                
                String username = frame.getCurrentPlayerUsername();
                if (username != null) {
                    com.sushistream.accounts.Player p = frame.getAccountData().getPlayers().get(username);
                    if (p != null) {
                        p.setHighestLevelUnlocked(nextLevel);
                        
                        try {
                            frame.getAccountStore().save(frame.getAccountData());
                        } catch (Exception ex) {
                            ex.printStackTrace();
                        }
                    }
                }

                if (nextLevel <= 3) {
                    frame.setCurrentLevel(nextLevel);
                    frame.showScreen("gameplay");
                } else {
                    frame.showScreen("chooseLevel");
                }
            } else {
                frame.showScreen("chooseLevel");
            }
        }));
                
        buttonsRow.add(createRectangleItem(ImageID.RETRY_BUTTON_3, "Play Again", e -> {
            frame.showScreen("gameplay");
        }));
                
        buttonsRow.add(createRectangleItem(ImageID.BACK_BUTTON_3, "Go Back", e -> {
            frame.showScreen("playerScreen");
        }));

        centerWrapper.add(buttonsRow);
        centerWrapper.add(Box.createVerticalGlue());
        
        add(centerWrapper, BorderLayout.CENTER);

        addComponentListener(new ComponentAdapter() {
            @Override
            public void componentShown(ComponentEvent e) {
                String message = frame.getGameplayResultMessage();
                if (message == null || message.isBlank()) {
                    title.setText("[results message]");
                } else {
                    title.setText(message);
                }

                SessionStats stats = frame.getLastSessionStats();
                scoreLabel.setText("Score: " + frame.getLastSessionScore());
                highScoreLabel.setText("High Score: " + frame.getLastSessionHighScore());
                coinsEarnedLabel.setText("Coins Earned: " + frame.getLastSessionCoinsEarned());

                if (stats == null) {
                    wordsTypedLabel.setText("Words Typed: -");
                    accuracyLabel.setText("Accuracy: -");
                    peakWpmLabel.setText("Peak WPM: -");
                    timePlayedLabel.setText("Time Played: -");
                    return;
                }

                wordsTypedLabel.setText("Words Typed: " + stats.getWordsTyped());
                accuracyLabel.setText("Accuracy: " + formatPercent(stats.getAccuracy()));
                peakWpmLabel.setText("Peak WPM: " + formatDouble(stats.getPeakWPM()));
                timePlayedLabel.setText("Time Played: " + formatDuration(stats.getTimePlayed()));
            }
        });
    }

    private String formatDouble(double value) {
        return String.format(Locale.US, "%.2f", value);
    }

    private String formatPercent(double value) {
        return String.format(Locale.US, "%.2f%%", value * 100.0);
    }

    private String formatDuration(long millis) {
        long totalSeconds = millis / 1000;
        long hours = totalSeconds / 3600;
        long minutes = (totalSeconds % 3600) / 60;
        long seconds = totalSeconds % 60;
        return String.format(Locale.US, "%02dh %02dm %02ds", hours, minutes, seconds);
    }

    private JLabel createStatLine(String text) {
        JLabel label = new JLabel(text, SwingConstants.CENTER);
        label.setFont(UIStyle.getBodyText()); 
        label.setForeground(UIStyle.BLACK_COLOUR);
        label.setAlignmentX(Component.CENTER_ALIGNMENT);
        return label;
    }

    private JPanel createRectangleItem(ImageID imageID, String labelText, java.awt.event.ActionListener action) {
        JPanel item = new JPanel();
        item.setOpaque(false);
        item.setLayout(new BoxLayout(item, BoxLayout.Y_AXIS));

        JButton button = new JButton();
        ButtonPainter.paintButton(button, imageID);
        button.setAlignmentX(Component.CENTER_ALIGNMENT);
        button.addActionListener(action);

        JLabel label = new JLabel(labelText, SwingConstants.CENTER);
        label.setFont(UIStyle.getHeadingTwo()); 
        label.setForeground(UIStyle.BLACK_COLOUR);
        label.setAlignmentX(Component.CENTER_ALIGNMENT);

        item.add(button);
        item.add(Box.createRigidArea(new Dimension(0, 12)));
        item.add(label);
        return item;
    }
}
