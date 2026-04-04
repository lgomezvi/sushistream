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

    public void startGame(WordState wordState) {
        updateWord(wordState);
    }

    public void updateWord(WordState wordState) {
        this.state = wordState;
        this.word = wordState.getWord();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        g.setFont(font);

        if (word != null) {
            int textWidth = g.getFontMetrics().stringWidth(word);
            int xPosition = (int) (860/2 - textWidth/2);
            int letterWidth = textWidth/word.length();

            for (int i = 0; i < word.length(); i++) {
                char character = word.charAt(i);
                if (state.getLetterState(i) == LetterState.CORRECT) g.setColor(Color.GREEN);
                else if (state.getLetterState(i) == LetterState.INCORRECT) g.setColor(Color.RED);
                else g.setColor(Color.BLACK);

                String letter = String.valueOf(character);
                g.drawString(letter, xPosition, 75);
                xPosition += letterWidth;
            }
        }
    }
}
