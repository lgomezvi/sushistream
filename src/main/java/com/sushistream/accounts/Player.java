package com.sushistream.accounts;

import com.sushistream.gameplay_logic.LevelID;
import com.sushistream.gameplay_logic.SessionStats;

/**
 * Player account that tracks gameplay progress, statistics, inventory, and settings.
 * Instances are persisted to the main account save file.
 * @author Laura Gomez
 */
public class Player extends Account {
    private final Object stats;
    private final Object progress;
    private final Object inventory;
    private boolean musicEnabled = true;
    private boolean sfxEnabled = true;
    private String fontScale = "NORMAL";

    private long highScore = 0;
    private long coins = 0;
    private long totalWordsTyped = 0;
    private double averageWPM = 0;
    private double peakWPM = 0;
    private double accuracy = 0;
    private double averageErrorCount = 0;
    private long totalTimePlayed = 0;
    private long totalLettersTyped = 0;
    private long totalErrorsTyped = 0;
    private long gamesPlayed = 0;
    private int highestLevelUnlocked = 1;
    private boolean easyUnlocked = true;
    private boolean mediumUnlocked = false;
    private boolean hardUnlocked = false;
    private java.util.Set<com.sushistream.ImageID> ownedAccessories = new java.util.HashSet<>();
    private com.sushistream.ImageID equippedAccessory = null;
    private com.sushistream.ImageID avatarIcon = null;

    public Player(String username, String password) {
        super(username, password);
        this.stats = new Object();
        this.progress = new Object();
        this.inventory = new Object();
    }

    public Object getStats() {
        return stats;
    }

    public Object getProgress() {
        return progress;
    }

    public Object getInventory() {
        return inventory;
    }

    public boolean isMusicEnabled() {
        return musicEnabled;
    }

    public boolean isSfxEnabled() {
        return sfxEnabled;
    }

    public void toggleAudio() {
        musicEnabled = !musicEnabled;
        sfxEnabled = !sfxEnabled;
    }

    public boolean isEasyUnlocked() {
        return easyUnlocked;
    }

    public void setEasyUnlocked(boolean easyUnlocked) {
        this.easyUnlocked = easyUnlocked;
        if (easyUnlocked) {
            highestLevelUnlocked = Math.max(highestLevelUnlocked, 1);
        }
    }

    public boolean isMediumUnlocked() {
        return mediumUnlocked;
    }

    public void setMediumUnlocked(boolean mediumUnlocked) {
        this.mediumUnlocked = mediumUnlocked;
        if (mediumUnlocked) {
            highestLevelUnlocked = Math.max(highestLevelUnlocked, 2);
        }
    }

    public boolean isHardUnlocked() {
        return hardUnlocked;
    }

    public void setHardUnlocked(boolean hardUnlocked) {
        this.hardUnlocked = hardUnlocked;
        if (hardUnlocked) {
            highestLevelUnlocked = Math.max(highestLevelUnlocked, 3);
        }
    }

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

    public void updatePassword(String newPassword) {
        setPassword(newPassword);
    }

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

    public long getHighScore() {
        return highScore;
    }

    public void setHighScore(long highScore) {
        this.highScore = highScore;
    }

    public long getCoins() {
        return coins;
    }

    public void setCoins(long coins) {
        this.coins = coins;
    }

    public void addGameScore(long sessionScore) {
        this.coins += (sessionScore / 100);
        if (sessionScore > this.highScore) {
            this.highScore = sessionScore;
        }
    }

    public long getTotalWordsTyped() {
        return totalWordsTyped;
    }

    public void setTotalWordsTyped(long totalWordsTyped) {
        this.totalWordsTyped = Math.max(0, totalWordsTyped);
    }

    public double getAverageWPM() {
        return averageWPM;
    }

    public void setAverageWPM(double averageWPM) {
        this.averageWPM = Math.max(0, averageWPM);
    }

    public double getPeakWPM() {
        return peakWPM;
    }

    public void setPeakWPM(double peakWPM) {
        this.peakWPM = Math.max(0, peakWPM);
    }

    public double getAccuracy() {
        return accuracy;
    }

    public void setAccuracy(double accuracy) {
        this.accuracy = Math.max(0, Math.min(1, accuracy));
    }

    public double getAverageErrorCount() {
        return averageErrorCount;
    }

    public void setAverageErrorCount(double averageErrorCount) {
        this.averageErrorCount = Math.max(0, averageErrorCount);
    }

    public long getTotalTimePlayed() {
        return totalTimePlayed;
    }

    public void setTotalTimePlayed(long totalTimePlayed) {
        this.totalTimePlayed = Math.max(0, totalTimePlayed);
    }

    public long getTotalLettersTyped() {
        return totalLettersTyped;
    }

    public void setTotalLettersTyped(long totalLettersTyped) {
        this.totalLettersTyped = Math.max(0, totalLettersTyped);
    }

    public long getTotalErrorsTyped() {
        return totalErrorsTyped;
    }

    public void setTotalErrorsTyped(long totalErrorsTyped) {
        this.totalErrorsTyped = Math.max(0, totalErrorsTyped);
    }

    public long getGamesPlayed() {
        return gamesPlayed;
    }

    public void setGamesPlayed(long gamesPlayed) {
        this.gamesPlayed = Math.max(0, gamesPlayed);
    }

    public int getHighestLevelUnlocked() {
        if (hardUnlocked) highestLevelUnlocked = Math.max(highestLevelUnlocked, 3);
        else if (mediumUnlocked) highestLevelUnlocked = Math.max(highestLevelUnlocked, 2);
        else if (easyUnlocked) highestLevelUnlocked = Math.max(highestLevelUnlocked, 1);
        return highestLevelUnlocked;
    }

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

    public java.util.Set<com.sushistream.ImageID> getOwnedAccessories() {
        return ownedAccessories;
    }

    public void setOwnedAccessories(java.util.Set<com.sushistream.ImageID> ownedAccessories) {
        this.ownedAccessories = ownedAccessories;
    }

    public com.sushistream.ImageID getEquippedAccessory() {
        return equippedAccessory;
    }

    public void setEquippedAccessory(com.sushistream.ImageID equippedAccessory) {
        this.equippedAccessory = equippedAccessory;
    }

    public boolean purchaseAccessory(com.sushistream.ImageID id, int price) {
        if (coins >= price && !ownedAccessories.contains(id)) {
            coins -= price;
            ownedAccessories.add(id);
            return true;
        }
        return false;
    }

    public void toggleEquip(com.sushistream.ImageID id) {
        if (!ownedAccessories.contains(id)) return;
        if (equippedAccessory == id) {
            equippedAccessory = null;
        } else {
            equippedAccessory = id;
        }
    }

    public com.sushistream.ImageID getAvatarIcon() {
        return avatarIcon;
    }

    public void setAvatarIcon(com.sushistream.ImageID avatarIcon) {
        this.avatarIcon = avatarIcon;
    }
}
