package com.sushistream.gameplay_logic;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

public class SessionStatsTest {
    SessionStats stats;

    @BeforeEach
    public void setUp() {
        stats = new SessionStats();
    }

    @Test
    public void testInitialValues() {
        assertEquals(0, stats.getWordsTyped());
        assertEquals(0, stats.getLettersTotal());
        assertEquals(0, stats.getErrorCount());
        assertEquals(0.0, stats.getCurrentWPM(), 0.001);
        assertEquals(0.0, stats.getPeakWPM(), 0.001);
        assertEquals(0, stats.getTimePlayed());
        assertEquals(0.0, stats.getAccuracy(), 0.001);
        assertFalse(stats.getIsLevelCleared());
    }

    @Test
    public void testUpdateWordStats() {
        stats.updateWordStats(2, 10);
        assertEquals(10, stats.getLettersTotal());
        assertEquals(2, stats.getErrorCount());

        stats.updateWordStats(1, 5);
        assertEquals(15, stats.getLettersTotal());
        assertEquals(3, stats.getErrorCount());
    }

    @Test
    public void testAddWordCount() {
        stats.addWordCount();
        stats.addWordCount();
        assertEquals(2, stats.getWordsTyped());
    }

    @Test
    public void testSetWPM() {
        stats.setWPM(50);
        assertEquals(50, stats.getCurrentWPM());
        assertEquals(50, stats.getPeakWPM());
        
        stats.setWPM(30);
        assertEquals(30, stats.getCurrentWPM());
        assertEquals(50, stats.getPeakWPM()); // Peak should not decrease
        
        stats.setWPM(80);
        assertEquals(80, stats.getCurrentWPM());
        assertEquals(80, stats.getPeakWPM()); // Peak should increase
    }

    @Test
    public void testAccuracyCalculation() {
        // 0 / 0 cases
        assertEquals(0.0, stats.getAccuracy(), 0.001);
        
        stats.updateWordStats(2, 10); // 2 errors, 10 total -> 1 - (2/10) = 0.8
        assertEquals(0.8, stats.getAccuracy(), 0.001);
    }

    @Test
    public void testSetTimePlayed() {
        stats.setTimePlayed(160000);
        assertEquals(160000, stats.getTimePlayed());
    }

    @Test
    public void testSetLevelCleared() {
        assertFalse(stats.getIsLevelCleared());
        stats.setLevelCleared(true);
        assertTrue(stats.getIsLevelCleared());
    }
}
