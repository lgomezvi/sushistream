package com.sushistream.persistence;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.sushistream.accounts.Admin;
import com.sushistream.accounts.Player;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

/**
 * Loads and saves account data and global leaderboard data using JSON files on disk.
 * 
 * @author Laura Gomez
 */
public final class AccountStore {

    // Shared GSON instance configured with pretty-printing for human-readable output files:
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();

    // Path to the main accounts JSON file:
    private final Path path;
    // Path to the global leaderboard JSON file:
    private final Path leaderboardPath;

    /**
     * Constructs an AccountStore using the default file paths:
     * {@code data/accounts.json} for accounts and {@code data/global-leaderboard.json} for the leaderboard.
     */
    public AccountStore() {
        this(Path.of("data", "accounts.json"), Path.of("data", "global-leaderboard.json"));
    }

    /**
     * Constructs an AccountStore with a custom accounts file path and the default leaderboard path.
     * @param path the path to the accounts JSON file
     */
    public AccountStore(Path path) {
        this(path, Path.of("data", "global-leaderboard.json"));
    }

    /**
     * Constructs an AccountStore with custom paths for both the accounts and leaderboard JSON files.
     * @param path the path to the accounts JSON file
     * @param leaderboardPath the path to the global leaderboard JSON file
     */
    public AccountStore(Path path, Path leaderboardPath) {
        this.path = path;
        this.leaderboardPath = leaderboardPath;
    }

    /**
     * Returns the path to the accounts JSON file used by this store.
     * @return the accounts file path
     */
    public Path getPath() {
        return path;
    }

    /**
     * Returns the path to the global leaderboard JSON file used by this store.
     * @return the leaderboard file path
     */
    public Path getLeaderboardPath() {
        return leaderboardPath;
    }

    /**
     * Reads the accounts JSON file and the leaderboard JSON file from disk and returns
     * an in-memory {@link AccountData} object populated with all players, admins, and
     * global high-score entries. Returns an empty {@code AccountData} if the file does not exist.
     * @return the loaded account data
     * @throws IOException if an I/O error occurs while reading either file
     */
    public AccountData load() throws IOException {
        AccountData data = new AccountData();
        
        // Load accounts
        if (!Files.exists(path)) {
            return data;
        }
        String json = Files.readString(path, StandardCharsets.UTF_8);
        if (json.isBlank()) {
            return data;
        }
        Root root = GSON.fromJson(json, Root.class);
        if (root == null) {
            return data;
        }
        if (root.admins != null) {
            for (AdminRow row : root.admins) {
                if (row == null || row.username == null || row.username.isBlank()) {
                    continue;
                }
                String pass = row.password != null ? row.password : "";
                Admin admin = new Admin(row.username, pass);
                data.getAdmins().put(row.username, admin);
                data.getPlayers().put(row.username, admin);
            }
        }

        if (root.players != null) {
            for (PlayerRow row : root.players) {
                if (row == null || row.username == null || row.username.isBlank()) {
                    continue;
                }
                String pass = row.password != null ? row.password : "";
                Player player = data.getPlayers().get(row.username);
                if (player == null) {
                    player = new Player(row.username, pass);
                    data.getPlayers().put(row.username, player);
                } else {
                    player.updatePassword(pass);
                }
                boolean music = row.musicEnabled != null ? row.musicEnabled : true;
                boolean sfx = row.sfxEnabled != null ? row.sfxEnabled : true;
                player.applyAudioSettings(music, sfx);
                player.setHighScore(row.highScore != null ? row.highScore : 0);
                player.setCoins(row.coins != null ? row.coins : 5000);
                player.setTotalWordsTyped(row.totalWordsTyped != null ? row.totalWordsTyped : 0);
                player.setAverageWPM(row.averageWPM != null ? row.averageWPM : 0);
                player.setPeakWPM(row.peakWPM != null ? row.peakWPM : 0);
                player.setAccuracy(row.accuracy != null ? row.accuracy : 0);
                player.setAverageErrorCount(row.averageErrorCount != null ? row.averageErrorCount : 0);
                player.setTotalTimePlayed(row.totalTimePlayed != null ? row.totalTimePlayed : 0);
                player.setTotalLettersTyped(row.totalLettersTyped != null ? row.totalLettersTyped : 0);
                player.setTotalErrorsTyped(row.totalErrorsTyped != null ? row.totalErrorsTyped : 0);
                player.setGamesPlayed(row.gamesPlayed != null ? row.gamesPlayed : 0);
                boolean easy = row.easyUnlocked != null ? row.easyUnlocked : true;
                boolean medium = row.mediumUnlocked != null ? row.mediumUnlocked : false;
                boolean hard = row.hardUnlocked != null ? row.hardUnlocked : false;
                player.setEasyUnlocked(easy);
                player.setMediumUnlocked(medium);
                player.setHardUnlocked(hard);
                int highestFromFlags = hard ? 3 : (medium ? 2 : 1);
                player.setHighestLevelUnlocked(
                    row.highestLevelUnlocked != null ? row.highestLevelUnlocked : highestFromFlags
                );
                if (row.ownedAccessories != null) {
                    java.util.Set<com.sushistream.ImageID> owned = new java.util.HashSet<>();
                    for (String s : row.ownedAccessories) {
                        try {
                            owned.add(com.sushistream.ImageID.valueOf(s));
                        } catch (Exception ignored) {}
                    }
                    player.setOwnedAccessories(owned);
                }
                if (row.equippedAccessory != null) {
                    try {
                        player.setEquippedAccessory(com.sushistream.ImageID.valueOf(row.equippedAccessory));
                    } catch (Exception ignored) {}
                }
            }
        }
        
        // Load leaderboard
        if (Files.exists(leaderboardPath)) {
            String leaderboardJson = Files.readString(leaderboardPath, StandardCharsets.UTF_8);
            if (!leaderboardJson.isBlank()) {
                LeaderboardRoot leaderboardRoot = GSON.fromJson(leaderboardJson, LeaderboardRoot.class);
                if (leaderboardRoot != null && leaderboardRoot.globalHighScores != null) {
                    for (GlobalScoreRow row : leaderboardRoot.globalHighScores) {
                        if (row == null || row.username == null || row.username.isBlank() || row.score == null) {
                            continue;
                        }
                        data.getGlobalHighScores().add(
                            new GlobalHighScoreEntry(row.username, row.score)
                        );
                    }
                    data.normalizeGlobalHighScores();
                }
            }
        }
        
        return data;
    }

    /**
     * Persists all players, admins, and global high-score entries from the given
     * {@link AccountData} to the accounts JSON file and the leaderboard JSON file on disk.
     * Parent directories are created automatically if they do not exist.
     * @param data the account data to save; must not be null
     * @throws IllegalArgumentException if data is null
     * @throws IOException if an I/O error occurs while writing either file
     */
    public void save(AccountData data) throws IOException {
        if (data == null) {
            throw new IllegalArgumentException("data");
        }
        Path parent = path.getParent();
        if (parent != null) {
            Files.createDirectories(parent);
        }
        
        // Save accounts
        Root root = new Root();
        root.players = new ArrayList<>();
        root.admins = new ArrayList<>();
        for (Player player : data.getPlayers().values()) {
            PlayerRow row = new PlayerRow();
            row.username = player.getUsername();
            row.password = player.getPassword();
            row.musicEnabled = player.isMusicEnabled();
            row.sfxEnabled = player.isSfxEnabled();
            row.highScore = player.getHighScore();
            row.coins = player.getCoins();
            row.totalWordsTyped = player.getTotalWordsTyped();
            row.averageWPM = player.getAverageWPM();
            row.peakWPM = player.getPeakWPM();
            row.accuracy = player.getAccuracy();
            row.averageErrorCount = player.getAverageErrorCount();
            row.totalTimePlayed = player.getTotalTimePlayed();
            row.totalLettersTyped = player.getTotalLettersTyped();
            row.totalErrorsTyped = player.getTotalErrorsTyped();
            row.gamesPlayed = player.getGamesPlayed();
            row.highestLevelUnlocked = player.getHighestLevelUnlocked();
            row.easyUnlocked = player.isEasyUnlocked();
            row.mediumUnlocked = player.isMediumUnlocked();
            row.hardUnlocked = player.isHardUnlocked();
            row.ownedAccessories = new ArrayList<>();
            for (com.sushistream.ImageID id : player.getOwnedAccessories()) {
                row.ownedAccessories.add(id.name());
            }
            if (player.getEquippedAccessory() != null) {
                row.equippedAccessory = player.getEquippedAccessory().name();
            }
            root.players.add(row);
        }
        for (Admin admin : data.getAdmins().values()) {
            AdminRow row = new AdminRow();
            row.username = admin.getUsername();
            row.password = admin.getPassword();
            root.admins.add(row);
        }
        String json = GSON.toJson(root);
        Files.writeString(path, json, StandardCharsets.UTF_8);
        
        // Save leaderboard
        LeaderboardRoot leaderboardRoot = new LeaderboardRoot();
        leaderboardRoot.globalHighScores = new ArrayList<>();
        data.normalizeGlobalHighScores();
        for (GlobalHighScoreEntry entry : data.getGlobalHighScores()) {
            GlobalScoreRow row = new GlobalScoreRow();
            row.username = entry.getUsername();
            row.score = entry.getScore();
            leaderboardRoot.globalHighScores.add(row);
        }
        String leaderboardJson = GSON.toJson(leaderboardRoot);
        Path leaderboardParent = leaderboardPath.getParent();
        if (leaderboardParent != null) {
            Files.createDirectories(leaderboardParent);
        }
        Files.writeString(leaderboardPath, leaderboardJson, StandardCharsets.UTF_8);
    }

    /**
     * GSON deserialization root for the accounts JSON file.
     * Contains separate lists for player and admin rows.
     */
    private static class Root {
        List<PlayerRow> players; // all player account entries
        List<AdminRow> admins;   // all admin account entries
    }

    /**
     * GSON deserialization root for the global leaderboard JSON file.
     * Contains the ordered list of global high-score rows.
     */
    private static class LeaderboardRoot {
        List<GlobalScoreRow> globalHighScores; // ordered list of top scores, best first
    }

    /**
     * GSON-serializable representation of a single player's saved data.
     * All fields are nullable so that missing fields in the JSON file
     * can be detected and replaced with sensible defaults when loading.
     */
    private static class PlayerRow {
        String username;             // unique login name
        String password;             // stored password (plain text)
        Boolean musicEnabled;        // background music preference
        Boolean sfxEnabled;          // sound effects preference
        Long highScore;              // all-time best score
        Long coins;                  // in-game currency balance
        Long totalWordsTyped;        // cumulative correctly typed words
        Double averageWPM;           // rolling average words per minute
        Double peakWPM;              // highest WPM in a single session
        Double accuracy;             // correct-letter ratio [0.0, 1.0]
        Double averageErrorCount;    // average errors per session
        Long totalTimePlayed;        // total gameplay time in milliseconds
        Long totalLettersTyped;      // total key presses
        Long totalErrorsTyped;       // total incorrect key presses
        Long gamesPlayed;            // total completed sessions
        Integer highestLevelUnlocked; // highest difficulty index unlocked (1–3)
        Boolean easyUnlocked;        // whether Easy level is accessible
        Boolean mediumUnlocked;      // whether Medium level is accessible
        Boolean hardUnlocked;        // whether Hard level is accessible
        List<String> ownedAccessories; // ImageID names of purchased accessories
        String equippedAccessory;    // ImageID name of the currently equipped accessory
    }

    /**
     * GSON-serializable representation of a single admin account.
     * Only stores credentials; admin privileges are determined by presence in the admins list.
     */
    private static class AdminRow {
        String username; // unique login name
        String password; // stored password (plain text)
    }

    /**
     * GSON-serializable representation of a single global leaderboard entry.
     * Maps a username to their best recorded score.
     */
    private static class GlobalScoreRow {
        String username; // player username
        Long score;      // best score recorded for this player
    }
}
