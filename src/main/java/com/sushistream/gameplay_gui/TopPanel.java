package com.sushistream.gameplay_gui;

// Import Packages:
import java.awt.*;
import javax.swing.JPanel;

import com.sushistream.UIStyle;
import com.sushistream.gameplay_logic.*;

public class TopPanel extends JPanel{

    public TopPanel(Dimension dimensions) {
        setMaximumSize(dimensions);
        setMinimumSize(dimensions);
        setPreferredSize(dimensions);
        setAlignmentX(Component.CENTER_ALIGNMENT);

        // Set Opaque:
        setOpaque(true);
        // Set White Background:
        setBackground(UIStyle.WHITE_COLOUR);
    }
    
    public void startGame() {
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
    }
}