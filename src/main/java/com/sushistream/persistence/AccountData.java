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
 */
public final class AccountData {

    private final Map<String, Player> players = new ConcurrentHashMap<>();
    private final Map<String, Admin> admins = new ConcurrentHashMap<>();
    private final List<GlobalHighScoreEntry> globalHighScores = new ArrayList<>();

    public Map<String, Player> getPlayers() {
        return players;
    }

    public Map<String, Admin> getAdmins() {
        return admins;
    }

    public List<GlobalHighScoreEntry> getGlobalHighScores() {
        return globalHighScores;
    }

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

    public void clearGlobalHighScores() {
        globalHighScores.clear();
    }

    public void removeGlobalHighScore(String username) {
        if (username == null || username.isBlank()) {
            return;
        }
        String name = username.trim();
        globalHighScores.removeIf(entry -> entry != null && name.equals(entry.getUsername()));
    }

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
