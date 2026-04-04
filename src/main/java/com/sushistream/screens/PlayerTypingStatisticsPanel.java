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

    public PlayerTypingStatisticsPanel(AppFrame frame) {
        this.frame = frame;
        setLayout(new BorderLayout(24, 24));
        setBackground(new Color(245, 245, 245));
        setBorder(BorderFactory.createEmptyBorder(48, 48, 48, 48));

        title = new JLabel("Typing Statistics", SwingConstants.CENTER);
        title.setFont(UIStyle.getTitle());
        title.setForeground(UIStyle.BLACK_COLOUR);
        add(title, BorderLayout.NORTH);

        addComponentListener(new ComponentAdapter() {
            @Override
            public void componentShown(ComponentEvent e) {
                refreshStats();
            }
        });

        // Center Gray Box container
        JPanel centerContainer = new JPanel(new BorderLayout());
        centerContainer.setOpaque(false);
        centerContainer.setBorder(BorderFactory.createEmptyBorder(20, 140, 20, 140));

        JPanel grayBox = new JPanel(new BorderLayout());
        grayBox.setBackground(new Color(217, 217, 217)); // Wireframe Light Gray
        grayBox.setOpaque(true);
        grayBox.setPreferredSize(new Dimension(760, 420));
        grayBox.setBorder(BorderFactory.createEmptyBorder(20, 24, 20, 24));

        JPanel statsGrid = new JPanel(new GridLayout(9, 2, 24, 10));
        statsGrid.setOpaque(false);
        statsGrid.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));

        totalWordsValue = createValueLabel();
        averageWpmValue = createValueLabel();
        peakWpmValue = createValueLabel();
        accuracyValue = createValueLabel();
        averageErrorsValue = createValueLabel();
        totalTimeValue = createValueLabel();
        highScoreValue = createValueLabel();
        highestLevelValue = createValueLabel();
        coinsValue = createValueLabel();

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

        grayBox.add(statsScrollPane, BorderLayout.CENTER);

        centerContainer.add(grayBox, BorderLayout.CENTER);
        add(centerContainer, BorderLayout.CENTER);

        // Bottom Bar
        JPanel bottomBar = new JPanel(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 0, 0));
        bottomBar.setOpaque(false);
        JButton backBtn = new JButton();
        ButtonPainter.paintButton(backBtn, ImageID.BACK_BUTTON_3);
        backBtn.addActionListener(e -> frame.showScreen("playerManagement"));

        getInputMap(javax.swing.JComponent.WHEN_IN_FOCUSED_WINDOW).put(javax.swing.KeyStroke.getKeyStroke("ESCAPE"), "goBack");
        getActionMap().put("goBack", new javax.swing.AbstractAction() {
            @Override
            public void actionPerformed(java.awt.event.ActionEvent e) {
                frame.showScreen("playerManagement");
            }
        });
        bottomBar.add(backBtn);
        
        add(bottomBar, BorderLayout.SOUTH);
    }

    private JLabel createNameLabel(String text) {
        JLabel label = new JLabel(text + ":");
        label.setFont(UIStyle.getHeadingTwo());
        label.setForeground(UIStyle.BLACK_COLOUR);
        return label;
    }

    private JLabel createValueLabel() {
        JLabel label = new JLabel("-");
        label.setFont(UIStyle.getBodyText());
        label.setForeground(Color.BLACK);
        return label;
    }

    private void refreshStats() {
        String username = frame.getInspectedPlayerUsername();
        if (username == null) {
            title.setText("Typing Statistics");
            setEmptyStats();
            return;
        }

        title.setText("<html><div style='text-align: center;'>Typing Statistics<br>for " + username + "</div></html>");

        Player player = frame.getAccountData().getPlayers().get(username);
        if (player == null) {
            setEmptyStats();
            return;
        }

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

    private String levelLabel(int highestLevelUnlocked) {
        if (highestLevelUnlocked <= 1) {
            return "Easy";
        }
        if (highestLevelUnlocked == 2) {
            return "Medium";
        }
        return "Hard";
    }
}
