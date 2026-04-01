package com.sushistream.game;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

public class ConveyorBeltTest {

    private ConveyorBeltService beltService;

    @BeforeEach
    void setUp() {
        beltService = new ConveyorBeltService();
    }

    @Test
    void testLevel1TimingParameters() {
        // Level 1: Tcross = 12.0s, Interval = 4.0s
        assertEquals(12.0, beltService.getTCrossForLevel(1), 0.01, "Level 1 Tcross must be 12.0s.");
        assertEquals(4.0, beltService.getSpawnIntervalForLevel(1), 0.01, "Level 1 Spawn Interval must be 4.0s.");
    }

    @Test
    void testLevel2TimingParameters() {
        // Level 2: Tcross = 8.0s, Interval = 2.0s
        assertEquals(8.0, beltService.getTCrossForLevel(2), 0.01, "Level 2 Tcross must be 8.0s.");
        assertEquals(2.0, beltService.getSpawnIntervalForLevel(2), 0.01, "Level 2 Spawn Interval must be 2.0s.");
    }

    @Test
    void testLevel3TimingParameters() {
        // Level 3: Tcross = 6.0s, Interval = 1.2s
        assertEquals(6.0, beltService.getTCrossForLevel(3), 0.01, "Level 3 Tcross must be 6.0s.");
        assertEquals(1.2, beltService.getSpawnIntervalForLevel(3), 0.01, "Level 3 Spawn Interval must be 1.2s.");
    }

    @Test
    void testBeltVelocityCalculation() {
        double screenWidth = 1080.0;
        double tCross = 12.0;

        // Velocity = Screen Width / Tcross
        double expectedVelocity = 1080.0 / 12.0; 
        assertEquals(expectedVelocity, beltService.calculateBeltVelocity(screenWidth, tCross), 0.01, "Belt velocity must calculate to ScreenWidth / Tcross.");
    }

    @Test
    void testActiveWordQueueOrdering() {
        beltService.spawnPlate("apple");
        beltService.spawnPlate("banana");
        beltService.spawnPlate("cherry");

        List<String> queue = beltService.getActivePlateQueue();
        
        assertEquals(3, queue.size(), "Queue should contain exactly 3 spawned plates.");
        assertEquals("apple", queue.get(0), "First spawned plate should be at the head of the queue.");
        assertEquals("cherry", queue.get(2), "Last spawned plate should be at the tail of the queue.");
    }

    @Test
    void testActivePlateDesignationAndShifting() {
        beltService.spawnPlate("apple"); // Drop zone (furthest left)
        beltService.spawnPlate("banana");

        // First plate is active
        assertEquals("apple", beltService.getActivePlateTag(), "The plate furthest to the left (first in queue) must be the Active Plate.");
        assertTrue(beltService.isActivePlate("apple"), "Only keystrokes targeting 'apple' should be accepted visually.");
        assertFalse(beltService.isActivePlate("banana"), "Banana is not the active plate yet.");

        // Complete the active plate (Eat sushi or Food Waste)
        beltService.completeActivePlate();

        // Shift should occur automatically
        assertEquals("banana", beltService.getActivePlateTag(), "The next plate in the queue must immediately become the new Active Plate.");
        assertNull(beltService.getActivePlateTag("apple"), "Apple should no longer exist in the active queue.");
    }
}
