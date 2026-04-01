package com.sushistream.game;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import com.sushistream.ImageID;
import com.sushistream.accounts.Player;

public class ShopServiceTest {

    private ShopService shopService;
    private Player testPlayer;

    @BeforeEach
    void setUp() {
        // Stub: service that manages shop purchases
        shopService = new ShopService();
        // Since we know Player.java exists and accepts username/password
        testPlayer = new Player("ShopTestUser", "password");
    }

    @Test
    void testPurchaseBlockedWhenInsufficientCoins() {
        // Player starts with 5000 points by default in your codebase, set to 500 for test
        testPlayer.setPoints(500); 
        
        int itemPrice = 1000;
        ImageID item = ImageID.BOW_YELLOW_2;

        boolean success = shopService.purchaseItem(testPlayer, item, itemPrice);

        assertFalse(success, "Purchase should be blocked if points are less than price.");
        assertFalse(testPlayer.getOwnedAccessories().contains(item), "Item should not be added to inventory.");
        assertEquals(500, testPlayer.getPoints(), "Points should not be deducted upon failed purchase.");
    }

    @Test
    void testPurchaseSucceedsWithSufficientCoins() {
        testPlayer.setPoints(2000); 
        
        int itemPrice = 1200;
        ImageID item = ImageID.TOP_HAT_2;

        boolean success = shopService.purchaseItem(testPlayer, item, itemPrice);

        assertTrue(success, "Purchase should succeed since 2000 > 1200.");
        assertTrue(testPlayer.getOwnedAccessories().contains(item), "Item MUST be added to player's ownedAccessories array.");
        assertEquals(800, testPlayer.getPoints(), "1200 points MUST be deducted from the player's total. (2000 - 1200 = 800)");
    }

    @Test
    void testEquipItemReplacesPreviouslyEquippedItem() {
        // The player must own the items before equipping them per rules
        testPlayer.getOwnedAccessories().add(ImageID.CROWN_2);
        testPlayer.getOwnedAccessories().add(ImageID.MONOCLE_2);

        // Equip first item
        shopService.equipItem(testPlayer, ImageID.CROWN_2);
        assertEquals(ImageID.CROWN_2, testPlayer.getEquippedAccessory(), "Crown should be equipped.");

        // Equip second (conflicting item)
        shopService.equipItem(testPlayer, ImageID.MONOCLE_2);
        
        assertEquals(ImageID.MONOCLE_2, testPlayer.getEquippedAccessory(), "Monocle should replace the Crown.");
        assertNotEquals(ImageID.CROWN_2, testPlayer.getEquippedAccessory(), "Crown should no longer be equipped.");
    }

    @Test
    void testCannotEquipUnownedItem() {
        // Player does NOT own the item
        assertFalse(testPlayer.getOwnedAccessories().contains(ImageID.BOW_YELLOW_2));

        // Attempt to equip
        shopService.equipItem(testPlayer, ImageID.BOW_YELLOW_2);

        // Should be rejected
        assertNull(testPlayer.getEquippedAccessory(), "Equipped accessory should remain null if trying to equip an unowned item.");
    }
}
