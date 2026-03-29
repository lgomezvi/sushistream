package com.sushistream.screens;

// Import Packages:
import com.sushistream.*;
import com.sushistream.gameplay_gui.*;
import com.sushistream.logic.*;
import java.awt.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

public class GameplayPanel extends JPanel {
    private TopPanel top;
    private MiddlePanel middle;
    private BottomPanel bottom;
    private GameController controller;
    
    public GameplayPanel(AppFrame frame){
        // Set Box Layout:
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        setBorder(new EmptyBorder(50, 50, 50, 50));

        Dimension dimensions = new Dimension(860, 125);

        // Initialize Panels:
        top = new TopPanel(dimensions);
        //top.setBackground(Color.PINK);
        middle = new MiddlePanel(dimensions);
        //middle.setBackground(Color.GREEN);
        bottom = new BottomPanel(dimensions);
        //bottom.setBackground(Color.blue);

        // Add All Panels:
        add(top);
        add(middle);
        add(bottom);

        // Add Gameplay Controller:
        controller = new GameController(top, middle, bottom);
        startGame(LevelLibrary.getLevel(LevelID.HARD));
    }

    public void startGame(Level level) {
        controller.startGame(level);
    }
}
