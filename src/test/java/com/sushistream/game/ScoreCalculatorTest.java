package com.sushistream.game;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ScoreCalculatorTest {

    // Helper instance - this assumes you will create a ScoreCalculator class
    private final ScoreCalculator calculator = new ScoreCalculator();

    @Test
    void testBaseScoreNoBonus() {
        // Level 1, 4 chars (no bonus)
        // 1.0 Accuracy (0 backspaces)
        // Speed Multiplier = 1 + (0 / 10) = 1.0 (no time remaining)
        int score = calculator.calculateWordScore(100, 4, 1, 0, 0, 10);
        assertEquals(100, score, "Base score should be 100 with no bonuses.");
    }

    @Test
    void testLengthBonusLevel1() {
        // Level 1, 6 chars (2 chars extra = 2 * 20 = 40 bonus) -> 140 base
        // 1.0 Accuracy, 1.0 Speed
        int score = calculator.calculateWordScore(100, 6, 1, 0, 0, 10);
        assertEquals(140, score, "Bonus should apply after 4 chars in Level 1.");
    }

    @Test
    void testLengthBonusLevel2() {
        // Level 2, 7 chars (2 chars extra = 2 * 20 = 40 bonus) -> 140 base
        // 1.0 Accuracy, 1.0 Speed
        int score = calculator.calculateWordScore(100, 7, 2, 0, 0, 10);
        assertEquals(140, score, "Bonus should apply after 5 chars in Level 2.");
    }

    @Test
    void testLengthBonusLevel3() {
        // Level 3, 9 chars (3 chars extra = 3 * 20 = 60 bonus) -> 160 base
        // 1.0 Accuracy, 1.0 Speed
        int score = calculator.calculateWordScore(100, 9, 3, 0, 0, 10);
        assertEquals(160, score, "Bonus should apply after 6 chars in Level 3.");
    }

    @Test
    void testAccuracyModifierOneBackspace() {
        // Level 1, 4 chars -> 100 base
        // 1 Backspace -> 0.9x modifier -> 90
        int score = calculator.calculateWordScore(100, 4, 1, 1, 0, 10);
        assertEquals(90, score, "1 backspace should apply a 0.9x multiplier.");
    }

    @Test
    void testAccuracyModifierMultipleBackspaces() {
        // Level 1, 4 chars -> 100 base
        // 3 Backspaces -> 0.75x modifier -> 75
        int score = calculator.calculateWordScore(100, 4, 1, 3, 0, 10);
        assertEquals(75, score, "2+ backspaces should apply a 0.75x multiplier.");
    }

    @Test
    void testSpeedMultiplier() {
        // Level 1, 4 chars -> 100 base
        // Perfect accuracy -> 1.0x
        // 8 seconds remaining out of 10 -> Speed multiplier = 1 + (8/10) = 1.8x
        // 100 * 1.8 = 180
        int score = calculator.calculateWordScore(100, 4, 1, 0, 8, 10);
        assertEquals(180, score, "Speed multiplier should be correctly calculated and applied.");
    }

    @Test
    void testComplexCalculation() {
        // Level 2, 8 chars (+60 bonus) = 160
        // 2 Backspaces = 0.75x -> 120
        // 5 seconds remaining out of 10 = 1.5x speed -> 120 * 1.5 = 180
        int score = calculator.calculateWordScore(100, 8, 2, 2, 5, 10);
        assertEquals(180, score, "Combination of all modifiers should be correct.");
    }

    @Test
    void testSushiFrenzyMultiplierActive() {
        int baseScore = 150;
        int finalScore = calculator.applySushiFrenzyMultiplier(baseScore, true);
        assertEquals(300, finalScore, "Sushi Frenzy should double the score.");
    }

    @Test
    void testSushiFrenzyMultiplierInactive() {
        int baseScore = 150;
        int finalScore = calculator.applySushiFrenzyMultiplier(baseScore, false);
        assertEquals(150, finalScore, "Inactive Sushi Frenzy should not modify score.");
    }

    // --- Boundary Edge Cases ---

    @Test
    void testShortWordBonusPenaltyIsCapped() {
        // Level 2 Baseline = 5 characters.
        // A 3 character word should yield 0 bonus, NOT a mathematical penalty (e.g., -40 points).
        // Score = 100 base. 1.0 accuracy. 1.0 speed.
        int score = calculator.calculateWordScore(100, 3, 2, 0, 0, 10);
        assertEquals(100, score, "Bonus calculations should strictly ignore mathematical negatives for short length words.");
    }

    @Test
    void testSpeedMultiplierAtExactZeroTime() {
        // Remaining time is exactly 0. 
        // multiplier = 1 + (0/10) = 1.0x
        int score = calculator.calculateWordScore(100, 4, 1, 0, 0, 10);
        assertEquals(100, score, "Speed multiplier should precisely be 1.0x at the literal split second of 0 remaining time.");
    }

    @Test
    void testNegativeTimeRemainingIsRejected() {
        // Remaining time = -2 seconds. Should trigger failure state or mathematical lock bounds.
        assertThrows(IllegalArgumentException.class, () -> {
            calculator.calculateWordScore(100, 4, 1, 0, -2, 10);
        }, "Negative bounds should be caught and explicitly rejected by the calculator engine.");
    }
}
