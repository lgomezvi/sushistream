package com.sushistream.gameplay_gui;

import java.awt.*;
import javax.swing.JPanel;

public class AnimationPanel extends JPanel{
    private AnimationManager manager;

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        manager.draw(g, this);
    }

    public void setAnimationManager(AnimationManager manager) {
        this.manager = manager;
    }
}
