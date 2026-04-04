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

    public ViewHighScoresPanel(AppFrame frame) {
        this.frame = frame;
        setLayout(new BorderLayout(16, 16));
        setBackground(UIStyle.WHITE_COLOUR);
        setBorder(BorderFactory.createEmptyBorder(40, 48, 40, 48));

        // Title
        JLabel title = new JLabel("High Scores!", SwingConstants.CENTER);
        title.setFont(UIStyle.getTitle()); // matches MainMenuPanel's title for consistent sizing
        title.setForeground(UIStyle.BLACK_COLOUR);
        add(title, BorderLayout.NORTH);

        // Center scroll area containing the dummy scores
        listPanel = new JPanel();
        listPanel.setLayout(new BoxLayout(listPanel, BoxLayout.Y_AXIS));
        listPanel.setOpaque(false);

        JScrollPane scrollPane = new JScrollPane(listPanel);
        scrollPane.setOpaque(false);
        scrollPane.getViewport().setOpaque(false);
        scrollPane.setBorder(BorderFactory.createEmptyBorder()); // remove default border
        
        // Add scrollPane to center
        add(scrollPane, BorderLayout.CENTER);

        // Bottom - Back button
        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        bottomPanel.setOpaque(false);

        JButton backBtn = new JButton();
        ButtonPainter.paintButton(backBtn, ImageID.BACK_BUTTON_3);
        backBtn.addActionListener(e -> frame.showScreen("mainMenu"));

        getInputMap(javax.swing.JComponent.WHEN_IN_FOCUSED_WINDOW).put(javax.swing.KeyStroke.getKeyStroke("ESCAPE"), "goBack");
        getActionMap().put("goBack", new javax.swing.AbstractAction() {
            @Override
            public void actionPerformed(java.awt.event.ActionEvent e) {
                frame.showScreen("mainMenu");
            }
        });

        bottomPanel.add(backBtn);
        add(bottomPanel, BorderLayout.SOUTH);

        addComponentListener(new ComponentAdapter() {
            @Override
            public void componentShown(ComponentEvent e) {
                refreshLeaderboard();
            }
        });

        refreshLeaderboard();
    }

    private void refreshLeaderboard() {
        listPanel.removeAll();

        List<GlobalHighScoreEntry> scores = frame.getAccountData().getGlobalHighScores();
        if (scores.isEmpty()) {
            JLabel emptyLabel = new JLabel("No high scores yet. Play a game to set one!");
            emptyLabel.setFont(UIStyle.getBodyText());
            emptyLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
            emptyLabel.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));
            listPanel.add(emptyLabel);
        } else {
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

        listPanel.revalidate();
        listPanel.repaint();
    }
}
