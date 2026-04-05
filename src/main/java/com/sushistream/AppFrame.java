package com.sushistream;

import com.sushistream.persistence.AccountData;
import com.sushistream.persistence.AccountStore;
import com.sushistream.gameplay_logic.SessionStats;
import com.sushistream.screens.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.io.IOException;

/**
 * Main application frame that owns the card layout and shared runtime state.
 * Screens use this class as their central navigation and persistence hub.
 * 
 * @author Sarina Cheng
 */
public class AppFrame extends JFrame {

    CardLayout layout = new CardLayout();
    JPanel container = new JPanel(layout);

    private final AccountStore accountStore = new AccountStore();
    private final AccountData accountData;
    private PlayerScreenPanel playerScreenPanel;
    private ItemShopPanel itemShopPanel;
    private ResetPasswordForPlayerPanel resetPasswordForPlayerPanel;
    private ResetStatisticsForPlayerPanel resetStatisticsForPlayerPanel;
    private String currentPlayerUsername;
    private String inspectedPlayerUsername;
    private int currentLevel = 1;
    private String gameplayResultMessage = "[results message]";
    private SessionStats lastSessionStats;
    private long lastSessionScore = 0;
    private long lastSessionHighScore = 0;
    private long lastSessionCoinsEarned = 0;

    /**
     * Builds the main game window, loads persisted account data, wires global controls,
     * and registers all screen panels in the card container.
     */
    public AppFrame() {

        // Configure top-level frame properties.
        setTitle("SushiStream");
        setSize(1080, 720);
        setResizable(false);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Load persisted account data, and fall back to a blank model on failure.
        AccountData loaded;
        try {
            loaded = accountStore.load();
        } catch (IOException e) {
            JOptionPane.showMessageDialog(
                    null,
                    "Could not load accounts: " + e.getMessage(),
                    "SushiStream",
                    JOptionPane.ERROR_MESSAGE);
            loaded = new AccountData();
        }
        this.accountData = loaded;

        // Save account data when the application window closes.
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                // Persist account state whenever the user closes the window.
                try {
                    accountStore.save(accountData);
                } catch (IOException ex) {
                    JOptionPane.showMessageDialog(
                            AppFrame.this,
                            "Could not save accounts: " + ex.getMessage(),
                            "SushiStream",
                            JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        // Build and style the floating mute/unmute toggle button.
        JButton muteToggleBtn = new JButton();
        muteToggleBtn.setOpaque(false);
        muteToggleBtn.setContentAreaFilled(false);
        muteToggleBtn.setBorderPainted(false);
        muteToggleBtn.setFocusPainted(false);
        muteToggleBtn.setFocusable(false);
        
        // Repaints and rescales the mute toggle icon to reflect current audio state.
        java.lang.Runnable updateMuteIcon = () -> {
            if (AudioBox.isMuted()) {
                ButtonPainter.paintButton(muteToggleBtn, ImageID.UNMUTE_BUTTON_3);
            } else {
                ButtonPainter.paintButton(muteToggleBtn, ImageID.MUTE_BUTTON_3);
            }
            
            int s = 60;
            if (muteToggleBtn.getIcon() instanceof javax.swing.ImageIcon) {
                java.awt.Image img = ((javax.swing.ImageIcon) muteToggleBtn.getIcon()).getImage();
                muteToggleBtn.setIcon(new javax.swing.ImageIcon(img.getScaledInstance(s, s, java.awt.Image.SCALE_SMOOTH)));
            }
            if (muteToggleBtn.getRolloverIcon() instanceof javax.swing.ImageIcon) {
                java.awt.Image img = ((javax.swing.ImageIcon) muteToggleBtn.getRolloverIcon()).getImage();
                muteToggleBtn.setRolloverIcon(new javax.swing.ImageIcon(img.getScaledInstance(s, s, java.awt.Image.SCALE_SMOOTH)));
            }
            if (muteToggleBtn.getPressedIcon() instanceof javax.swing.ImageIcon) {
                java.awt.Image img = ((javax.swing.ImageIcon) muteToggleBtn.getPressedIcon()).getImage();
                muteToggleBtn.setPressedIcon(new javax.swing.ImageIcon(img.getScaledInstance(s, s, java.awt.Image.SCALE_SMOOTH)));
            }
        };
        
        // Toggle audio state and immediately refresh the button icons.
        muteToggleBtn.addActionListener(e -> {
            if (AudioBox.isMuted()) {
                AudioBox.unmute();
            } else {
                AudioBox.mute();
            }
            updateMuteIcon.run();
        });
        
        // Initialize the mute button icon once during startup.
        updateMuteIcon.run();
        
        // Pin the mute button to the frame's layered pane so it stays above screens.
        JLayeredPane layeredPane = getLayeredPane();
        muteToggleBtn.setBounds(1000, 20, 60, 60);
        layeredPane.add(muteToggleBtn, JLayeredPane.PALETTE_LAYER);


        // Register all application screens with the card layout container.
        container.add(new MainMenuPanel(this), "mainMenu");
        container.add(new MainMenuDataPanel(this), "mainMenuData");
        container.add(new LoginPanel(this), "login");
        playerScreenPanel = new PlayerScreenPanel(this);
        container.add(playerScreenPanel, "playerScreen");
        container.add(new ChooseLevelPanel(this), "chooseLevel");
        container.add(new GameplayPanel(this), "gameplay");
        container.add(new ResultsScreenPanel(this), "results");
        container.add(new TypingStatisticsPanel(this), "typingStatistics");
        itemShopPanel = new ItemShopPanel(this);
        container.add(itemShopPanel, "itemShop");
        container.add(new ViewHighScoresPanel(this), "viewHighScores");
        container.add(new HowToPlayScreenPanel(this), "howToPlay");
        container.add(new AdminLoginPanel(this), "adminLogin");
        container.add(new AdminControlsPanel(this), "adminControls");
        container.add(new PlayerManagementPanel(this), "playerManagement");
        container.add(new CreateNewAccountPanel(this), "createNewAccount");
        container.add(new PlayerAdminControlsPanel(this), "playerAdminControls");
        container.add(new PlayerTypingStatisticsPanel(this), "playerTypingStatistics");
        resetPasswordForPlayerPanel = new ResetPasswordForPlayerPanel(this);
        container.add(resetPasswordForPlayerPanel, "resetPasswordForPlayer");
        resetStatisticsForPlayerPanel = new ResetStatisticsForPlayerPanel(this);
        container.add(resetStatisticsForPlayerPanel, "resetStatisticsForPlayer");
        container.add(new ResetOverallHighScoresPanel(this), "resetOverallHighScores");

        // Attach screen container and open the initial screen.
        add(container);
        showScreen("mainMenu");

        // Start background music for the app.
        AudioBox.setMusic(SoundID.BACKGROUND);
        AudioBox.playMusic();

        // Reveal the frame after setup has completed.
        setVisible(true);
    }

    /**
     * Navigates to a named screen and runs any required refresh hooks for that screen.
     *
     * @param name card name of the destination screen
     */
    public void showScreen(String name){
        // Switch to the requested card.
        layout.show(container, name);

        // Refresh stateful screens when they are shown.
        if ("playerScreen".equals(name)) {
            playerScreenPanel.refreshWelcomeText();
        } else if ("itemShop".equals(name)) {
            itemShopPanel.refresh();
        } else if ("resetPasswordForPlayer".equals(name)) {
            resetPasswordForPlayerPanel.refresh();
        } else if ("resetStatisticsForPlayer".equals(name)) {
            resetStatisticsForPlayerPanel.refresh();
        }
    }

    /**
     * Returns in-memory account data shared by all screens.
     *
     * @return loaded account data model
     */
    public AccountData getAccountData() {
        return accountData;
    }

    /**
     * Returns the persistence gateway used to read and save account data.
     *
     * @return account store instance
     */
    public AccountStore getAccountStore() {
        return accountStore;
    }

    /**
     * Gets the username of the currently logged-in player.
     *
     * @return current player username, or null when not logged in
     */
    public String getCurrentPlayerUsername() {
        return currentPlayerUsername;
    }

    /**
     * Sets the username of the active player session.
     *
     * @param username player username to store as current session user
     */
    public void setCurrentPlayerUsername(String username) {
        this.currentPlayerUsername = username;
        applyFontScaleFromPlayer(username);
    }

    /**
     * Returns the level selected for the next or current gameplay run.
     *
     * @return current level index
     */
    public int getCurrentLevel() {
        return currentLevel;
    }

    /**
     * Updates the level that gameplay screens should launch.
     *
     * @param level level index to launch
     */
    public void setCurrentLevel(int level) {
        this.currentLevel = level;
    }

    /**
     * Gets the username of the player currently selected by admin workflows.
     *
     * @return inspected player username, or null when none selected
     */
    public String getInspectedPlayerUsername() {
        return inspectedPlayerUsername;
    }

    /**
     * Stores which player account admin screens are currently inspecting.
     *
     * @param inspectedPlayerUsername selected username for admin tools
     */
    public void setInspectedPlayerUsername(String inspectedPlayerUsername) {
        this.inspectedPlayerUsername = inspectedPlayerUsername;
    }

    /**
     * Returns the transient message shown on the results screen.
     *
     * @return gameplay result message text
     */
    public String getGameplayResultMessage() {
        return gameplayResultMessage;
    }

    /**
     * Sets the transient results message to display after a run completes.
     *
     * @param gameplayResultMessage text for results screen messaging
     */
    public void setGameplayResultMessage(String gameplayResultMessage) {
        this.gameplayResultMessage = gameplayResultMessage;
    }

    /**
     * Saves the most recent gameplay outcome so other screens can render summaries.
     *
     * @param sessionStats detailed typing metrics from the session
     * @param score score earned during the session
     * @param highScore player's resulting personal high score
     * @param coinsEarned coins awarded for the session
     */
    public void setLastGameplayResults(SessionStats sessionStats, long score, long highScore, long coinsEarned) {
        this.lastSessionStats = sessionStats;
        this.lastSessionScore = score;
        this.lastSessionHighScore = highScore;
        this.lastSessionCoinsEarned = coinsEarned;
    }

    /**
     * Returns typing statistics from the last completed gameplay session.
     *
     * @return last session stats snapshot
     */
    public SessionStats getLastSessionStats() {
        return lastSessionStats;
    }

    /**
     * Returns the raw score from the last completed gameplay session.
     *
     * @return last session score
     */
    public long getLastSessionScore() {
        return lastSessionScore;
    }

    /**
     * Returns the player's post-session high score value captured after last run.
     *
     * @return last session high score
     */
    public long getLastSessionHighScore() {
        return lastSessionHighScore;
    }

    /**
     * Returns the coin reward from the last completed session.
     *
     * @return last session coin reward
     */
    public long getLastSessionCoinsEarned() {
        return lastSessionCoinsEarned;
    }

    // -----------------------------------------------------------------------
    // Font scale helpers
    // -----------------------------------------------------------------------

    /**
     * Reads the logged-in player's font scale preference and applies it to UIStyle.
     * Call this after login so the player's saved preference is restored.
     */
    public void applyFontScaleFromPlayer(String username) {
        if (username == null || accountData == null) return;
        com.sushistream.accounts.Player p = accountData.getPlayers().get(username);
        if (p == null) return;
        try {
            UIStyle.FontScale scale = UIStyle.FontScale.valueOf(p.getFontScale());
            UIStyle.setScale(scale);
        } catch (IllegalArgumentException ignored) {
            UIStyle.setScale(UIStyle.FontScale.NORMAL);
        }
    }

    /**
     * Persists the given font scale for the currently logged-in player, then
     * rebuilds all card-layout panels so every screen redraws with the new font.
     *
     * @param scale The new font scale to apply.
     */
    public void applyFontScale(UIStyle.FontScale scale) {
        UIStyle.setScale(scale);

        // Persist preference if a player is currently logged in
        if (currentPlayerUsername != null && accountData != null) {
            com.sushistream.accounts.Player p = accountData.getPlayers().get(currentPlayerUsername);
            if (p != null) {
                p.setFontScale(scale.name());
                try {
                    getAccountStore().save(accountData);
                } catch (java.io.IOException ex) {
                    JOptionPane.showMessageDialog(this,
                        "Could not save font preference: " + ex.getMessage(),
                        "SushiStream", JOptionPane.WARNING_MESSAGE);
                }
            }
        }

        rebuildPanels();
    }

    /**
     * Recreates every card-layout panel so they all pick up the current UIStyle
     * font scale.  All runtime state (username, level, results, etc.) is safely
     * preserved in AppFrame fields and is therefore unaffected.
     */
    public void rebuildPanels() {
        container.removeAll();

        container.add(new MainMenuPanel(this), "mainMenu");
        container.add(new MainMenuDataPanel(this), "mainMenuData");
        container.add(new LoginPanel(this), "login");
        playerScreenPanel = new PlayerScreenPanel(this);
        container.add(playerScreenPanel, "playerScreen");
        container.add(new ChooseLevelPanel(this), "chooseLevel");
        container.add(new GameplayPanel(this), "gameplay");
        container.add(new ResultsScreenPanel(this), "results");
        container.add(new TypingStatisticsPanel(this), "typingStatistics");
        itemShopPanel = new ItemShopPanel(this);
        container.add(itemShopPanel, "itemShop");
        container.add(new ViewHighScoresPanel(this), "viewHighScores");
        container.add(new HowToPlayScreenPanel(this), "howToPlay");
        container.add(new AdminLoginPanel(this), "adminLogin");
        container.add(new AdminControlsPanel(this), "adminControls");
        container.add(new PlayerManagementPanel(this), "playerManagement");
        container.add(new CreateNewAccountPanel(this), "createNewAccount");
        container.add(new PlayerAdminControlsPanel(this), "playerAdminControls");
        container.add(new PlayerTypingStatisticsPanel(this), "playerTypingStatistics");
        resetPasswordForPlayerPanel = new ResetPasswordForPlayerPanel(this);
        container.add(resetPasswordForPlayerPanel, "resetPasswordForPlayer");
        resetStatisticsForPlayerPanel = new ResetStatisticsForPlayerPanel(this);
        container.add(resetStatisticsForPlayerPanel, "resetStatisticsForPlayer");
        container.add(new ResetOverallHighScoresPanel(this), "resetOverallHighScores");

        container.revalidate();
        container.repaint();

        // Return to main menu after rebuild
        showScreen("mainMenu");
    }
}
