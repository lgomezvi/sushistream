package com.sushistream.accounts;

import com.sushistream.gameplay_logic.LevelID;
import com.sushistream.gameplay_logic.SessionStats;

/**
 * Player account that tracks gameplay progress, statistics, inventory, and settings.
 * Instances are persisted to the main account save file.
 * @author Laura Gomez
 */
public class Player extends Account {
    // Placeholder objects for future stats, progress, and inventory subsystems:
    private final Object stats;
    private final Object progress;
    private final Object inventory;

    // Audio preferences:
    private boolean musicEnabled = true; // assumes players will want enabled at first 
    private boolean sfxEnabled = true;   // sound effects enabled by default

    // Accessibility preference for text size ("SMALL", "NORMAL", or "LARGE"):
    private String fontScale = "NORMAL";

    // Core gameplay statistics:
    private long highScore = 0;            // all-time best score across sessions
    private long coins = 0;               // in-game currency balance
    private long totalWordsTyped = 0;     // cumulative words typed correctly
    private double averageWPM = 0;        // rolling average words per minute
    private double peakWPM = 0;           // highest WPM recorded in a single session
    private double accuracy = 0;          // ratio of correct letters to total letters [0.0, 1.0]
    private double averageErrorCount = 0; // average number of errors per session
    private long totalTimePlayed = 0;     // total gameplay duration in milliseconds
    private long totalLettersTyped = 0;   // total individual key presses made
    private long totalErrorsTyped = 0;    // total incorrect key presses made
    private long gamesPlayed = 0;         // total completed game sessions

    // Level progression:
    private int highestLevelUnlocked = 1; // numeric index of the highest unlocked level (1=Easy, 2=Medium, 3=Hard)
    private boolean easyUnlocked = true;  // Easy is always available from account creation
    private boolean mediumUnlocked = false;
    private boolean hardUnlocked = false;

    // Cosmetic inventory:
    private java.util.Set<com.sushistream.ImageID> ownedAccessories = new java.util.HashSet<>(); // accessories purchased from the shop
    private com.sushistream.ImageID equippedAccessory = null; // currently worn accessory (null = none)
    private com.sushistream.ImageID avatarIcon = null;        // chosen avatar icon (null = default)

    /**
     * Constructor for a player account with the given username and password.
     * Stats, progress, and inventory are initialised to empty placeholder objects.
     * @param username the username for the new player account
     * @param password the password for the new player account
     */
    public Player(String username, String password) {
        super(username, password);
        this.stats = new Object();
        this.progress = new Object();
        this.inventory = new Object();
    }

    /**
     * Returns the player's stats placeholder object.
     * @return the stats object
     */
    public Object getStats() {
        return stats;
    }

    /**
     * Returns the player's progress placeholder object.
     * @return the progress object
     */
    public Object getProgress() {
        return progress;
    }

    /**
     * Returns the player's inventory placeholder object.
     * @return the inventory object
     */
    public Object getInventory() {
        return inventory;
    }

    /**
     * Returns whether background music is enabled for this player.
     * @return true if music is enabled, false otherwise
     */
    public boolean isMusicEnabled() {
        return musicEnabled;
    }

    /**
     * Returns whether sound effects are enabled for this player.
     * @return true if SFX are enabled, false otherwise
     */
    public boolean isSfxEnabled() {
        return sfxEnabled;
    }

    /**
     * Toggles both music and SFX on or off.
     * If both are currently enabled, both will be disabled, and vice versa.
     */
    public void toggleAudio() {
        musicEnabled = !musicEnabled;
        sfxEnabled = !sfxEnabled;
    }

    /**
     * Returns whether the Easy difficulty level is unlocked for this player.
     * @return true if Easy is unlocked, false otherwise
     */
    public boolean isEasyUnlocked() {
        return easyUnlocked;
    }

    /**
     * Sets whether the Easy difficulty level is unlocked.
     * If unlocked, also ensures the highest unlocked level is at least 1.
     * @param easyUnlocked true to unlock Easy, false to lock it
     */
    public void setEasyUnlocked(boolean easyUnlocked) {
        this.easyUnlocked = easyUnlocked;
        if (easyUnlocked) {
            highestLevelUnlocked = Math.max(highestLevelUnlocked, 1);
        }
    }

    /**
     * Returns whether the Medium difficulty level is unlocked for this player.
     * @return true if Medium is unlocked, false otherwise
     */
    public boolean isMediumUnlocked() {
        return mediumUnlocked;
    }

    /**
     * Sets whether the Medium difficulty level is unlocked.
     * If unlocked, also ensures the highest unlocked level is at least 2.
     * @param mediumUnlocked true to unlock Medium, false to lock it
     */
    public void setMediumUnlocked(boolean mediumUnlocked) {
        this.mediumUnlocked = mediumUnlocked;
        if (mediumUnlocked) {
            highestLevelUnlocked = Math.max(highestLevelUnlocked, 2);
        }
    }

    /**
     * Returns whether the Hard difficulty level is unlocked for this player.
     * @return true if Hard is unlocked, false otherwise
     */
    public boolean isHardUnlocked() {
        return hardUnlocked;
    }

    /**
     * Sets whether the Hard difficulty level is unlocked.
     * If unlocked, also ensures the highest unlocked level is at least 3.
     * @param hardUnlocked true to unlock Hard, false to lock it
     */
    public void setHardUnlocked(boolean hardUnlocked) {
        this.hardUnlocked = hardUnlocked;
        if (hardUnlocked) {
            highestLevelUnlocked = Math.max(highestLevelUnlocked, 3);
        }
    }

    /**
     * Applies audio settings from a saved profile.
     * @param musicEnabled true if background music should be enabled
     * @param sfxEnabled true if sound effects should be enabled
     */
    public void applyAudioSettings(boolean musicEnabled, boolean sfxEnabled) {
        this.musicEnabled = musicEnabled;
        this.sfxEnabled = sfxEnabled;
    }

    /** Returns the player's saved font scale preference (e.g. "SMALL", "NORMAL", "LARGE"). */
    public String getFontScale() {
        return fontScale == null ? "NORMAL" : fontScale;
    }

    /** Stores the player's font scale preference so it survives a save/load cycle. */
    public void setFontScale(String fontScale) {
        this.fontScale = fontScale;
    }

    /**
     * Updates this player's password.
     * @param newPassword the new password to assign
     */
    public void updatePassword(String newPassword) {
        setPassword(newPassword);
    }

    /**
     * Resets all gameplay statistics for this player to zero.
     * This includes scores, WPM, accuracy, error counts, and play time.
     */
    public void resetStats() {
        totalWordsTyped = 0;
        averageWPM = 0;
        peakWPM = 0;
        accuracy = 0;
        averageErrorCount = 0;
        totalTimePlayed = 0;
        totalLettersTyped = 0;
        totalErrorsTyped = 0;
        gamesPlayed = 0;
        highScore = 0;
    }

    /**
     * Returns the player's all-time highest score.
     * @return the high score
     */
    public long getHighScore() {
        return highScore;
    }

    /**
     * Sets the player's high score directly (used when loading from save file).
     * @param highScore the high score value to set
     */
    public void setHighScore(long highScore) {
        this.highScore = highScore;
    }

    /**
     * Returns the number of coins the player currently has.
     * @return the coin balance
     */
    public long getCoins() {
        return coins;
    }

    /**
     * Sets the player's coin balance (used when loading from save file).
     * @param coins the coin balance to set
     */
    public void setCoins(long coins) {
        this.coins = coins;
    }

    /**
     * Adds coins earned from a session score and updates the high score if exceeded.
     * Coins awarded are the session score divided by 100.
     * @param sessionScore the score achieved in the completed game session
     */
    public void addGameScore(long sessionScore) {
        this.coins += (sessionScore / 100);
        if (sessionScore > this.highScore) {
            this.highScore = sessionScore;
        }
    }

    /**
     * Returns the total number of words the player has typed across all sessions.
     * @return total words typed
     */
    public long getTotalWordsTyped() {
        return totalWordsTyped;
    }

    /**
     * Sets the total number of words typed. Values below zero are clamped to zero.
     * @param totalWordsTyped the value to set
     */
    public void setTotalWordsTyped(long totalWordsTyped) {
        this.totalWordsTyped = Math.max(0, totalWordsTyped);
    }

    /**
     * Returns the player's average words-per-minute across all sessions.
     * @return average WPM
     */
    public double getAverageWPM() {
        return averageWPM;
    }

    /**
     * Sets the player's average WPM. Values below zero are clamped to zero.
     * @param averageWPM the value to set
     */
    public void setAverageWPM(double averageWPM) {
        this.averageWPM = Math.max(0, averageWPM);
    }

    /**
     * Returns the player's highest recorded words-per-minute in a single session.
     * @return peak WPM
     */
    public double getPeakWPM() {
        return peakWPM;
    }

    /**
     * Sets the player's peak WPM. Values below zero are clamped to zero.
     * @param peakWPM the value to set
     */
    public void setPeakWPM(double peakWPM) {
        this.peakWPM = Math.max(0, peakWPM);
    }

    /**
     * Returns the player's typing accuracy as a ratio between 0.0 and 1.0.
     * @return accuracy ratio
     */
    public double getAccuracy() {
        return accuracy;
    }

    /**
     * Sets the player's accuracy ratio. Values are clamped to the range [0.0, 1.0].
     * @param accuracy the accuracy ratio to set
     */
    public void setAccuracy(double accuracy) {
        this.accuracy = Math.max(0, Math.min(1, accuracy));
    }

    /**
     * Returns the average number of typing errors per session.
     * @return average error count
     */
    public double getAverageErrorCount() {
        return averageErrorCount;
    }

    /**
     * Sets the average error count per session. Values below zero are clamped to zero.
     * @param averageErrorCount the value to set
     */
    public void setAverageErrorCount(double averageErrorCount) {
        this.averageErrorCount = Math.max(0, averageErrorCount);
    }

    /**
     * Returns the total time the player has spent in gameplay sessions, in milliseconds.
     * @return total time played in milliseconds
     */
    public long getTotalTimePlayed() {
        return totalTimePlayed;
    }

    /**
     * Sets total time played in milliseconds. Values below zero are clamped to zero.
     * @param totalTimePlayed the value to set
     */
    public void setTotalTimePlayed(long totalTimePlayed) {
        this.totalTimePlayed = Math.max(0, totalTimePlayed);
    }

    /**
     * Returns the total number of individual key presses (letters) the player has typed.
     * @return total letters typed
     */
    public long getTotalLettersTyped() {
        return totalLettersTyped;
    }

    /**
     * Sets the total number of letters typed. Values below zero are clamped to zero.
     * @param totalLettersTyped the value to set
     */
    public void setTotalLettersTyped(long totalLettersTyped) {
        this.totalLettersTyped = Math.max(0, totalLettersTyped);
    }

    /**
     * Returns the total number of incorrect key presses the player has made.
     * @return total errors typed
     */
    public long getTotalErrorsTyped() {
        return totalErrorsTyped;
    }

    /**
     * Sets the total number of errors typed. Values below zero are clamped to zero.
     * @param totalErrorsTyped the value to set
     */
    public void setTotalErrorsTyped(long totalErrorsTyped) {
        this.totalErrorsTyped = Math.max(0, totalErrorsTyped);
    }

    /**
     * Returns the total number of game sessions the player has completed.
     * @return games played count
     */
    public long getGamesPlayed() {
        return gamesPlayed;
    }

    /**
     * Sets the number of games played. Values below zero are clamped to zero.
     * @param gamesPlayed the value to set
     */
    public void setGamesPlayed(long gamesPlayed) {
        this.gamesPlayed = Math.max(0, gamesPlayed);
    }

    /**
     * Returns the highest difficulty level index this player has unlocked (1=Easy, 2=Medium, 3=Hard).
     * The value is recomputed from the individual unlock flags before being returned.
     * @return the highest level unlocked as an integer
     */
    public int getHighestLevelUnlocked() {
        if (hardUnlocked) highestLevelUnlocked = Math.max(highestLevelUnlocked, 3);
        else if (mediumUnlocked) highestLevelUnlocked = Math.max(highestLevelUnlocked, 2);
        else if (easyUnlocked) highestLevelUnlocked = Math.max(highestLevelUnlocked, 1);
        return highestLevelUnlocked;
    }

    /**
     * Sets the highest difficulty level unlocked and syncs the individual unlock flags.
     * The value is clamped to the range [1, 3]. Easy is always unlocked.
     * @param highestLevelUnlocked the highest level index to set (1=Easy, 2=Medium, 3=Hard)
     */
    public void setHighestLevelUnlocked(int highestLevelUnlocked) {
        this.highestLevelUnlocked = Math.max(1, Math.min(3, highestLevelUnlocked));
        easyUnlocked = true;
        if (this.highestLevelUnlocked >= 2) {
            mediumUnlocked = true;
        }
        if (this.highestLevelUnlocked >= 3) {
            hardUnlocked = true;
        }
    }

    /**
     * Records the results of a completed game session and updates all cumulative statistics.
     * Also awards coins proportional to the score, updates the high score if exceeded,
     * and applies level progression based on whether the level was cleared.
     * Does nothing if sessionStats or levelPlayed is null.
     * @param sessionScore the final score achieved in the session
     * @param sessionStats the detailed performance statistics from the session
     * @param levelPlayed the difficulty level that was played
     */
    public void recordGameResults(long sessionScore, SessionStats sessionStats, LevelID levelPlayed) {
        if (sessionStats == null || levelPlayed == null) {
            return;
        }

        gamesPlayed++;
        totalWordsTyped += sessionStats.getWordsTyped();
        totalLettersTyped += sessionStats.getLettersTotal();
        totalErrorsTyped += sessionStats.getErrorCount();
        totalTimePlayed += sessionStats.getTimePlayed();

        // Running average by completed sessions.
        averageWPM = ((averageWPM * (gamesPlayed - 1)) + sessionStats.getCurrentWPM()) / gamesPlayed;
        peakWPM = Math.max(peakWPM, sessionStats.getPeakWPM());
        averageErrorCount = (double) totalErrorsTyped / gamesPlayed;
        if (totalLettersTyped > 0) {
            accuracy = 1.0 - ((double) totalErrorsTyped / (double) totalLettersTyped);
        }

        if (sessionScore > highScore) {
            highScore = sessionScore;
        }
        if (sessionScore > 0) {
            coins += sessionScore / 100;
        }

        applyLevelProgression(levelPlayed, sessionStats.getIsLevelCleared());
    }

    private void applyLevelProgression(LevelID levelPlayed, boolean levelCleared) {
        if (easyUnlocked) {
            highestLevelUnlocked = Math.max(highestLevelUnlocked, 1);
        }
        if (mediumUnlocked) {
            highestLevelUnlocked = Math.max(highestLevelUnlocked, 2);
        }
        if (hardUnlocked) {
            highestLevelUnlocked = Math.max(highestLevelUnlocked, 3);
        }

        if (!levelCleared) {
            return;
        }

        if (levelPlayed == LevelID.EASY) {
            mediumUnlocked = true;
            highestLevelUnlocked = Math.max(highestLevelUnlocked, 2);
        } else if (levelPlayed == LevelID.MEDIUM) {
            hardUnlocked = true;
            highestLevelUnlocked = Math.max(highestLevelUnlocked, 3);
        } else {
            highestLevelUnlocked = 3;
        }
    }

    /**
     * Returns the set of accessories owned by this player.
     * @return set of owned accessory ImageIDs
     */
    public java.util.Set<com.sushistream.ImageID> getOwnedAccessories() {
        return ownedAccessories;
    }

    /**
     * Sets the complete set of accessories owned by this player (used when loading from save file).
     * @param ownedAccessories the set of owned accessory ImageIDs
     */
    public void setOwnedAccessories(java.util.Set<com.sushistream.ImageID> ownedAccessories) {
        this.ownedAccessories = ownedAccessories;
    }

    /**
     * Returns the currently equipped accessory, or null if none is equipped.
     * @return the equipped accessory ImageID, or null
     */
    public com.sushistream.ImageID getEquippedAccessory() {
        return equippedAccessory;
    }

    /**
     * Sets the currently equipped accessory (used when loading from save file).
     * @param equippedAccessory the accessory ImageID to equip, or null to unequip
     */
    public void setEquippedAccessory(com.sushistream.ImageID equippedAccessory) {
        this.equippedAccessory = equippedAccessory;
    }

    /**
     * Attempts to purchase an accessory for the given price.
     * The purchase succeeds only if the player has enough coins and does not already own the accessory.
     * @param id the ImageID of the accessory to purchase
     * @param price the coin cost of the accessory
     * @return true if the purchase was successful, false otherwise
     */
    public boolean purchaseAccessory(com.sushistream.ImageID id, int price) {
        if (coins >= price && !ownedAccessories.contains(id)) {
            coins -= price;
            ownedAccessories.add(id);
            return true;
        }
        return false;
    }

    /**
     * Toggles the equipped state of an owned accessory.
     * If the accessory is currently equipped, it will be unequipped, and vice versa.
     * Does nothing if the player does not own the given accessory.
     * @param id the ImageID of the accessory to toggle
     */
    public void toggleEquip(com.sushistream.ImageID id) {
        if (!ownedAccessories.contains(id)) return;
        if (equippedAccessory == id) {
            equippedAccessory = null;
        } else {
            equippedAccessory = id;
        }
    }

    /**
     * Returns the player's chosen avatar icon, or null if none is set.
     * @return the avatar icon ImageID, or null
     */
    public com.sushistream.ImageID getAvatarIcon() {
        return avatarIcon;
    }

    /**
     * Sets the player's avatar icon.
     * @param avatarIcon the ImageID to use as the avatar, or null to clear it
     */
    public void setAvatarIcon(com.sushistream.ImageID avatarIcon) {
        this.avatarIcon = avatarIcon;
    }
}
