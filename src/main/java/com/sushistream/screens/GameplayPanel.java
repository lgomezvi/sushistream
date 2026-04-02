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
 * and the panels ({@link TopPanel}, {@link MiddlePanel}, {@link BottomPanel}), listens
 * for when the panel is being viewed, initiating the start of a new game and also listens
 * for keyboard input from the player.
 * @author Anqi Wu
 */
public class GameplayPanel extends JPanel {
    // App Frame:
    private AppFrame frame;
    // Top Panel:
    private TopPanel top;
    // Middle Panel:
    private MiddlePanel middle;
    // Bottom Panel:
    private BottomPanel bottom;
    // Game Controller:
    private GameController controller;
    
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

        // Dimension for Top and Bottom Panels:
        Dimension dimensions = new Dimension(860, 125);

        // Initialize Panels:
        top = new TopPanel(dimensions);
        //top.setBackground(Color.PINK);
        middle = new MiddlePanel(new Dimension(860, 320));
        //middle.setBackground(Color.GREEN);
        bottom = new BottomPanel(dimensions, frame);
        //bottom.setBackground(Color.blue);

        // Add All Panels:
        add(top);
        add(middle);
        add(bottom);

        // Set Focusable to be True:
        setFocusable(true);
        // Set Opaque:
        setOpaque(true);
        // Set White Background:
        setBackground(UIStyle.WHITE_COLOUR);

        // Add Gameplay Controller:
        controller = new GameController(frame, this);

        // Set Bottom Panel Controller:
        bottom.setController(controller);

        // Key Listener for Typing:
        // @author Clara
        addKeyListener(new KeyAdapter() {
            // Handle Key:
            @Override
            public void keyTyped(KeyEvent e) {
                controller.handleTyping(e.getKeyChar());
            }
        });

        // Add Component Listener For When to Start Game:
        // @author Clara
        addComponentListener(new ComponentAdapter() {
            // Show Screen:
            @Override
            public void componentShown(ComponentEvent e) {
                // Get Current Level:
                int level = frame.getCurrentLevel();
                
                // Start Game at Current Level:
                if (level == 1) startGame(LevelLibrary.getLevel(LevelID.EASY));
                else if (level == 2) startGame(LevelLibrary.getLevel(LevelID.MEDIUM));
                else if (level == 3) startGame(LevelLibrary.getLevel(LevelID.HARD));
            }
        });
    }

    /**
     * Starts the game from the given level.
     * @param level
     */
    public void startGame(Level level) {
        // Starts Game from Controller:
        controller.startGame(level);

        // Repaint:
        repaint();
    }

    public TopPanel getTopPanel() {
        return top;
    }

    public MiddlePanel getMiddlePanel() {
        return middle;
    }

    public BottomPanel getBottomPanel() {
        return bottom;
    }
}
