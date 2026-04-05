package com.sushistream.screens;

import com.sushistream.AppFrame;
import com.sushistream.ButtonPainter;
import com.sushistream.ImageID;
import com.sushistream.UIStyle;
import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.FlowLayout;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import java.util.List;
import com.sushistream.persistence.GlobalHighScoreEntry;
import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.SwingConstants;

/**
 * Leaderboard screen that displays the top 25 global high scores.
 * 
 * @author Sarina Cheng
 */
public class ViewHighScoresPanel extends JPanel {

    private final AppFrame frame;
    private final JPanel listPanel;

    /**
     * Creates the leaderboard screen and refreshes entries whenever the panel is shown.
     *
     * @param frame root application frame used for navigation and data lookup
     */
    public ViewHighScoresPanel(AppFrame frame) {
        // Store frame reference for navigation and leaderboard data access.
        this.frame = frame;

        // Configure panel shell styling.
        setLayout(new BorderLayout(16, 16));
        setBackground(UIStyle.WHITE_COLOUR);
        setBorder(BorderFactory.createEmptyBorder(40, 48, 40, 48));

        // Title
        JLabel title = new JLabel("High Scores!", SwingConstants.CENTER);
        title.setFont(UIStyle.getTitle()); // matches MainMenuPanel's title for consistent sizing
        title.setForeground(UIStyle.BLACK_COLOUR);
        add(title, BorderLayout.NORTH);

        // Build scrollable list container for leaderboard entries.
        listPanel = new JPanel();
        listPanel.setLayout(new BoxLayout(listPanel, BoxLayout.Y_AXIS));
        listPanel.setOpaque(false);

        // Create scroll wrapper and style it to blend with panel background.
        JScrollPane scrollPane = new JScrollPane(listPanel);
        scrollPane.setOpaque(false);
        scrollPane.getViewport().setOpaque(false);
        scrollPane.setBorder(BorderFactory.createEmptyBorder()); // remove default border
        
        // Add scrollPane to center
        add(scrollPane, BorderLayout.CENTER);

        // Build bottom area with back navigation button.
        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        bottomPanel.setOpaque(false);

        JButton backBtn = new JButton();
        ButtonPainter.paintButton(backBtn, ImageID.BACK_BUTTON_3);
        backBtn.addActionListener(e -> frame.showScreen("mainMenu"));

        // Register Escape shortcut for quick return to main menu.
        getInputMap(javax.swing.JComponent.WHEN_IN_FOCUSED_WINDOW).put(javax.swing.KeyStroke.getKeyStroke("ESCAPE"), "goBack");
        getActionMap().put("goBack", new javax.swing.AbstractAction() {
            @Override
            public void actionPerformed(java.awt.event.ActionEvent e) {
                frame.showScreen("mainMenu");
            }
        });

        bottomPanel.add(backBtn);
        add(bottomPanel, BorderLayout.SOUTH);

        // Refresh list whenever the panel becomes visible.
        addComponentListener(new ComponentAdapter() {
            @Override
            public void componentShown(ComponentEvent e) {
                // Refresh from persisted data so newly earned scores appear immediately.
                refreshLeaderboard();
            }
        });

        // Populate list on initial construction.
        refreshLeaderboard();
    }

    /**
     * Rebuilds the leaderboard list using current global high-score entries.
     */
    private void refreshLeaderboard() {
        // Clear existing row components before rebuilding the list.
        listPanel.removeAll();

        // Pull latest global leaderboard entries from account data.
        List<GlobalHighScoreEntry> scores = frame.getAccountData().getGlobalHighScores();
        if (scores.isEmpty()) {
            // Show empty-state message when no scores are available.
            JLabel emptyLabel = new JLabel("No high scores yet. Play a game to set one!");
            emptyLabel.setFont(UIStyle.getBodyText());
            emptyLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
            emptyLabel.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));
            listPanel.add(emptyLabel);
        } else {
            // Render one row per score with incremental rank labels.
            int rank = 1;
            for (GlobalHighScoreEntry entry : scores) {
                JLabel scoreLabel = new JLabel(rank + ". " + entry.getUsername() + " - " + entry.getScore());
                scoreLabel.setFont(UIStyle.getBodyText());
                scoreLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
                scoreLabel.setBorder(BorderFactory.createEmptyBorder(5, 0, 5, 0));
                listPanel.add(scoreLabel);
                rank++;
            }
        }

        // Request layout and repaint after replacing list contents.
        listPanel.revalidate();
        listPanel.repaint();
    }
}
