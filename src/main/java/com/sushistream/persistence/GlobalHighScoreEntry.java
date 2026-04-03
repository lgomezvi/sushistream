package com.sushistream.persistence;

public class GlobalHighScoreEntry {
    private final String username;
    private final long score;

    public GlobalHighScoreEntry(String username, long score) {
        this.username = username;
        this.score = score;
    }

    public String getUsername() {
        return username;
    }

    public long getScore() {
        return score;
    }
}
