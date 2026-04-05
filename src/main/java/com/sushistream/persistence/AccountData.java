package com.sushistream.persistence;

import com.sushistream.accounts.Admin;
import com.sushistream.accounts.Player;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * In-memory account repository containing players, admins, and leaderboard entries.
 * 
 * @author Laura Gomez, Sarina Cheng
 * AID Statement: Artificial Intelligence Tool: Google Gemini; Writing - Review & Editing: used to help draft and revise class documentation/comments, with the final wording reviewed and edited by the authors.
 */
public final class AccountData {

    // Map of all player accounts, keyed by username:
    private final Map<String, Player> players = new ConcurrentHashMap<>();
    // Map of all admin accounts, keyed by username:
    private final Map<String, Admin> admins = new ConcurrentHashMap<>();
    // List of global high-score entries (kept sorted and capped at 25):
    private final List<GlobalHighScoreEntry> globalHighScores = new ArrayList<>();

    /**
     * Returns the map of all player accounts keyed by username.
     * @return the mutable player map
     */
    public Map<String, Player> getPlayers() {
        return players;
    }

    /**
     * Returns the map of all admin accounts keyed by username.
     * @return the mutable admin map
     */
    public Map<String, Admin> getAdmins() {
        return admins;
    }

    /**
     * Returns the list of global high-score entries, sorted descending by score.
     * @return the mutable list of high-score entries
     */
    public List<GlobalHighScoreEntry> getGlobalHighScores() {
        return globalHighScores;
    }

    /**
     * Adds or updates a global high-score entry for the given username.
     * If an entry already exists for that user, it is replaced only if the new score is higher.
     * The list is re-sorted and trimmed to the top 25 entries after every update.
     * @param username the username to record; null or blank values default to "unknown"
     * @param score the score to record
     */
    public void addGlobalHighScore(String username, long score) {
        String name = username == null || username.isBlank() ? "unknown" : username.trim();

        for (int i = 0; i < globalHighScores.size(); i++) {
            GlobalHighScoreEntry entry = globalHighScores.get(i);
            if (entry.getUsername().equals(name)) {
                if (score > entry.getScore()) {
                    globalHighScores.set(i, new GlobalHighScoreEntry(name, score));
                }
                normalizeGlobalHighScores();
                return;
            }
        }

        globalHighScores.add(new GlobalHighScoreEntry(name, score));
        normalizeGlobalHighScores();
    }

    /**
     * Removes all entries from the global high-score list.
     */
    public void clearGlobalHighScores() {
        globalHighScores.clear();
    }

    /**
     * Removes the global high-score entry for the given username, if one exists.
     * Does nothing if the username is null or blank.
     * @param username the username whose entry should be removed
     */
    public void removeGlobalHighScore(String username) {
        if (username == null || username.isBlank()) {
            return;
        }
        String name = username.trim();
        globalHighScores.removeIf(entry -> entry != null && name.equals(entry.getUsername()));
    }

    /**
     * Deduplicates the global high-score list by keeping only the best score per user,
     * then sorts the list in descending order by score (ties broken alphabetically by username)
     * and trims it to a maximum of 25 entries.
     */

    public void normalizeGlobalHighScores() {
        Map<String, Long> bestScorePerUser = new HashMap<>();
        for (GlobalHighScoreEntry entry : globalHighScores) {
            if (entry == null || entry.getUsername() == null || entry.getUsername().isBlank()) {
                continue;
            }
            String name = entry.getUsername().trim();
            bestScorePerUser.merge(name, entry.getScore(), Math::max);
        }

        globalHighScores.clear();
        for (Map.Entry<String, Long> entry : bestScorePerUser.entrySet()) {
            globalHighScores.add(new GlobalHighScoreEntry(entry.getKey(), entry.getValue()));
        }

        globalHighScores.sort(
            Comparator.comparingLong(GlobalHighScoreEntry::getScore)
                .reversed()
                .thenComparing(GlobalHighScoreEntry::getUsername, String.CASE_INSENSITIVE_ORDER)
        );

        if (globalHighScores.size() > 25) {
            globalHighScores.subList(25, globalHighScores.size()).clear();
        }
    }
}
