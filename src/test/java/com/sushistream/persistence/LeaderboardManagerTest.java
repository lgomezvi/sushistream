package com.sushistream.persistence;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class LeaderboardManagerTest {

    private LeaderboardManager leaderboardManager;
    private final String TEMP_LEADERBOARD_FILE = "test_leaderboard.json";

    @BeforeEach
    void setUp() {
        // We supply an alternate file path for tests to avoid corrupting real user data
        leaderboardManager = new LeaderboardManager(TEMP_LEADERBOARD_FILE);
    }

    @AfterEach
    void tearDown() throws IOException {
        // Clean up temp file
        Files.deleteIfExists(Path.of(TEMP_LEADERBOARD_FILE));
    }

    @Test
    void testResetGlobalLeaderboardCreatesEmptyState() throws IOException {
        // 1. Manually write some fake "old" data to the file
        Files.writeString(Path.of(TEMP_LEADERBOARD_FILE), "[{\"username\":\"cheater\",\"score\":999999}]");

        // 2. Trigger the Admin Reset
        leaderboardManager.resetGlobalLeaderboard();

        // 3. Verify it is an empty array per rubric
        String fileContent = Files.readString(Path.of(TEMP_LEADERBOARD_FILE));
        assertEquals("[]", fileContent.trim(), "Leaderboard file should be completely empty (an empty JSON array).");

        // Also verify the in-memory state reflects this
        assertTrue(leaderboardManager.getTopScores().isEmpty(), "In-memory leaderboard cache should be empty after a reset.");
    }

    @Test
    void testSortLeaderboardIsDescending() {
        // Inject unordered scores into the manager
        // We assume LeaderboardEntry is a simple POJO or Map used in your actual implementation
        leaderboardManager.addScore("PlayerC", 500); // Lowest
        leaderboardManager.addScore("PlayerA", 2000); // Highest
        leaderboardManager.addScore("PlayerB", 1000); // Middle

        // Execute sort (or assert it sorts automatically on insertion/retrieval)
        List<LeaderboardEntry> sortedList = leaderboardManager.getTopScores();

        // Validate List Constraints
        assertEquals(3, sortedList.size(), "All added scores must be present.");
        assertEquals("PlayerA", sortedList.get(0).getUsername(), "1st place must have the highest score.");
        assertEquals(2000, sortedList.get(0).getScore());
        
        assertEquals("PlayerB", sortedList.get(1).getUsername(), "2nd place score mismatch.");
        assertEquals(1000, sortedList.get(1).getScore());

        assertEquals("PlayerC", sortedList.get(2).getUsername(), "3rd place must have the lowest score.");
        assertEquals(500, sortedList.get(2).getScore());
    }
}
