package com.sushistream.gameplay_gui;

import javax.swing.JPanel;

import com.sushistream.logic.GameSession;
import com.sushistream.logic.Level;

public class GameController {
    private JPanel topPanel;
    private AnimationPanel middlePanel;
    private JPanel bottomPanel;
    private AnimationManager animationManager;
    private GameSession session;

    public GameController(JPanel top, AnimationPanel middle, JPanel bottom) {
        topPanel = top;
        middlePanel = middle;
        bottomPanel = bottom;
    }

    public void startLevel(Level level) {
        session = new GameSession(level, new Object());
        animationManager = new AnimationManager(level);
    }
    
    public AnimationManager getAnimationManager() {
        return animationManager;
    }
}
