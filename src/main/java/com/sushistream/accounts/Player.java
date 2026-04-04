package com.sushistream.accounts;

public class Player extends Account {
    private final Object stats;
    private final Object progress;
    private final Object inventory;
    private boolean musicEnabled = true;
    private boolean sfxEnabled = true;

    private long highScore = 0;
    private long coins = 5000;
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
    }

    public boolean isMediumUnlocked() {
        return mediumUnlocked;
    }

    public void setMediumUnlocked(boolean mediumUnlocked) {
        this.mediumUnlocked = mediumUnlocked;
    }

    public boolean isHardUnlocked() {
        return hardUnlocked;
    }

    public void setHardUnlocked(boolean hardUnlocked) {
        this.hardUnlocked = hardUnlocked;
    }

    public void applyAudioSettings(boolean musicEnabled, boolean sfxEnabled) {
        this.musicEnabled = musicEnabled;
        this.sfxEnabled = sfxEnabled;
    }

    public void updatePassword(String newPassword) {
        setPassword(newPassword);
    }

    public void resetStats() {
        // stats class will be wired once implemented.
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
