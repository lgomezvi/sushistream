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

    /**
     * Constructs the Results Screen panel.
     * <p>
     * Builds a centred layout with the results message title, a column of stat labels,
     * and three navigation buttons (Next Level, Play Again, Go Back). All labels are
     * populated via a {@link ComponentAdapter} that fires each time the panel becomes
     * visible, pulling data set by {@link AppFrame#setLastGameplayResults}.
     *
     * @param frame The main application frame used for navigation and session data access.
     */
    public ResultsScreenPanel(AppFrame frame) {
        this.frame = frame;
        setLayout(new BorderLayout(24, 24));
        setBackground(new Color(245, 245, 245));
        setBorder(BorderFactory.createEmptyBorder(64, 64, 64, 64));

        // --- Centre wrapper: vertically centred content column ---
        JPanel centerWrapper = new JPanel();
        centerWrapper.setOpaque(false);
        centerWrapper.setLayout(new BoxLayout(centerWrapper, BoxLayout.Y_AXIS));
        centerWrapper.add(Box.createVerticalGlue());

        // 1. Results message title (e.g. "Level completed!" or "No more lives, game over!")
        title = new JLabel("[results message]", SwingConstants.CENTER);
        title.setFont(new java.awt.Font("SansSerif", java.awt.Font.BOLD, 64));
        title.setForeground(UIStyle.BLACK_COLOUR);
        title.setAlignmentX(Component.CENTER_ALIGNMENT);
        centerWrapper.add(title);

        centerWrapper.add(Box.createRigidArea(new Dimension(0, 48)));

        // 2. Per-session stat lines
        scoreLabel      = createStatLine("Score: -");
        centerWrapper.add(scoreLabel);
        centerWrapper.add(Box.createRigidArea(new Dimension(0, 16)));
        highScoreLabel  = createStatLine("High Score: -");
        centerWrapper.add(highScoreLabel);
        centerWrapper.add(Box.createRigidArea(new Dimension(0, 16)));
        wordsTypedLabel = createStatLine("Words Typed: -");
        centerWrapper.add(wordsTypedLabel);
        centerWrapper.add(Box.createRigidArea(new Dimension(0, 12)));
        accuracyLabel   = createStatLine("Accuracy: -");
        centerWrapper.add(accuracyLabel);
        centerWrapper.add(Box.createRigidArea(new Dimension(0, 12)));
        peakWpmLabel    = createStatLine("Peak WPM: -");
        centerWrapper.add(peakWpmLabel);
        centerWrapper.add(Box.createRigidArea(new Dimension(0, 12)));
        timePlayedLabel = createStatLine("Time Played: -");
        centerWrapper.add(timePlayedLabel);
        centerWrapper.add(Box.createRigidArea(new Dimension(0, 12)));
        coinsEarnedLabel = createStatLine("Coins Earned: -");
        centerWrapper.add(coinsEarnedLabel);

        centerWrapper.add(Box.createRigidArea(new Dimension(0, 64)));

        // 3. Navigation buttons row
        JPanel buttonsRow = new JPanel(new GridLayout(1, 3, 48, 0));
        buttonsRow.setOpaque(false);
        buttonsRow.setMaximumSize(new Dimension(500, 180));

        // "Next Level" — advances to the next difficulty if the level was cleared
        buttonsRow.add(createRectangleItem(ImageID.NEXT_BUTTON_3, "Next Level", e -> {
            String message = frame.getGameplayResultMessage();
            if (message != null && message.trim().toLowerCase().startsWith("level completed")) {
                int currentLevel = frame.getCurrentLevel();
                int nextLevel = currentLevel + 1;

                // Unlock the next level in the player's profile and persist it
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

                // Navigate to gameplay (next level) or level select if finished all levels
                if (nextLevel <= 3) {
                    frame.setCurrentLevel(nextLevel);
                    frame.showScreen("gameplay");
                } else {
                    frame.showScreen("chooseLevel");
                }
            } else {
                // Level was not cleared — go to level select instead
                frame.showScreen("chooseLevel");
            }
        }));

        // "Play Again" — restarts at the same level
        buttonsRow.add(createRectangleItem(ImageID.RETRY_BUTTON_3, "Play Again", e -> {
            frame.showScreen("gameplay");
        }));

        // "Go Back" — returns to the player home screen
        buttonsRow.add(createRectangleItem(ImageID.BACK_BUTTON_3, "Go Back", e -> {
            frame.showScreen("playerScreen");
        }));

        centerWrapper.add(buttonsRow);
        centerWrapper.add(Box.createVerticalGlue());

        add(centerWrapper, BorderLayout.CENTER);

        // Populate all labels with fresh session data each time this screen is shown
        addComponentListener(new ComponentAdapter() {
            @Override
            public void componentShown(ComponentEvent e) {
                // Update the results title
                String message = frame.getGameplayResultMessage();
                title.setText((message == null || message.isBlank()) ? "[results message]" : message);

                // Always-visible score/high-score/coins
                SessionStats stats = frame.getLastSessionStats();
                scoreLabel.setText("Score: "        + frame.getLastSessionScore());
                highScoreLabel.setText("High Score: " + frame.getLastSessionHighScore());
                coinsEarnedLabel.setText("Coins Earned: " + frame.getLastSessionCoinsEarned());

                // Session stats — show dashes if stats are unavailable
                if (stats == null) {
                    wordsTypedLabel.setText("Words Typed: -");
                    accuracyLabel.setText("Accuracy: -");
                    peakWpmLabel.setText("Peak WPM: -");
                    timePlayedLabel.setText("Time Played: -");
                    return;
                }

                wordsTypedLabel.setText("Words Typed: " + stats.getWordsTyped());
                accuracyLabel.setText("Accuracy: "   + formatPercent(stats.getAccuracy()));
                peakWpmLabel.setText("Peak WPM: "    + formatDouble(stats.getPeakWPM()));
                timePlayedLabel.setText("Time Played: " + formatDuration(stats.getTimePlayed()));
            }
        });
    }

    /**
     * Formats a {@code double} to two decimal places.
     *
     * @param value The value to format.
     * @return A string like {@code "42.50"}.
     */
    private String formatDouble(double value) {
        return String.format(Locale.US, "%.2f", value);
    }

    /**
     * Formats a ratio (0.0–1.0) as a percentage string.
     *
     * @param value The accuracy ratio (e.g. {@code 0.85} for 85%).
     * @return A string like {@code "85.00%"}.
     */
    private String formatPercent(double value) {
        return String.format(Locale.US, "%.2f%%", value * 100.0);
    }

    /**
     * Converts a duration in milliseconds to a human-readable {@code HH:MM:SS} string.
     *
     * @param millis Total time played in milliseconds.
     * @return A formatted string like {@code "01h 23m 45s"}.
     */
    private String formatDuration(long millis) {
        long totalSeconds = millis / 1000;
        long hours   = totalSeconds / 3600;
        long minutes = (totalSeconds % 3600) / 60;
        long seconds = totalSeconds % 60;
        return String.format(Locale.US, "%02dh %02dm %02ds", hours, minutes, seconds);
    }

    /**
     * Creates a centred stat line label with body-text styling.
     *
     * @param text The initial placeholder text (e.g. {@code "Score: -"}).
     * @return A styled {@link JLabel} ready to be inserted into the centre column.
     */
    private JLabel createStatLine(String text) {
        JLabel label = new JLabel(text, SwingConstants.CENTER);
        label.setFont(UIStyle.getBodyText());
        label.setForeground(UIStyle.BLACK_COLOUR);
        label.setAlignmentX(Component.CENTER_ALIGNMENT);
        return label;
    }

    /**
     * Creates a navigation tile consisting of an image button above a text label.
     *
     * @param imageID   The {@link ImageID} for the button icon.
     * @param labelText The caption displayed below the button.
     * @param action    The action to perform when the button is clicked.
     * @return A {@link JPanel} containing the button and its label.
     */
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
