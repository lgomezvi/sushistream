package com.sushistream.gameplay_gui;

// Import Packages:
import java.awt.*;
import javax.swing.*;
import com.sushistream.*;
import com.sushistream.gameplay_logic.*;

public class BottomPanel extends JPanel{
    private AppFrame frame;
    private GameController controller;

    private Font font;
    private JButton backButton = new JButton();

    private String word;
    private WordState state;
    
    public BottomPanel(Dimension dimensions, AppFrame frame) {
        this.frame = frame;

        // Set Dimensions:
        setMaximumSize(dimensions);
        setMinimumSize(dimensions);
        setPreferredSize(dimensions);
        setAlignmentX(Component.CENTER_ALIGNMENT);

        // Set Opaque:
        setOpaque(true);
        // Set White Background:
        setBackground(UIStyle.WHITE_COLOUR);

        // Set Border Layout:
        setLayout(new BorderLayout());

        // Set Font:
        font = new Font(Font.MONOSPACED, Font.BOLD, 50);

        // Paint Back Button:
        ButtonPainter.paintButton(backButton, ImageID.BACK_BUTTON_3);

        // Add Back Button:
        add(backButton, BorderLayout.WEST);

        // Make Button Not Focusable by Keyboard:
        backButton.setFocusable(false);
    }

    public void setController(GameController controller) {
        this.controller = controller;
    }

    public void startGame() {
        backButton.addActionListener(e -> {
            controller.endGame("playerScreen");
        });
    }

    public void updateWord(String word, WordState wordState) {
        this.word = word;
        this.state = wordState;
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
