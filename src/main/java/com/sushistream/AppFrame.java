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

    public AppFrame() {

        setTitle("SushiStream");
        setSize(1080, 720);
        setResizable(false);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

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

        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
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

        JButton muteToggleBtn = new JButton();
        muteToggleBtn.setOpaque(false);
        muteToggleBtn.setContentAreaFilled(false);
        muteToggleBtn.setBorderPainted(false);
        muteToggleBtn.setFocusPainted(false);
        muteToggleBtn.setFocusable(false);
        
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
        
        muteToggleBtn.addActionListener(e -> {
            if (AudioBox.isMuted()) {
                AudioBox.unmute();
            } else {
                AudioBox.mute();
            }
            updateMuteIcon.run();
        });
        
        updateMuteIcon.run();
        
        JLayeredPane layeredPane = getLayeredPane();
        muteToggleBtn.setBounds(1000, 20, 60, 60);
        layeredPane.add(muteToggleBtn, JLayeredPane.PALETTE_LAYER);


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

        add(container);
        showScreen("mainMenu");

        AudioBox.setMusic(SoundID.BACKGROUND);
        AudioBox.playMusic();

        setVisible(true);
    }

    public void showScreen(String name){
        layout.show(container, name);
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

    public AccountData getAccountData() {
        return accountData;
    }

    public AccountStore getAccountStore() {
        return accountStore;
    }

    public String getCurrentPlayerUsername() {
        return currentPlayerUsername;
    }

    public void setCurrentPlayerUsername(String username) {
        this.currentPlayerUsername = username;
        applyFontScaleFromPlayer(username);
    }

    public int getCurrentLevel() {
        return currentLevel;
    }

    public void setCurrentLevel(int level) {
        this.currentLevel = level;
    }

    public String getInspectedPlayerUsername() {
        return inspectedPlayerUsername;
    }

    public void setInspectedPlayerUsername(String inspectedPlayerUsername) {
        this.inspectedPlayerUsername = inspectedPlayerUsername;
    }

    public String getGameplayResultMessage() {
        return gameplayResultMessage;
    }

    public void setGameplayResultMessage(String gameplayResultMessage) {
        this.gameplayResultMessage = gameplayResultMessage;
    }

    public void setLastGameplayResults(SessionStats sessionStats, long score, long highScore, long coinsEarned) {
        this.lastSessionStats = sessionStats;
        this.lastSessionScore = score;
        this.lastSessionHighScore = highScore;
        this.lastSessionCoinsEarned = coinsEarned;
    }

    public SessionStats getLastSessionStats() {
        return lastSessionStats;
    }

    public long getLastSessionScore() {
        return lastSessionScore;
    }

    public long getLastSessionHighScore() {
        return lastSessionHighScore;
    }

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
