package com.sushistream.gameplay_gui;

// Import Packages:
import java.awt.event.*;
import javax.swing.*;
import com.sushistream.*;
import com.sushistream.logic.*;

//might be unnecessary (move to gameplay panel)
public class GameController implements ActionListener{
    private TopPanel topPanel;
    private MiddlePanel middlePanel;
    private BottomPanel bottomPanel;
    private GameSession session;
    private Timer timer;
    private Level level;
    private int test = 3;

    public GameController (TopPanel top, MiddlePanel middle, BottomPanel bottom) {
        topPanel = top;
        middlePanel = middle;
        bottomPanel = bottom;
        timer = new Timer(1000, this);
    }

    public void startGame(Level level) {
        this.level = level;

        session = new GameSession(level, new Object());
        timer.start();

        topPanel.startGame(session, level);
        middlePanel.startGame(session, level);
        bottomPanel.startGame(session, level);

        // Play Level Music:
        AudioBox.insertMusic(level.getMusic());
        AudioBox.playMusic();
    }

    public void actionPerformed(ActionEvent event) {
        middlePanel.nextFrame();
        middlePanel.nextTimerFrame();

        if (test < 26) {
            middlePanel.loadSushi(session.getWord(test));
            test ++;
        }

        middlePanel.repaint();
    }
}
