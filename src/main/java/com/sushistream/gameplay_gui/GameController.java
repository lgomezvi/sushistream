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
 * Game Controller connects the business logic of the game (game session) with keyboard input,
 * and the view (panels). The constructor takes in an app frame, and gameplay panel. Game 
 * controller contains a method to start the game from a given level, to update the screen at
 * a regular interval, to process keyboard input and to handle ending the game.
 * @see GameSession
 * @see GameplayPanel
 * @see WastePowerUpPanel
 * @see ScorePanel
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
    // Starting High Score:
    private long startingHighScore = 0;
    // High Score:
    private long highScore = 0;

    // Animation Counters:
    private int characterCounter = 0;
    private int eatingCounter = 0;
    private int timerCounter = 0;

    // Sound Effects:
    private Clip eatingSound;
    private Clip timerSound;
    private Clip powerUpSound;
    private Clip powerUpUseSound;

    // Whether Sushi Frenzy Active:
    private boolean isFrenzyCurrentlyActive = false;

    // Whether Game in Progress:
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
        animationPanel = gameplayPanel.getAnimationPanel();
        // Set Bottom Panel:
        bottomPanel = gameplayPanel.getBottomPanel();
        
        // Set Swing Timer:
        timer = new Timer(100, this);

        // Set Sound Effects:
        // Eating Sound:
        eatingSound = AssetLibrary.getSound(SoundID.BITE);
        // Timer Sound:
        timerSound = AssetLibrary.getSound(SoundID.BUTTON);
        // Power Up Sound:
        powerUpSound = AssetLibrary.getSound(SoundID.POWER_UP_GET);
        // Power Up Use Sound:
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

        // Store Temporary Words:
        String tempWord;
        // Set Up First 3 Sushi on Conveyor Belt
        for (int i = 0; i < 3; i++) {
            // Get Word:
            tempWord = session.getWord(i);
            // Load Sushi:
            animationPanel.loadSushi(tempWord);
        }

        // Update Bottom Panel:
        updateBottomPanel();
    }

    // Play Sound Clip:
    private void playSound(Clip soundEffect) {
        // Do Not Play if Muted:
        if (AudioBox.isMuted()) return;
        // Play Sound Effect:
        soundEffect.stop();
        soundEffect.flush();
        soundEffect.setFramePosition(0);
        soundEffect.start();
    }

    // Check Power Up Events:
    // @author Clara
    private void checkPowerUpEvents() {
        // If Lifesaver Power Up Earned:
        if (session.getLifesaverEarnedThisWord()) {
            // Add Lifesaver Power Up:
            wastePowerUpPanel.addPowerUp(ImageID.POWER_UP_LIFESAVER_1);
            // Play Power Up Sound:
            playSound(powerUpSound);
        }
        // If Sushi Frenzy Power Up Earned:
        if (session.getFrenzyEarnedThisWord()) {
            // Add Sushi Frenzy Power Up:
            wastePowerUpPanel.addPowerUp(ImageID.POWER_UP_SUSHI_FRENZY_1);
            // Set Frenzy to Active
            isFrenzyCurrentlyActive = true;
            // Play Power Up Sound:
            playSound(powerUpSound);
        }
        // If Life Saver Used:
        if (session.getLifesaverUsedThisWord()) {
            // Remove Lifesaver Power Up:
            wastePowerUpPanel.removePowerUp(ImageID.POWER_UP_LIFESAVER_1);
            // Play Power Up Sound:
            playSound(powerUpUseSound);
        }
    }

    // Update Score Panel:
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

    // Update Animations if Word Correct:
    private void updateCorrect(String word) {
        // Play Bite Sound Effect:
        playSound(eatingSound);

        // Set Character Animation:
        animationPanel.setCharacterAnimation(1);
        // Reset Character Counter:
        characterCounter = 0;
        // Set Character to Be Eating:
        animationPanel.setIsEating(true);
        // Set Eating Counter to 45:
        eatingCounter = 45;

        // Set Sushi as Eaten:
        animationPanel.setSushiEaten(word);
    }

    // Update Bottom Panel:
    private void updateBottomPanel() {
        // Update Current Word State:
        bottomPanel.updateWord(session.getWordState());
    }

    private void updateProcessWord() {
        // Play Timer Sound Effect:
        playSound(timerSound);
            
        // Get Word to Be Validated:
        String currentWord = session.getCurrentWord();
        // Get Whether Word is Correct:
        boolean isCorrect = session.validateWord();

        // Check Power Up Events:
        checkPowerUpEvents();

        // Update Food Waste and Power Up Panel:
        wastePowerUpPanel.setFoodWaste(session.getFoodWasteStrikes());

        // Update Score Panel:
        updateScorePanel();

        // If Correct: Update Animation Panel:
        if (isCorrect) updateCorrect(currentWord);

        // Set Timer as Full:
        animationPanel.setTimerFrame(5);
        // Timer Set to Full: Wait 3 Counts
        timerCounter = 3;

        // Get Sushi for Next Word:
        animationPanel.loadSushi(session.getWord(session.getCurrentWordIndex() + 2));

        // Update Bottom Panel:
        updateBottomPanel();
    }

    /**
     * Updates game after each specific timer interval. Will not update if game is not in
     * progress. Checks game over condition, updates power up flags, updates 
     */
    public void actionPerformed(ActionEvent event) {
        // Only Update When Game in Progress:
        if (!gameInProgress) return;

        // Check Game Over:
        if (session.isGameOver()) {
            // End Game to Results
            endGame("results");
            // Return
            return;
        }

        // Update Power Ups:
        // @author Clara
        if (isFrenzyCurrentlyActive && !session.isFrenzyActive()) {
            isFrenzyCurrentlyActive = false;
            wastePowerUpPanel.removePowerUp(ImageID.POWER_UP_SUSHI_FRENZY_1);
            playSound(powerUpUseSound);
        }

        // Update Character Animation:
        characterCounter++;
        // Check if Character Moves:
        if (characterCounter >= 10) {
            // Move Character:
            animationPanel.nextCharacterFrame();
            // Reset Character Counter:
            characterCounter = 0;
        }

        // Update Eating Animation:
        // If Counter > 0: Still Eating
        if (eatingCounter > 0) {
            // Decrement Eating Counter:
            eatingCounter--;
        }
        // If Counter = 0: Set to Not Eating
        else animationPanel.setIsEating(false);

        // Update Timer Animation:
        // Get Time Left in Milliseconds:
        long timeLeft = session.getTimeLeft();
        // Get Time Left In Seconds Rounded Up: e.g. 1090 milliseconds --> 2 seconds
        int timeLeftSeconds = (int) Math.ceil(timeLeft/1000.0);
        // Timer Already Full: Wait Specified Counts
        if (timerCounter > 0) {
            // Decrement Counter:
            timerCounter--;
        }
        // Timer Not Full: Set Timer Frame
        else {
            // Find Timer Frame: e.g. 3rd frame (2 bars) = 5 - 2 seconds
            int timerFrame = 5 - timeLeftSeconds;
            // Set Timer Frame to 0 If No Need for Countdown:
            if (timerFrame < 0) timerFrame = 0;
            // Set Timer Frame:
            animationPanel.setTimerFrame(timerFrame);
            // If Timer Full: Wait 3 Counts:
            if (timerFrame == 5) timerCounter = 3;
        }

        // When Time Runs Out: Process Word and Update
        if (timeLeftSeconds == 0) updateProcessWord();

        // Repaint Gameplay Panel:
        gameplayPanel.repaint();
    }

    /**
     * Handles keyboard input. Only updates when game is in progress. Will update the game
     * session and the GUI depending on the keyboard input.
     * @param character The keyboard input
     */
    public void handleTyping(char character) {
        // Only Update When Game in Progress:
        if (!gameInProgress) return;
        
        // Check if Update Pressed: 
        // Check if Enter Pressed: Process Word and Update
        if (character == '\n' || character == '\r') updateProcessWord();
        // Check if Backspace Pressed:
        else if (character == '\b') {
            // Delete Letter:
            session.deleteLetter();
            // Update Bottom Panel:
            updateBottomPanel();
        }
        // Check if Letter Pressed:
        else if (Character.isLetter(character)) {
            // Validate Letter:
            session.validateLetter(character);
            // Update Bottom Panel:
            updateBottomPanel();
        }
        // Check if Escape Pressed: End Game to Player Screen
        else if (character == '\u001b') {
            endGame("playerScreen");
            return;
        }

        // Repaint Panel:
        gameplayPanel.repaint();

        // Check if Session is Over: End Game to Results
        if (session.isGameOver()) endGame("results");
    }

    // Show Successful Save Window:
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
        // Create Confirmation Window:
        int choice = JOptionPane.showConfirmDialog(frame, "Are you sure you want to save and quit this game?",
            "Quit Game", JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);

        // Return Choice
        return choice == JOptionPane.YES_OPTION;
    }

    // Save Account Data:
    // @author Sarina
    private void persistAccountData() {
        try {
            // Save Data:
            frame.getAccountStore().save(frame.getAccountData());
            // Show Save Window:
            showSaveWindow(true);
        } catch (IOException ex) {
            // Create Error Window:
            JOptionPane.showMessageDialog(frame, "Could not save accounts: " + ex.getMessage(),
                "SushiStream", JOptionPane.ERROR_MESSAGE);
        }
    }

    /**
     * Ends the game and returns back to the given screen. Will not work if game not
     * in progress. Will check which screen will be next and show the corresponding window.
     * Ends the game session and gets the session statistics. Will save the player progress 
     * and display a save confirmation afterwards or an error message if progress cannot be 
     * saved. Will stop the level music and play menu music.
     * @param screen The given screen to go to
     */
    public void endGame(String screen) {
        // Makes Sure Game in Progress:
        if (!gameInProgress) return;

        // Stop Game:
        gameInProgress = false;
        // Stop Timer:
        timer.stop();

        // If Player Screen: Check with Confirmation Window
        // @author Sarina
        if ("playerScreen".equals(screen)) {
            // Go Back if Cancelled:
            if (!confirmQuitGame()) {
                gameInProgress = true;
                timer.start();
                return;
            }
            // Validate Last Word:
            else session.validateWord();
        }
        
        // End Session:
        session.endSession();

        // Get Session Stats:
        SessionStats sessionStats = session.getSessionStats();
        // Save Session Stats:
        // @author Sarina
        long sessionScore = session.getCurrentScore();
        long coinsEarned = Math.max(0, sessionScore / 100); 
        player.recordGameResults(sessionScore, sessionStats, level.getLevelID());
        if (sessionScore > startingHighScore) {
            frame.getAccountData().addGlobalHighScore(player.getUsername(), sessionScore);
        }
        highScore = player.getHighScore();
        // Save Data:
        persistAccountData();

        // If Going to Results Screen:
        // @author Sarina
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
        // Reset Level Background Music:
        AudioBox.resetMusic();

        // Set New Background Music:
        AudioBox.setMusic(SoundID.BACKGROUND);
        // Play Background Music:
        AudioBox.playMusic();

        // Inform Gameplay Panel:
        gameplayPanel.endGame();
        
        // Show New Screen:
        frame.showScreen(screen);
    }
}
