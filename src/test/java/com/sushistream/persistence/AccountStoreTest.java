package com.sushistream.persistence;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import java.io.IOException;
import java.nio.file.Path;
import static org.junit.jupiter.api.Assertions.*;

public class AccountStoreTest {

    @TempDir
    Path tempDir;

    @Test
    public void testMissingSaveFileReturnsDefaults() throws IOException {
        Path missingAcc = tempDir.resolve("missing_acc.json");
        Path missingLeaderboard = tempDir.resolve("missing_lb.json");

        AccountStore store = new AccountStore(missingAcc, missingLeaderboard);
        AccountData data = store.load();

        assertNotNull(data);
        assertTrue(data.getPlayers().isEmpty());
        assertTrue(data.getGlobalHighScores().isEmpty());
    }

    @Test
    public void testSaveAndLoad() throws IOException {
        Path accFile = tempDir.resolve("test_acc.json");
        Path lbFile = tempDir.resolve("test_lb.json");

        AccountStore store = new AccountStore(accFile, lbFile);
        AccountData data = new AccountData();
        data.getPlayers().put("tester", new com.sushistream.accounts.Player("tester", "pass123"));
        data.addGlobalHighScore("tester", 15000);

        // Write
        store.save(data);

        // Read back
        AccountStore store2 = new AccountStore(accFile, lbFile);
        AccountData loadedData = store2.load();

        assertTrue(loadedData.getPlayers().containsKey("tester"));
        assertEquals("pass123", loadedData.getPlayers().get("tester").getPassword());
        
        assertEquals(1, loadedData.getGlobalHighScores().size());
        assertEquals("tester", loadedData.getGlobalHighScores().get(0).getUsername());
        assertEquals(15000, loadedData.getGlobalHighScores().get(0).getScore());
    }
}
