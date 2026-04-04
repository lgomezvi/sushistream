package com.sushistream.accounts;

import com.sushistream.ImageID;
import com.sushistream.gameplay_logic.SessionStats;
import com.sushistream.gameplay_logic.LevelID;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PlayerTest {

    @Test
    public void testResetStatisticsPreservesLevel() {
        Player player = new Player("test", "pass");
        player.setHighScore(5000);
        player.setHardUnlocked(true);
        player.setHighestLevelUnlocked(3);

        player.resetStats();

        assertEquals(0, player.getHighScore());
        assertEquals(0, player.getTotalTimePlayed());
        
        // Progress should be preserved
        assertTrue(player.isHardUnlocked());
        assertEquals(3, player.getHighestLevelUnlocked());
    }

    @Test
    public void testPurchaseAndEquip() {
        Player player = new Player("test", "pass");
        player.setCoins(2000);

        // Purchase costs 1500
        assertTrue(player.purchaseAccessory(ImageID.MONOCLE_2, 1500));
        assertEquals(500, player.getCoins());

        // Insufficient funds (cost 1000, only 500 left)
        assertFalse(player.purchaseAccessory(ImageID.CROWN_2, 1000));
        assertEquals(500, player.getCoins());
        
        // Duplicate purchase fails
        assertFalse(player.purchaseAccessory(ImageID.MONOCLE_2, 100));

        // Equip testing
        player.toggleEquip(ImageID.MONOCLE_2);
        assertEquals(ImageID.MONOCLE_2, player.getEquippedAccessory());

        // Un-equip
        player.toggleEquip(ImageID.MONOCLE_2);
        assertNull(player.getEquippedAccessory());

        // Cannot equip unowned item
        player.toggleEquip(ImageID.CROWN_2);
        assertNull(player.getEquippedAccessory());
    }

    @Test
    public void testAddGameScoreUpdatesCoins() {
        Player player = new Player("test", "pass");
        player.setCoins(100);
        
        // Score converts to coins (e.g., 5000 / 100 = 50 coins)
        player.addGameScore(5000);
        assertEquals(150, player.getCoins());
        assertEquals(5000, player.getHighScore());
    }
}
