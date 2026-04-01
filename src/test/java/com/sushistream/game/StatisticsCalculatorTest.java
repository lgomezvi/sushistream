package com.sushistream.game;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class StatisticsCalculatorTest {

    private StatisticsCalculator calculator;

    @BeforeEach
    void setUp() {
        calculator = new StatisticsCalculator();
    }

    @Test
    void testAverageWPM() {
        int words = 45;
        double minutes = 1.5;
        
        double wpm = calculator.calculateAverageWPM(words, minutes);
        assertEquals(30.0, wpm, 0.01, "45 words in 1.5 minutes should be 30 WPM.");
    }

    @Test
    void testAverageWPMZeroTime() {
        int words = 45;
        double minutes = 0.0;
        
        double wpm = calculator.calculateAverageWPM(words, minutes);
        assertEquals(0.0, wpm, 0.01, "WPM should be 0 if time is 0 to avoid division by zero.");
    }

    @Test
    void testAccuracyNormal() {
        int totalKeystrokes = 100;
        int errors = 5;

        double accuracy = calculator.calculateAccuracy(totalKeystrokes, errors);
        assertEquals(95.0, accuracy, 0.01, "Accuracy should be 95.0% for 5 errors out of 100 keystrokes.");
    }

    @Test
    void testAccuracyZeroKeystrokes() {
        int totalKeystrokes = 0;
        int errors = 0;

        double accuracy = calculator.calculateAccuracy(totalKeystrokes, errors);
        assertEquals(100.0, accuracy, 0.01, "Accuracy should default to 100% when no keystrokes are made to avoid NaN.");
    }
    
    @Test
    void testAccuracyNegativeErrors() {
        int totalKeystrokes = 100;
        int errors = -5; // Should be impossible or handled gracefully

        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            calculator.calculateAccuracy(totalKeystrokes, errors);
        });
        
        assertNotNull(exception.getMessage(), "Should throw error on invalid error count.");
    }

    @Test
    void testPeakWPMUpdatesHigher() {
        double currentWPM = 55.0;
        double previousPeak = 40.0;
        
        double newPeak = calculator.updatePeakWPM(currentWPM, previousPeak);
        assertEquals(55.0, newPeak, "Peak should update to the higher WPM.");
    }

    @Test
    void testPeakWPMRemainsConstant() {
        double currentWPM = 35.0;
        double previousPeak = 50.0;
        
        double newPeak = calculator.updatePeakWPM(currentWPM, previousPeak);
        assertEquals(50.0, newPeak, "Peak should remain at the higher previous value.");
    }
}
