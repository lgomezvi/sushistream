package com.sushistream.gameplay_gui;

// Import Packages:
import java.awt.event.*;
import javax.swing.*;
import com.sushistream.*;
import com.sushistream.gameplay_logic.*;
import com.sushistream.screens.GameplayPanel;
import java.lang.Character;

/** 
 * Game Controller connects the business logic of the game (GameSession) with keyboard input,
 * and the view (panels). The constructor takes in an AppFrame, TopPanel, MiddlePanel and
 * BottomPanel. Game controller contains a method to start the game from a given level, a
 * method to update the screen, and a method to get keyboard input.
 * @see GameSession
 * @see GameplayPanel
 * @see TopPanel
 * @see MiddlePanel
 * @see BottomPanel
 * @author Anqi Wu
 */
public class GameController implements ActionListener{
    // App Frame:
    private AppFrame frame;

    // Gameplay Panel:
    private GameplayPanel gameplayPanel;
    // Top Panel:
    private TopPanel topPanel;
    // Middle Panel:
    private MiddlePanel middlePanel;
    // Bottom Panel:
    private BottomPanel bottomPanel;

    // Game Session:
    private GameSession session;
    // Swing Timer:
    private Timer timer;
    // Level:
    private Level level;
    private int test = 3;

    /**
     * Constructs a Game Controller with a given frame and gameplay panel
     * @param frame Frame for the window
     * @param gameplayPanel The gameplay panel
     */
    public GameController (AppFrame frame, GameplayPanel gameplayPanel) {
        // Set App Frame:
        this.frame = frame;

        // Set Gameplay Panel:
        this.gameplayPanel = gameplayPanel;

        // Set Top Panel:
        topPanel = gameplayPanel.getTopPanel();
        // Set Middle Panel:
        middlePanel = gameplayPanel.getMiddlePanel();
        // Set Bottom Panel:
        bottomPanel = gameplayPanel.getBottomPanel();
        
        // Set Swing Timer:
        timer = new Timer(1000, this);
    }

    /**
     * Starts a new game and sets up a new game session with the given level as well as the
     * panels for the level.
     * @param level The given level
     */
    public void startGame(Level level) {
        // Play Level Music:
        AudioBox.setMusic(level.getMusic());
        AudioBox.playMusic();

        // Level of Game Session:
        this.level = level;

        // Creates a new Game Session with Level:
        session = new GameSession(level);
        // Starts the Timer:
        timer.start();

        // Start Game for Top Panel:
        topPanel.startGame();
        // Start Game for Middle Panel:
        middlePanel.startGame(level);
        // Start Game for Bottom Panel:
        bottomPanel.startGame();

        String word;
        for (int i = 0; i < 3; i++) {
            word = session.getWord(i);
            middlePanel.loadSushi(word);
        }

        bottomPanel.updateWord(session.getCurrentWord(), session.getWordState());
    }

    /**
     * Controls what happens when the swing timer updates (controls character animation).
     * 
     */
    public void actionPerformed(ActionEvent event) {
        if (session.isGameOver()) {
            timer.stop();
            endGame("results");
            return;
        }

        middlePanel.nextFrame();
       //middlePanel.nextTimerFrame();

        //if (test < 26) {
        //    middlePanel.loadSushi(session.getWord(test));
        //    test ++;
        //}

        middlePanel.repaint();
    }

    
    public void handleTyping(char character) {
        // Update Game Session:
        if (character == '\n' || character == '\r') {
            boolean isCorrect = session.validateWord();
            if (isCorrect) middlePanel.setIsEating(isCorrect);
            middlePanel.resetCharacterAnimation();
            middlePanel.repaint();
        } else if (character == '\b') {
            session.deleteLetter();
        } else if (Character.isLetter(character)) { 
            session.validateLetter(character);
        }
    }

    public void endGame(String screen) {
        
        session.validateWord();
        session.endSession();
        // WORK ON THIS
        session.getSessionStats();

        // Play Background Music:
        AudioBox.stopMusic();
        AudioBox.resetMusic();
        AudioBox.setMusic(SoundID.BACKGROUND);
        AudioBox.playMusic();
        
        frame.showScreen(screen);
    }
}
