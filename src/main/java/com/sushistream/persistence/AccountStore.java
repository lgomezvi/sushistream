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

    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();

    private final Path path;
    private final Path leaderboardPath;

    public AccountStore() {
        this(Path.of("data", "accounts.json"), Path.of("data", "global-leaderboard.json"));
    }

    public AccountStore(Path path) {
        this(path, Path.of("data", "global-leaderboard.json"));
    }

    public AccountStore(Path path, Path leaderboardPath) {
        this.path = path;
        this.leaderboardPath = leaderboardPath;
    }

    public Path getPath() {
        return path;
    }

    public Path getLeaderboardPath() {
        return leaderboardPath;
    }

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

    private static class Root {
        List<PlayerRow> players;
        List<AdminRow> admins;
    }

    private static class LeaderboardRoot {
        List<GlobalScoreRow> globalHighScores;
    }

    private static class PlayerRow {
        String username;
        String password;
        Boolean musicEnabled;
        Boolean sfxEnabled;
        Long highScore;
        Long coins;
        Long totalWordsTyped;
        Double averageWPM;
        Double peakWPM;
        Double accuracy;
        Double averageErrorCount;
        Long totalTimePlayed;
        Long totalLettersTyped;
        Long totalErrorsTyped;
        Long gamesPlayed;
        Integer highestLevelUnlocked;
        Boolean easyUnlocked;
        Boolean mediumUnlocked;
        Boolean hardUnlocked;
        List<String> ownedAccessories;
        String equippedAccessory;
    }

    private static class AdminRow {
        String username;
        String password;
    }

    private static class GlobalScoreRow {
        String username;
        Long score;
    }
}
