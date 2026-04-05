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
 * Admin facing typing statistics for the currently inspected player account.
 * 
 * @author Sarina Cheng
 */
public class PlayerTypingStatisticsPanel extends JPanel {

    private final AppFrame frame;
    private final JLabel title;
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
     * Builds the inspected-player statistics screen and wires auto-refresh when shown.
     *
     * @param frame root frame used to resolve the currently inspected player
     */
    public PlayerTypingStatisticsPanel(AppFrame frame) {
        this.frame = frame;

        // Configure panel shell styling.
        setLayout(new BorderLayout(24, 24));
        setBackground(new Color(245, 245, 245));
        setBorder(BorderFactory.createEmptyBorder(48, 48, 48, 48));

        // Add title at the top of the screen.
        title = new JLabel("Typing Statistics", SwingConstants.CENTER);
        title.setFont(UIStyle.getTitle());
        title.setForeground(UIStyle.BLACK_COLOUR);
        add(title, BorderLayout.NORTH);

        // Refresh values every time this panel becomes visible.
        addComponentListener(new ComponentAdapter() {
            @Override
            public void componentShown(ComponentEvent e) {
                // Pull latest values each time the screen becomes visible.
                refreshStats();
            }
        });

        // Create centered container used to keep the stats card narrow and readable.
        JPanel centerContainer = new JPanel(new BorderLayout());
        centerContainer.setOpaque(false);
        centerContainer.setBorder(BorderFactory.createEmptyBorder(20, 140, 20, 140));

        // Create gray card that wraps the scrollable stats grid.
        JPanel grayBox = new JPanel(new BorderLayout());
        grayBox.setBackground(new Color(217, 217, 217)); // Wireframe Light Gray
        grayBox.setOpaque(true);
        grayBox.setPreferredSize(new Dimension(760, 420));
        grayBox.setBorder(BorderFactory.createEmptyBorder(20, 24, 20, 24));

        // Create two-column grid for metric names and values.
        JPanel statsGrid = new JPanel(new GridLayout(9, 2, 24, 10));
        statsGrid.setOpaque(false);
        statsGrid.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));

        // Initialize all right-column value labels once.
        totalWordsValue = createValueLabel();
        averageWpmValue = createValueLabel();
        peakWpmValue = createValueLabel();
        accuracyValue = createValueLabel();
        averageErrorsValue = createValueLabel();
        totalTimeValue = createValueLabel();
        highScoreValue = createValueLabel();
        highestLevelValue = createValueLabel();
        coinsValue = createValueLabel();

        // Populate grid rows with metric names and value placeholders.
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

        // Wrap stats grid in a scroll pane for smaller window heights.
        JScrollPane statsScrollPane = new JScrollPane(
            statsGrid,
            JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED,
            JScrollPane.HORIZONTAL_SCROLLBAR_NEVER
        );
        statsScrollPane.setBorder(BorderFactory.createEmptyBorder());
        statsScrollPane.setOpaque(true);
        statsScrollPane.setBackground(new Color(217, 217, 217));
        statsScrollPane.getViewport().setOpaque(true);
        statsScrollPane.getViewport().setBackground(new Color(217, 217, 217));
        statsScrollPane.setPreferredSize(new Dimension(700, 360));
        statsScrollPane.getVerticalScrollBar().setUnitIncrement(24);
        statsScrollPane.getVerticalScrollBar().setBlockIncrement(72);

        // Assemble center area.
        grayBox.add(statsScrollPane, BorderLayout.CENTER);

        centerContainer.add(grayBox, BorderLayout.CENTER);
        add(centerContainer, BorderLayout.CENTER);

        // Build bottom bar with back navigation.
        JPanel bottomBar = new JPanel(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 0, 0));
        bottomBar.setOpaque(false);
        JButton backBtn = new JButton();
        ButtonPainter.paintButton(backBtn, ImageID.BACK_BUTTON_3);
        backBtn.addActionListener(e -> frame.showScreen("playerManagement"));

        getInputMap(javax.swing.JComponent.WHEN_IN_FOCUSED_WINDOW).put(javax.swing.KeyStroke.getKeyStroke("ESCAPE"), "goBack");
        getActionMap().put("goBack", new javax.swing.AbstractAction() {
            @Override
            public void actionPerformed(java.awt.event.ActionEvent e) {
                // Match the rest of the admin flow's Escape-to-back shortcut.
                frame.showScreen("playerManagement");
            }
        });
        bottomBar.add(backBtn);
        
        add(bottomBar, BorderLayout.SOUTH);
    }

    /**
     * Creates a styled label for the left column of metric names.
     *
     * @param text metric name to display
     * @return configured metric-name label
     */
    private JLabel createNameLabel(String text) {
        // Build consistent styling for metric-name cells.
        JLabel label = new JLabel(text + ":");
        label.setFont(UIStyle.getHeadingTwo());
        label.setForeground(UIStyle.BLACK_COLOUR);
        return label;
    }

    /**
     * Creates a default value label used in the right column of the stats grid.
     *
     * @return configured metric-value label initialized to a placeholder
     */
    private JLabel createValueLabel() {
        // Build a default placeholder value cell.
        JLabel label = new JLabel("-");
        label.setFont(UIStyle.getBodyText());
        label.setForeground(Color.BLACK);
        return label;
    }

    /**
     * Loads player metrics from account data and updates all displayed values.
     */
    private void refreshStats() {
        // Resolve currently inspected player from admin flow state.
        String username = frame.getInspectedPlayerUsername();
        if (username == null) {
            // Show default title/state when no player is selected.
            title.setText("Typing Statistics");
            setEmptyStats();
            return;
        }

        // Render username in title when a player is selected.
        title.setText("<html><div style='text-align: center;'>Typing Statistics<br>for " + username + "</div></html>");

        // Read selected player's persisted stats.
        Player player = frame.getAccountData().getPlayers().get(username);
        if (player == null) {
            // Guard against stale selection references.
            setEmptyStats();
            return;
        }

        // Push formatted values into the view labels.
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
     * Resets all metric value labels to placeholder dashes.
     */
    private void setEmptyStats() {
        // Reset all displayed values to a neutral placeholder.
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
     * Formats a decimal number to two fractional digits using a stable locale.
     *
     * @param value numeric value to format
     * @return fixed-precision decimal string
     */
    private String formatDouble(double value) {
        // Keep decimal formatting stable across system locales.
        return String.format(Locale.US, "%.2f", value);
    }

    /**
     * Formats an accuracy ratio as a percentage with two decimal places.
     *
     * @param value accuracy ratio in the range [0, 1]
     * @return percent string such as 97.50%
     */
    private String formatPercent(double value) {
        // Convert ratio to human-readable percent text.
        return String.format(Locale.US, "%.2f%%", value * 100.0);
    }

    /**
     * Converts elapsed milliseconds into an hours/minutes/seconds display string.
     *
     * @param millis elapsed time in milliseconds
     * @return formatted duration string
     */
    private String formatDuration(long millis) {
        // Split elapsed milliseconds into hh/mm/ss components.
        long totalSeconds = millis / 1000;
        long hours = totalSeconds / 3600;
        long minutes = (totalSeconds % 3600) / 60;
        long seconds = totalSeconds % 60;
        return String.format(Locale.US, "%02dh %02dm %02ds", hours, minutes, seconds);
    }

    /**
     * Maps the highest unlocked level id to a human-readable difficulty label.
     *
     * @param highestLevelUnlocked highest unlocked level id
     * @return difficulty name for display
     */
    private String levelLabel(int highestLevelUnlocked) {
        // Map internal level progress to display difficulty text.
        if (highestLevelUnlocked <= 1) {
            return "Easy";
        }
        if (highestLevelUnlocked == 2) {
            return "Medium";
        }
        return "Hard";
    }
}
