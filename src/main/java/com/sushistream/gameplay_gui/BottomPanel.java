package com.sushistream.gameplay_gui;

// Import Packages:
import java.awt.*;
import javax.swing.*;
import com.sushistream.*;
import com.sushistream.logic.*;

public class BottomPanel extends JPanel{
    private Level level;
    private String word;
    private WordState state;
    private Font font;
    private JButton backButton = new JButton();
    
    public BottomPanel(Dimension dimensions) {
        setMaximumSize(dimensions);
        setMinimumSize(dimensions);
        setPreferredSize(dimensions);
        setAlignmentX(Component.CENTER_ALIGNMENT);
        // Set Border Layout:
        setLayout(new BorderLayout());

        font = new Font(Font.MONOSPACED, Font.BOLD, 50);

        ButtonPainter.paintButton(backButton, AssetLibrary.ImageID.BACK_BUTTON_3);
        add(backButton, BorderLayout.WEST);
    }

    public void startGame(GameSession session, Level level) {
        this.level = level;

        word = session.getWord(session.getCurrentWordIndex());
        state = session.getWordState();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.setFont(font);
        g.drawString("beautiful", 300, 75);
    }
}
