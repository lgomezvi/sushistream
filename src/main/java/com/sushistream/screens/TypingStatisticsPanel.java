package com.sushistream.screens;

import com.sushistream.AppFrame;
import com.sushistream.ButtonPainter;
import com.sushistream.ImageID;
import com.sushistream.UIStyle;
import com.sushistream.accounts.Player;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.GridLayout;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import java.util.Locale;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.SwingConstants;

/**
 * Player statistics screen that shows the current user's cumulative typing
 * progress.
 * 
 * @author Clara Chen
 */
public class TypingStatisticsPanel extends JPanel {

    private final AppFrame frame;
    private final JLabel totalWordsValue;
    private final JLabel averageWpmValue;
    private final JLabel peakWpmValue;
    private final JLabel accuracyValue;
    private final JLabel averageErrorsValue;
    private final JLabel totalTimeValue;
    private final JLabel highScoreValue;
    private final JLabel highestLevelValue;
    private final JLabel coinsValue;

    /**
     * Constructs the Typing Statistics screen.
     * <p>
     * Builds a two-column stats grid (label and value) inside a scrollable gray
     * box.
     * Stats are refreshed from the current player's {@link Player} record each time
     * the panel becomes visible via a {@link ComponentAdapter}.
     * ESC and the Back button navigate back to the player home screen.
     *
     * @param frame The main application frame used for navigation and account data
     *              access.
     */
    public TypingStatisticsPanel(AppFrame frame) {
        this.frame = frame;
        setLayout(new BorderLayout(24, 24));
        setBackground(new Color(245, 245, 245));
        setBorder(BorderFactory.createEmptyBorder(48, 48, 48, 48));

        // Title
        JLabel title = new JLabel("<html><div style='text-align: center;'>Your Typing<br>Statistics</div></html>",
                SwingConstants.CENTER);
        title.setFont(UIStyle.getTitle());
        title.setForeground(UIStyle.BLACK_COLOUR);
        add(title, BorderLayout.NORTH);

        // Center Gray Box container
        JPanel centerContainer = new JPanel(new BorderLayout());
        centerContainer.setOpaque(false);
        centerContainer.setBorder(BorderFactory.createEmptyBorder(20, 140, 20, 140));

        JPanel grayBox = new JPanel(new BorderLayout());
        grayBox.setBackground(new Color(217, 217, 217));
        grayBox.setOpaque(true);
        grayBox.setPreferredSize(new Dimension(760, 420));
        grayBox.setBorder(BorderFactory.createEmptyBorder(20, 24, 20, 24));

        // 9 rows × 2 columns: stat name on the left, value on the right
        JPanel statsGrid = new JPanel(new GridLayout(9, 2, 24, 10));
        statsGrid.setOpaque(false);
        statsGrid.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));

        // Initialise all value labels as placeholder dashes
        totalWordsValue = createValueLabel();
        averageWpmValue = createValueLabel();
        peakWpmValue = createValueLabel();
        accuracyValue = createValueLabel();
        averageErrorsValue = createValueLabel();
        totalTimeValue = createValueLabel();
        highScoreValue = createValueLabel();
        highestLevelValue = createValueLabel();
        coinsValue = createValueLabel();

        // Add each stat row (name label then value label)
        statsGrid.add(createNameLabel("Total Words Typed"));
        statsGrid.add(totalWordsValue);
        statsGrid.add(createNameLabel("Average WPM"));
        statsGrid.add(averageWpmValue);
        statsGrid.add(createNameLabel("Peak WPM"));
        statsGrid.add(peakWpmValue);
        statsGrid.add(createNameLabel("Accuracy"));
        statsGrid.add(accuracyValue);
        statsGrid.add(createNameLabel("Average Error Count"));
        statsGrid.add(averageErrorsValue);
        statsGrid.add(createNameLabel("Total Time Played"));
        statsGrid.add(totalTimeValue);
        statsGrid.add(createNameLabel("High Score"));
        statsGrid.add(highScoreValue);
        statsGrid.add(createNameLabel("Highest Level Unlocked"));
        statsGrid.add(highestLevelValue);
        statsGrid.add(createNameLabel("Coins"));
        statsGrid.add(coinsValue);

        // Wrap the grid in a scroll pane with matching gray background
        JScrollPane statsScrollPane = new JScrollPane(
                statsGrid,
                JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED,
                JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        statsScrollPane.setBorder(BorderFactory.createEmptyBorder());
        statsScrollPane.setOpaque(true);
        statsScrollPane.setBackground(new Color(217, 217, 217));
        statsScrollPane.getViewport().setOpaque(true);
        statsScrollPane.getViewport().setBackground(new Color(217, 217, 217));
        statsScrollPane.setPreferredSize(new Dimension(700, 360));
        statsScrollPane.getVerticalScrollBar().setUnitIncrement(24);
        statsScrollPane.getVerticalScrollBar().setBlockIncrement(72);

        grayBox.add(statsScrollPane, BorderLayout.CENTER);
        centerContainer.add(grayBox, BorderLayout.CENTER);
        add(centerContainer, BorderLayout.CENTER);

        // Refresh stats every time this panel becomes the visible card
        addComponentListener(new ComponentAdapter() {
            @Override
            public void componentShown(ComponentEvent e) {
                refreshStats();
            }
        });

        // Bottom Bar
        JPanel bottomBar = new JPanel(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 0, 0));
        bottomBar.setOpaque(false);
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
        bottomBar.add(backBtn);

        add(bottomBar, BorderLayout.SOUTH);
    }

    /**
     * Creates a bold heading-style label for a stat name.
     *
     * @param text The display name of the statistic (a colon is appended
     *             automatically).
     * @return A styled {@link JLabel} suitable for the left column of the stats
     *         grid.
     */
    private JLabel createNameLabel(String text) {
        JLabel label = new JLabel(text + ":");
        label.setFont(UIStyle.getHeadingTwo());
        label.setForeground(UIStyle.BLACK_COLOUR);
        return label;
    }

    /**
     * Creates a plain body-text label pre-filled with a dash placeholder.
     * Values are populated later by {@link #refreshStats()}.
     *
     * @return A styled {@link JLabel} suitable for the right column of the stats
     *         grid.
     */
    private JLabel createValueLabel() {
        JLabel label = new JLabel("-");
        label.setFont(UIStyle.getBodyText());
        label.setForeground(Color.BLACK);
        return label;
    }

    /**
     * Populates all stat labels from the currently logged-in player's data.
     * Falls back to {@link #setEmptyStats()} if no player is found.
     */
    private void refreshStats() {
        String username = frame.getCurrentPlayerUsername();
        if (username == null) {
            setEmptyStats();
            return;
        }

        Player player = frame.getAccountData().getPlayers().get(username);
        if (player == null) {
            setEmptyStats();
            return;
        }

        // Populate each label with the player's live data
        totalWordsValue.setText(String.valueOf(player.getTotalWordsTyped()));
        averageWpmValue.setText(formatDouble(player.getAverageWPM()));
        peakWpmValue.setText(formatDouble(player.getPeakWPM()));
        accuracyValue.setText(formatPercent(player.getAccuracy()));
        averageErrorsValue.setText(formatDouble(player.getAverageErrorCount()) + " letters per game");
        totalTimeValue.setText(formatDuration(player.getTotalTimePlayed()));
        highScoreValue.setText(String.valueOf(player.getHighScore()));
        highestLevelValue.setText(levelLabel(player.getHighestLevelUnlocked()));
        coinsValue.setText(String.valueOf(player.getCoins()));
    }

    /**
     * Resets all stat labels to a dash, used when no player is logged in.
     */
    private void setEmptyStats() {
        totalWordsValue.setText("-");
        averageWpmValue.setText("-");
        peakWpmValue.setText("-");
        accuracyValue.setText("-");
        averageErrorsValue.setText("-");
        totalTimeValue.setText("-");
        highScoreValue.setText("-");
        highestLevelValue.setText("-");
        coinsValue.setText("-");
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
     * Converts a duration in milliseconds to a human-readable {@code HH:MM:SS}
     * string.
     *
     * @param millis Total time played in milliseconds.
     * @return A formatted string like {@code "01h 23m 45s"}.
     */
    private String formatDuration(long millis) {
        long totalSeconds = millis / 1000;
        long hours = totalSeconds / 3600;
        long minutes = (totalSeconds % 3600) / 60;
        long seconds = totalSeconds % 60;
        return String.format(Locale.US, "%02dh %02dm %02ds", hours, minutes, seconds);
    }

    /**
     * Converts a numeric highest-level value into its display name.
     *
     * @param highestLevelUnlocked The highest level the player has unlocked (1, 2,
     *                             or 3).
     * @return {@code "Easy"}, {@code "Medium"}, or {@code "Hard"}.
     */
    private String levelLabel(int highestLevelUnlocked) {
        if (highestLevelUnlocked <= 1)
            return "Easy";
        if (highestLevelUnlocked == 2)
            return "Medium";
        return "Hard";
    }
}
