package com.sushistream.gameplay_gui;

// Import Packages:
import java.awt.*;
import javax.swing.JPanel;
import com.sushistream.logic.*;

public class TopPanel extends JPanel{
    Level level;

    public TopPanel(Dimension dimensions) {
        setMaximumSize(dimensions);
        setMinimumSize(dimensions);
        setPreferredSize(dimensions);
        setAlignmentX(Component.CENTER_ALIGNMENT);
    }
    
    public void startGame(GameSession session, Level level) {
        this.level = level;
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
    }
}