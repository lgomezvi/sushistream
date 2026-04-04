package com.sushistream.gameplay_gui;

// Import Packages:
import java.awt.event.*;
import javax.sound.sampled.Clip;
import javax.swing.*;
import com.sushistream.*;
import com.sushistream.accounts.Player;
import com.sushistream.gameplay_logic.*;
import com.sushistream.screens.GameplayPanel;
import java.io.IOException;
import java.lang.Character;

/** 
 * Game Controller connects the business logic of the game (GameSession) with keyboard input,
 * and the view (panels). The constructor takes in an AppFrame, TopPanel, MiddlePanel and
 * BottomPanel. Game controller contains a method to start the game from a given level, a
 * method to update the screen, and a method to get keyboard input.
 * @see GameSession
 * @see GameplayPanel
 * @see TopPanel
 * @see AnimationPanel
 * @see BottomPanel
 * @author Anqi Wu
 */
public class GameController implements ActionListener{
    // App Frame:
    private AppFrame frame;

    // Gameplay Panel:
    private GameplayPanel gameplayPanel;
    // Waste and Power Up Panel:
    private WastePowerUpPanel wastePowerUpPanel;
    // Score Panel:
    private ScorePanel scorePanel;
    // Middle Panel:
    private AnimationPanel animationPanel;
    // Bottom Panel:
    private BottomPanel bottomPanel;

    // Game Session:
    private GameSession session;
    // Current Player:
    private Player player;
    // Swing Timer:
    private Timer timer;
    // Level:
    private Level level;
    private int test = 3;
    private long startingHighScore = 0;
    private long highScore = 0;
    private int characterCounter = 0;

    // Sound Effects:
    private Clip eatingSound;
    private Clip timerSound;
    private Clip powerUpSound;
    private Clip powerUpUseSound;

    private boolean isFrenzyCurrentlyActive = false;
    private boolean gameInProgress = false;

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

        // Set Food Waste and Power Up Panel:
        wastePowerUpPanel = gameplayPanel.getWastePowerUpPanel();
        // Set Score Panel:
        scorePanel = gameplayPanel.getScorePanel();
        // Set Animation Panel:
        animationPanel = gameplayPanel.getMiddlePanel();
        // Set Bottom Panel:
        bottomPanel = gameplayPanel.getBottomPanel();
        
        // Set Swing Timer:
        timer = new Timer(100, this);

        // Set Sound Effects:
        eatingSound = AssetLibrary.getSound(SoundID.BITE);
        timerSound = AssetLibrary.getSound(SoundID.BUTTON);
        powerUpSound = AssetLibrary.getSound(SoundID.POWER_UP_GET);
        powerUpUseSound = AssetLibrary.getSound(SoundID.POWER_UP_USE);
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

        // Get Current Player:
        String username = frame.getCurrentPlayerUsername();
        if (username == null) {
            System.out.println("No current username!");
            return;
        }
        player = frame.getAccountData().getPlayers().get(username);
        if (player == null) {
            System.out.println("No current player");
            return;
        }

        // Creates a new Game Session with Level:
        session = new GameSession(level);
        // Starts the Timer:
        timer.start();

        // Set Frenzy State to Inactive:
        isFrenzyCurrentlyActive = false;

        // Start Game:
        gameInProgress = true;

        // Get Last High Score:
        startingHighScore = player.getHighScore();
        highScore = player.getHighScore();

        // Get Accessory:
        ImageID accessory = player.getEquippedAccessory();

        // Start Game for Waste and Power Up Panel:
        wastePowerUpPanel.startGame(level.getMaxFoodWaste());
        // Start Game for Score Panel:
        scorePanel.startGame(highScore);
        // Start Game for Animation Panel:
        animationPanel.startGame(level, accessory);
        // Start Game for Bottom Panel:
        bottomPanel.startGame();

        String word;
        for (int i = 0; i < 3; i++) {
            word = session.getWord(i);
            animationPanel.loadSushi(word);
        }

        updateBottomPanel();
    }

    private void playSound(Clip soundEffect) {
        if (AudioBox.isMuted()) return;
        // Play Sound Effect:
        soundEffect.stop();
        soundEffect.flush();
        soundEffect.setFramePosition(0);
        soundEffect.start();
    }

    /**
     * Controls what happens when the swing timer updates (controls character and timer 
     * animations).
     */
    public void actionPerformed(ActionEvent event) {
        // Only Update When Game in Progress:
        if (!gameInProgress) return;

        if (session.isGameOver()) {
            endGame("results");
            return;
        }

        // Update Power Ups:
        if (isFrenzyCurrentlyActive && !session.isFrenzyActive()) {
            isFrenzyCurrentlyActive = false;
            wastePowerUpPanel.removePowerUp(ImageID.POWER_UP_SUSHI_FRENZY_1);
            playSound(powerUpUseSound);
        }

        // Update Animations:
        // Update Character:
        characterCounter++;
        // Check if Character Moves:
        if (characterCounter >= 10) {
            // Move Character:
            animationPanel.nextCharacterFrame();
            // Reset Character Counter:
            characterCounter = 0;
        }

        // Update Timer:
        long timeLeft = session.getTimeLeft();
        // Get Time Left In Seconds Rounded Up: e.g. 1090 milliseconds --> 2 seconds
        int timeLeftSeconds = (int) Math.ceil(timeLeft/1000.0);
        // Find Timer Frame: e.g. 3rd frame (2 bars) = 5 - 2 seconds
        int timerFrame = 5 - timeLeftSeconds;
        // Set Timer Frame to 0 If No Need for Countdown:
        if (timerFrame < 0) timerFrame = 0;
        // Set Timer Frame:
        animationPanel.setTimerFrame(timerFrame);

        // When Time Runs Out:
        if (timeLeftSeconds == 0) {
            // Play Timer Sound Effect:
            playSound(timerSound);
            // Get Word to Be Validated:
            String currentWord = session.getCurrentWord();
            // Get Whether Word is Correct:
            boolean isCorrect = session.validateWord();
            checkPowerUpEvents();
            // If Correct: Eat Sushi for Word:
            if (isCorrect) {
                // Play Bite Sound Effect:
                playSound(eatingSound);
                // Set Character Animation:
                animationPanel.setCharacterAnimation(1);
                // Set Character to Be Eating:
                animationPanel.setIsEating(isCorrect);
                // Set Sushi as Eaten:
                animationPanel.setSushiEaten(currentWord);
                // Reset Character Counter:
                characterCounter = 0;
            }

            // Get Sushi for Next Word:
            animationPanel.loadSushi(session.getWord(session.getCurrentWordIndex() + 2));

            // Update Food Waste and Power Up Panel:
            wastePowerUpPanel.setFoodWaste(session.getFoodWasteStrikes());
            // Update Score Panel:
            updateScorePanel();
            // Update Bottom Panel:
            updateBottomPanel();
        }

        // Repaint Gameplay Panel:
        gameplayPanel.repaint();
    }

    private void updateScorePanel() {
        // Get Current Score:
        long currentScore = session.getCurrentScore();

        // Update Current Score in Score Panel:
        scorePanel.setCurrentScore(currentScore);

        // Update High Score:
        if (currentScore > highScore) {
            highScore = currentScore;
            player.setHighScore(currentScore);
        }

        // Update High Score in Score Panel:
        scorePanel.setHighScore(highScore);

        // Get Current WPM:
        int currentWPM = (int) session.getCurrentWPM();

        // Update Current WPM:
        scorePanel.setCurrentWPM(currentWPM);

        // Refresh Score Panel:
        scorePanel.update();
    }

    private void updateBottomPanel() {
        bottomPanel.updateWord(session.getCurrentWord(), session.getWordState());
    }
    
    private void checkPowerUpEvents() {
        if (session.getLifesaverEarnedThisWord()) {
            wastePowerUpPanel.addPowerUp(ImageID.POWER_UP_LIFESAVER_1);
            playSound(powerUpSound);
        }
        if (session.getFrenzyEarnedThisWord()) {
            wastePowerUpPanel.addPowerUp(ImageID.POWER_UP_SUSHI_FRENZY_1);
            isFrenzyCurrentlyActive = true;
            playSound(powerUpSound);
        }
        if (session.getLifesaverUsedThisWord()) {
            wastePowerUpPanel.removePowerUp(ImageID.POWER_UP_LIFESAVER_1);
            playSound(powerUpUseSound);
        }
    }

    public void handleTyping(char character) {
        // Only Update When Game in Progress:
        if (!gameInProgress) return;

        // Update Game Session:
        if (character == '\n' || character == '\r') {
            // Get Word to Be Validated:
            String currentWord = session.getCurrentWord();
            // Get Whether Word is Correct:
            boolean isCorrect = session.validateWord();
            checkPowerUpEvents();

            // Update Food Waste and Power Up Panel:
            wastePowerUpPanel.setFoodWaste(session.getFoodWasteStrikes());

            // Update Score Panel:
            updateScorePanel();

            // Update Animation Panel:
            // If Correct:
            if (isCorrect) {
                // Play Bite Sound Effect:
                playSound(eatingSound);
                // Set Character Animation:
                animationPanel.setCharacterAnimation(1);
                // Set Character to Be Eating:
                animationPanel.setIsEating(isCorrect);
                // Set Sushi as Eaten:
                animationPanel.setSushiEaten(currentWord);
                // Reset Character Counter:
                characterCounter = 0;
            }

            // Play Timer Sound Effect:
            playSound(timerSound);
            // Get Sushi for Next Word:
            animationPanel.loadSushi(session.getWord(session.getCurrentWordIndex() + 2));

            // Update Bottom Panel:
            updateBottomPanel();
        } else if (character == '\b') {
            // Delete Letter:
            session.deleteLetter();

            // Update Bottom Panel:
            updateBottomPanel();
        } else if (Character.isLetter(character)) { 
            // Validate Letter:
            session.validateLetter(character);

            // Update Bottom Panel:
            updateBottomPanel();
        }
        // Repaint Panel:
        gameplayPanel.repaint();

        if (session.isGameOver()) {
            endGame("results");
            return;
        }
    }

    private void showSaveWindow(boolean isSaved) {
        // Create Save Message:
        JLabel saveMessage = new JLabel("Your progress has been saved!", SwingConstants.CENTER);
        // Style Save Message:
        saveMessage.setFont(UIStyle.BODY_TEXT);

        // Create Save Window:
        JOptionPane.showConfirmDialog(frame, saveMessage, "Progress Saved", JOptionPane.PLAIN_MESSAGE);
    }

    // Confirms Quit Game:
    // @author Sarina
    private boolean confirmQuitGame() {
        int choice = JOptionPane.showConfirmDialog(frame, "Are you sure you want to save and quit this game?",
            "Quit Game", JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);

        return choice == JOptionPane.YES_OPTION;
    }

    // Saves Account Data:
    // @author Sarina
    // @author Anqi
    private void persistAccountData() {
        try {
            // Save Data:
            frame.getAccountStore().save(frame.getAccountData());
            // Show Save Confirmation:
            showSaveWindow(true);
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(frame, "Could not save accounts: " + ex.getMessage(),
                "SushiStream", JOptionPane.ERROR_MESSAGE);
        }
    }

    public void endGame(String screen) {
        if (!gameInProgress) return;

        if ("playerScreen".equals(screen) && !confirmQuitGame()) return;

        System.out.println("End Game");
        
        // Stop Game:
        gameInProgress = false;
        
        // End Session:
        session.validateWord();
        session.endSession();
        timer.stop();
        // Save Session Stats:
        SessionStats sessionStats = session.getSessionStats();
        long sessionScore = session.getCurrentScore();
        long coinsEarned = Math.max(0, sessionScore / 100);
        player.recordGameResults(sessionScore, sessionStats, level.getLevelID());
        if (sessionScore > startingHighScore) {
            frame.getAccountData().addGlobalHighScore(player.getUsername(), sessionScore);
        }
        highScore = player.getHighScore();

        // Persist account updates to JSON immediately.
        persistAccountData();

        if ("results".equals(screen)) {
            frame.setLastGameplayResults(sessionStats, sessionScore, highScore, coinsEarned);
            if (sessionStats.getIsLevelCleared()) {
                frame.setGameplayResultMessage("Level completed!");
            } else {
                frame.setGameplayResultMessage("No more lives, game over!");
            }
        }

        // Stop Level Background Music:
        AudioBox.stopMusic();
        AudioBox.resetMusic();

        // Set New Background Music:
        AudioBox.setMusic(SoundID.BACKGROUND);
        AudioBox.playMusic();
        
        // Show New Screen:
        frame.showScreen(screen);
    }
}
