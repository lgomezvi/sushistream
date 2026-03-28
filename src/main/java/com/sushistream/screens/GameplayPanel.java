package com.sushistream.screens;

import com.sushistream.*;
import com.sushistream.gameplay_gui.*;

import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import javax.swing.*;

public class GameplayPanel extends JPanel {
    private JPanel top = new JPanel();
    private AnimationPanel middle = new AnimationPanel();
    private JPanel bottom = new JPanel();
    private GameController controller;
    
    public GameplayPanel(AppFrame frame){
        // Add GameplayController:
        controller = new GameController(top, middle, bottom);

        // Set Box Layout:
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));

        // Configure Top Panel:
        top.setMaximumSize(new Dimension(1060, 175));
        top.setMinimumSize(new Dimension(1060, 175));
        top.setPreferredSize(new Dimension(1060, 175));
        top.setAlignmentX(Component.CENTER_ALIGNMENT);
        top.setBackground(Color.PINK);

        // Configure Middle Panel:
        middle.setMaximumSize(new Dimension(860, 320));
        middle.setMinimumSize(new Dimension(860, 320));
        middle.setPreferredSize(new Dimension(860, 320));
        middle.setAlignmentX(Component.CENTER_ALIGNMENT);
        middle.setBackground(Color.GREEN);
        middle.setAnimationManager(controller.getAnimationManager());

        // Configure Bottom Panel:
        bottom.setMaximumSize(new Dimension(1060, 175));
        bottom.setMinimumSize(new Dimension (1060, 175));
        bottom.setPreferredSize(new Dimension(1060, 175));
        bottom.setAlignmentX(Component.CENTER_ALIGNMENT);
        bottom.setBackground(Color.blue);

        // Add All Panels:
        add(top);
        add(middle);
        add(bottom);
    }
}
