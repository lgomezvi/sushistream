package com.sushistream.screens;

// Import Packages:
import com.sushistream.*;
import com.sushistream.gameplay_gui.*;
import com.sushistream.gameplay_logic.*;
import java.awt.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.event.*;

/**
 * GameplayPanel controls the gameplay by setting up the controller {@link GameController}
 * and the panels ({@link TopPanel}, {@link AnimationPanel}, {@link BottomPanel}), listens
 * for when the panel is being viewed, initiating the start of a new game and also listens
 * for keyboard input from the player.
 * @author Anqi Wu
 */
public class GameplayPanel extends JPanel {
    // App Frame:
    private AppFrame frame;
    // Waste and Power Up Panel:
    private WastePowerUpPanel wastePowerUpPanel;
    // Score Panel:
    private ScorePanel scorePanel;
    // Middle Panel:
    private AnimationPanel middlePanel;
    // Bottom Panel:
    private BottomPanel bottomPanel;
    // Game Controller:
    private GameController controller;

    // Whether Game in Progress:
    private boolean gameInProgress = false;
    
    /**
     * Constructs a new Gameplay Panel with the given frame. Sets up the layout, adds a 
     * game controller, sets up the component listener and sets up the key listener.
     * @param frame The frame
     */
    public GameplayPanel(AppFrame frame){
        // Set App Frame:
        this.frame = frame;

        // Set Box Layout:
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        setBorder(new EmptyBorder(50, 50, 50, 50));

        // Initialize Panels:
        wastePowerUpPanel = new WastePowerUpPanel(new Dimension(860, 70));
        scorePanel = new ScorePanel(new Dimension(860, 55));
        middlePanel = new AnimationPanel(new Dimension(860, 320));
        bottomPanel = new BottomPanel(new Dimension(860, 125));

        // Add All Panels:
        add(wastePowerUpPanel);
        add(scorePanel);
        add(middlePanel);
        add(bottomPanel);

        // Set Focusable to be True:
        setFocusable(true);
        // Set Opaque:
        setOpaque(true);
        // Set White Background:
        setBackground(UIStyle.WHITE_COLOUR);

        // Add Gameplay Controller:
        controller = new GameController(frame, this);

        // Set Bottom Panel Controller:
        bottomPanel.setController(controller);

        // Key Listener for Typing:
        // @author Clara
        addKeyListener(new KeyAdapter() {
            // Handle Key:
            @Override
            public void keyTyped(KeyEvent e) {
                controller.handleTyping(e.getKeyChar());
            }
            
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ESCAPE) {
                    controller.endGame("playerScreen");
                }
            }
        });

        // Add Component Listener For When to Start Game:
        // @author Clara
        addComponentListener(new ComponentAdapter() {
            // Show Screen:
            @Override
            public void componentShown(ComponentEvent e) {
                // Request Focus:
                requestFocusInWindow();

                // Get Current Level:
                int level = frame.getCurrentLevel();
                
                // Start Game at Current Level:
                if (level == 1) startGame(LevelLibrary.getLevel(LevelID.EASY));
                else if (level == 2) startGame(LevelLibrary.getLevel(LevelID.MEDIUM));
                else if (level == 3) startGame(LevelLibrary.getLevel(LevelID.HARD));
            }
        });

        // when hidden, should end the game!!
    }

    /**
     * Starts the game from the given level.
     * @param level
     */
    public void startGame(Level level) {
        // Set Game to Be in Progress:
        gameInProgress = true;

        // Starts Game from Controller:
        controller.startGame(level);

        // Repaint:
        repaint();
    }

    public void endGame() {
        // Set Game to Be Not in Progress:
        gameInProgress = false;
    }

    public WastePowerUpPanel getWastePowerUpPanel() {
        return wastePowerUpPanel;
    }

    public ScorePanel getScorePanel() {
        return scorePanel;
    }

    public AnimationPanel getMiddlePanel() {
        return middlePanel;
    }

    public BottomPanel getBottomPanel() {
        return bottomPanel;
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        // Do Not Draw Until Game Started:
        if (!gameInProgress) return;
    }
}
