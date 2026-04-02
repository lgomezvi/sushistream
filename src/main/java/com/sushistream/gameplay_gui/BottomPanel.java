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

        setMaximumSize(dimensions);
        setMinimumSize(dimensions);
        setPreferredSize(dimensions);
        setAlignmentX(Component.CENTER_ALIGNMENT);

        // Set Border Layout:
        setLayout(new BorderLayout());

        // Set Opaque:
        setOpaque(true);
        // Set White Background:
        setBackground(UIStyle.WHITE_COLOUR);

        font = new Font(Font.MONOSPACED, Font.BOLD, 50);

        ButtonPainter.paintButton(backButton, ImageID.BACK_BUTTON_3);

        add(backButton, BorderLayout.WEST);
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
        this.state = state;
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        g.setFont(font);

        if (word != null) {
            int textWidth = g.getFontMetrics().stringWidth(word);
            int xPosition = (int) (860/2 - textWidth/2);
            g.drawString(word, xPosition, 75);
        }
    }
}
