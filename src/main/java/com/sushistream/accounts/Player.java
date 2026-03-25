package com.sushistream.accounts;

public class Player extends Account {
    private final Object stats;
    private final Object progress;
    private final Object inventory;
    private boolean musicEnabled = true;
    private boolean sfxEnabled = true;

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
}
