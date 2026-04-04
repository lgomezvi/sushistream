package com.sushistream.gameplay_gui;

// Import Packages:
import java.awt.*;
import javax.swing.*;
import com.sushistream.*;
import com.sushistream.gameplay_logic.*;

/**
 * Bottom Panel is a JPanel which creates the back button and the word to type with the
 * associated visual feedback (correct letter = green, incorrect letter = red and unattempted
 * = black) at the bottom of the gameplay panel. Contains a constructor and methods to set
 * the controller, start a new game, update the word and word state, and paint the panel.
 * @see GameController
 * @see WordState
 * @author Anqi Wu
 */
public class BottomPanel extends JPanel{
    // Game Controller Reference:
    private GameController controller;

    // Font of Word:
    private Font font;
    // Back Button:
    private JButton backButton = new JButton();

    // Word:
    private String word;
    // Word State:
    private WordState state;
    
    /**
     * Constructs a bottom panel with the given dimensions. Aligns the panel to be in
     * the center of the parent component, configures the necessary style and adds a back 
     * button.
     * @param dimensions The given dimensions
     */
    public BottomPanel(Dimension dimensions) {
        // Set Dimensions:
        setMaximumSize(dimensions);
        setMinimumSize(dimensions);
        setPreferredSize(dimensions);

        // Set Alignment:
        setAlignmentX(Component.CENTER_ALIGNMENT);

        // Set Opaque:
        setOpaque(true);
        // Set White Background:
        setBackground(UIStyle.WHITE_COLOUR);

        // Set Border Layout:
        setLayout(new BorderLayout());

        // Set Font using current accessibility scale (base size 50)
        int scaledSize = Math.round(50 * UIStyle.getScale().getMultiplier());
        font = new Font(Font.MONOSPACED, Font.BOLD, scaledSize);

        // Paint Back Button:
        ButtonPainter.paintButton(backButton, ImageID.BACK_BUTTON_3);

        // Add Back Button:
        add(backButton, BorderLayout.WEST);

        // Make Button Not Focusable by Keyboard:
        backButton.setFocusable(false);
    }

    /**
     * Sets the controller to the given game controller
     * @param controller The given game controller
     */
    public void setController(GameController controller) {
        // Set Game Controller:
        this.controller = controller;
    }

    /** 
     * Adds an action listener to the back button to end game to player screen when pressed
     */
    public void addActionListener() {
        // Add Action Listener:
        backButton.addActionListener(e -> {
            // End Game to Player Screen:
            controller.endGame("playerScreen");
        });
    }

    /**
     * Starts a new game with the give word state.
     * @param wordState The given word state
     * @see WordState
     */
    public void startGame(WordState wordState) {
        // Update Word State:
        updateWord(wordState);
    }

    /**
     * Updates the word state
     * @param wordState The new word state
     */
    public void updateWord(WordState wordState) {
        // Set Word State:
        this.state = wordState;
        // Set Word:
        this.word = wordState.getWord();
    }

    /**
     * Paints the bottom panel (word and button panel) with the given graphics. Will draw
     * the word in the middle top portion of the panel and the back button at the left of the
     * panel.
     * @param The given graphics
     */
    @Override
    protected void paintComponent(Graphics graphics) {
        // Call Super:
        super.paintComponent(graphics);

        // Set Fond:
        graphics.setFont(font);

        // If Word Exists:
        if (word != null) {
            // Get Text Width:
            int textWidth = graphics.getFontMetrics().stringWidth(word);
            // Get Starting Position:
            int xPosition = (int) (860/2 - textWidth/2);
            // Get Letter Width:
            int letterWidth = textWidth/word.length();

            // For Each Letter:
            for (int i = 0; i < word.length(); i++) {
                // Get Letter:
                char character = word.charAt(i);
                // If Correct: Set Green Letter
                if (state.getLetterState(i) == LetterState.CORRECT) graphics.setColor(Color.GREEN);
                // If Incorrect: Set Red Letter
                else if (state.getLetterState(i) == LetterState.INCORRECT) graphics.setColor(Color.RED);
                // If Unattempted: Set Black Letter
                else graphics.setColor(Color.BLACK);

                // Get Letter as String:
                String letter = String.valueOf(character);
                // Draw Letter:
                graphics.drawString(letter, xPosition, 75);
                // Increment X Position:
                xPosition += letterWidth;
            }
        }
    }
}
