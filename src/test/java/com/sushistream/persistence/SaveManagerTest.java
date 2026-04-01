package com.sushistream.persistence;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import com.sushistream.accounts.Player;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class SaveManagerTest {

    private final String TEMP_SAVE_FILE = "test_accounts.json";
    private SaveManager saveManager;

    @BeforeEach
    void setUp() {
        // Use local dummy file to prevent polluting global system saves
        saveManager = new SaveManager(TEMP_SAVE_FILE);
    }

    @AfterEach
    void tearDown() throws IOException {
        // Purge dummy file immediately after every test
        Files.deleteIfExists(Path.of(TEMP_SAVE_FILE));
    }

    @Test
    void testSerializationRoundTrip() {
        // 1. Arrange baseline player
        Player devPlayer = new Player("SerializationTest", "pass123");
        devPlayer.setPoints(10000);
        devPlayer.setHighestLevelUnlocked(3);

        AccountData testData = new AccountData();
        testData.getPlayers().put("SerializationTest", devPlayer);

        // 2. Act (Save -> Reload)
        assertDoesNotThrow(() -> saveManager.serializeData(testData), "Saving to disk should not throw IO exceptions under normal permission setups.");
        
        AccountData loadedData = saveManager.deserializeData();

        // 3. Assert properties round-tripped fully
        assertNotNull(loadedData, "Loaded data structure must not be null.");
        Player loadedPlayer = loadedData.getPlayers().get("SerializationTest");
        
        assertNotNull(loadedPlayer, "The specific player object must be found in the loaded JSON tree.");
        assertEquals(10000, loadedPlayer.getPoints(), "Points data was corrupted or lost during JSON translation.");
        assertEquals(3, loadedPlayer.getHighestLevelUnlocked(), "Highest unlocked level was corrupted or lost during JSON translation.");
    }

    @Test
    void testMissingSaveFileGracefulFallback() throws IOException {
        // Ensure file does absolutely not exist
        Files.deleteIfExists(Path.of(TEMP_SAVE_FILE));

        // Let the wrapper load. It MUST NOT throw FileNotFoundExceptions that crash the UI.
        AccountData fallbackData = saveManager.loadSafely();

        assertNotNull(fallbackData, "The fallback load should return an empty initialized AccountData object, NOT null.");
        assertTrue(fallbackData.getPlayers().isEmpty(), "Fallback AccountData map should contain 0 players natively.");
    }

    @Test
    void testResumeDefaultsPopulateCorrectly() {
        // Emulating a "brand new player" instantiation via CreateNewAccount controls
        Player freshInstall = saveManager.generateDefaultPlayer("Newbie");

        assertNotNull(freshInstall, "Generation should succeed.");
        assertEquals(0L, freshInstall.getPoints(), "A brand new player must start with zero points/currency per specs.");
        // We assume 1 is the default level
        assertEquals(1, freshInstall.getHighestLevelUnlocked(), "A brand new player must start on Level 1.");
        
        assertEquals(0.0, freshInstall.getAverageWPM(), "Stats must be zeroed explicitly.");
        assertTrue(freshInstall.isMusicEnabled(), "Settings must auto-resume to toggled ON.");
        assertTrue(freshInstall.isSfxEnabled(), "Settings must auto-resume to toggled ON.");
    }
}
