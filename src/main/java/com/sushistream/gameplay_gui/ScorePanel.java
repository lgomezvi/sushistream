package com.sushistream.gameplay_gui;

// Import Packages:
import java.awt.*;
import javax.swing.*;
import com.sushistream.UIStyle;

/**
 * The Score Panel is the panel of the Gameplay Panel that displays the high score, current score 
 * and current WPM.
 * @author Anqi Wu
 */
public class ScorePanel extends JPanel{
    // Current High Score:
    private long highScore = 0;
    // Current Score:
    private long currentScore;
    // Current WPM:
    private int currentWPM;

    // Font:
    private Font font;
    // High Score Label:
    private JLabel highScoreLabel;
    // Score Label:
    private JLabel scoreLabel;
    // WPM Label:
    private JLabel wpmLabel;

    public ScorePanel(Dimension dimensions) {
        // Configure Dimensions:
        setMaximumSize(dimensions);
        setMinimumSize(dimensions);
        setPreferredSize(dimensions);

        // Configure Alignment:
        setAlignmentX(Component.CENTER_ALIGNMENT);

        // Set Opaque:
        setOpaque(true);
        // Set White Background:
        setBackground(UIStyle.WHITE_COLOUR);

        // Set Grid Layout With 1 Row and 3 Columns:
        setLayout(new GridLayout(1, 3));

        // Set Font:
        font = UIStyle.getHeadingTwo().deriveFont(Font.BOLD);

        // Create Labels:
        highScoreLabel = new JLabel("", SwingConstants.CENTER);
        scoreLabel = new JLabel("", SwingConstants.CENTER);
        wpmLabel = new JLabel("", SwingConstants.CENTER);

        // Set Font of Labels:
        highScoreLabel.setFont(font);
        scoreLabel.setFont(font);
        wpmLabel.setFont(font);

        // Add Labels:
        add(highScoreLabel);
        add(scoreLabel);
        add(wpmLabel);
    }
    
    public void startGame(long lastHighScore) {
        // Set Current Score:
        currentScore = 0;
        // Set Current WPM:
        currentWPM = 0;
        // Set Last High Score:
        highScore = lastHighScore;
        // Update View:
        update();
    }

    public void setHighScore(long highScore) {
        this.highScore = highScore;
    }

    public void setCurrentScore(long currentScore) {
        this.currentScore = currentScore;
    }

    public void setCurrentWPM(int currentWPM) {
        this.currentWPM = currentWPM;
    }

    public void update() {
        // Set High Score Text:
        highScoreLabel.setText("High Score: " + highScore);
        // Set Score Text:
        scoreLabel.setText("Score: " + currentScore);
        // Set WPM Text:
        wpmLabel.setText("Words Per Minute: " + currentWPM);
    }
}