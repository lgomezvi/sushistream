package com.sushistream.gameplay_gui;

// Import Packages:
import java.awt.*;
import javax.swing.*;
import com.sushistream.UIStyle;

/**
 * The Score Panel is a panel of the gameplay panel that displays the high score on the left, 
 * current score in the middle and words per minute on the right. Contains a constructor to
 * create a new score panel with the given dimensions and methods to start a new game with
 * the given high score, set the high score, set the current score, set the current WPM and
 * update the panel with the new information.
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

    /**
     * Constructs a score panel with the given dimensions.
     * @param dimensions The given dimensions.
     */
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
    
    /**
     * Starts a new game with the given high score for the player
     * @param lastHighScore The given high score
     */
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

    /**
     * Sets the high score for this score panel
     * @param highScore The new high score
     */
    public void setHighScore(long highScore) {
        // Set High Score:
        this.highScore = highScore;
    }

    /**
     * Sets the current score for this score panel
     * @param setCurrentScore The new score
     */
    public void setCurrentScore(long currentScore) {
        // Set Current Score:
        this.currentScore = currentScore;
    }

    /**
     * Sets the current words per minute for this score panel
     * @param currentWPM The new WPM
     */
    public void setCurrentWPM(int currentWPM) {
        // Set Current WPM:
        this.currentWPM = currentWPM;
    }

    /**
     * Updates the labels of the panel with the currently set information.
     */
    public void update() {
        // Set High Score Text:
        highScoreLabel.setText("High Score: " + highScore);
        // Set Score Text:
        scoreLabel.setText("Score: " + currentScore);
        // Set WPM Text:
        wpmLabel.setText("Words Per Minute: " + currentWPM);
    }
}