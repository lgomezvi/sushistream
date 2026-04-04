package com.sushistream.persistence;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class AccountDataTest {

    @Test
    public void testLeaderboardSortingAndLogic() {
        AccountData data = new AccountData();

        data.addGlobalHighScore("alice", 100);
        data.addGlobalHighScore("bob", 300);
        data.addGlobalHighScore("charlie", 200);

        // Should be sorted bob -> charlie -> alice
        assertEquals("bob", data.getGlobalHighScores().get(0).getUsername());
        assertEquals(300, data.getGlobalHighScores().get(0).getScore());
        assertEquals("charlie", data.getGlobalHighScores().get(1).getUsername());
        assertEquals("alice", data.getGlobalHighScores().get(2).getUsername());

        // Alice beats bob
        data.addGlobalHighScore("alice", 500);
        assertEquals("alice", data.getGlobalHighScores().get(0).getUsername());
        assertEquals(500, data.getGlobalHighScores().get(0).getScore());
        
        // Confirm it doesn't duplicate alice
        assertEquals(3, data.getGlobalHighScores().size());
    }

    @Test
    public void testLeaderboardLimits() {
        AccountData data = new AccountData();
        for (int i = 0; i < 30; i++) {
            data.addGlobalHighScore("user" + i, i * 10);
        }
        
        // Leaderboard should cap at 25
        assertEquals(25, data.getGlobalHighScores().size());
        
        // user29 should be first (score 290)
        assertEquals("user29", data.getGlobalHighScores().get(0).getUsername());
    }
}
