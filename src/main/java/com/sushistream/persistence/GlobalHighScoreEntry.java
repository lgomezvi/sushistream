package com.sushistream.persistence;

/**
 * Immutable leaderboard entry containing a username and the user's best score.
 * 
 * @author Sarina Cheng
 */
public class GlobalHighScoreEntry {
    private final String username;
    private final long score;

    /**
     * Constructor for a global high score entry,
     * 
     * @param username username of the entry
     * @param score score earned
     */
    public GlobalHighScoreEntry(String username, long score) {
        this.username = username;
        this.score = score;
    }

    /**
     * Getter for the username of the entry.
     * 
     * @return username of the entry
     */
    public String getUsername() {
        return username;
    }

    /**
     * Getter for the score of the entry.
     * 
     * @return score of the entry
     */
    public long getScore() {
        return score;
    }
}
