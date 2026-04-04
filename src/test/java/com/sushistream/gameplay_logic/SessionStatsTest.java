package com.sushistream.gameplay_logic;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class SessionStatsTest {

    @Test
    public void testInitialValues() {
        SessionStats stats = new SessionStats();
        assertEquals(0, stats.getWordsTyped());
        assertEquals(0, stats.getLettersTotal());
        assertEquals(0, stats.getErrorCount());
        assertEquals(0.0, stats.getCurrentWPM(), 0.001);
        assertEquals(0.0, stats.getPeakWPM(), 0.001);
        assertEquals(0.0, stats.getAccuracy(), 0.001);
    }

    @Test
    public void testUpdateWordStats() {
        SessionStats stats = new SessionStats();
        stats.updateWordStats(2, 10);
        assertEquals(10, stats.getLettersTotal());
        assertEquals(2, stats.getErrorCount());

        stats.updateWordStats(1, 5);
        assertEquals(15, stats.getLettersTotal());
        assertEquals(3, stats.getErrorCount());
    }

    @Test
    public void testAddWordCount() {
        SessionStats stats = new SessionStats();
        stats.addWordCount();
        stats.addWordCount();
        assertEquals(2, stats.getWordsTyped());
    }

    @Test
    public void testSetWPM() {
        SessionStats stats = new SessionStats();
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
        SessionStats stats = new SessionStats();
        // 0 / 0 cases
        assertEquals(0.0, stats.getAccuracy(), 0.001);
        
        stats.updateWordStats(2, 10); // 2 errors, 10 total -> 1 - (2/10) = 0.8
        assertEquals(0.8, stats.getAccuracy(), 0.001);
    }

    @Test
    public void testSetLevelCleared() {
        SessionStats stats = new SessionStats();
        assertFalse(stats.getIsLevelCleared());
        stats.setLevelCleared(true);
        assertTrue(stats.getIsLevelCleared());
    }
}
