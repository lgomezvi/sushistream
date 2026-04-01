package com.sushistream.game;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class GameMechanicsTest {

    private GameMechanicsService mechanics;

    @BeforeEach
    void setUp() {
        mechanics = new GameMechanicsService();
    }

    @Test
    void testLifesaverTriggerAtTenWords() {
        assertTrue(mechanics.checkLifesaverTrigger(10), "Lifesaver should trigger at exactly 10 consecutive words.");
        assertFalse(mechanics.checkLifesaverTrigger(9), "Lifesaver should not trigger below 10 words.");
    }

    @Test
    void testSushiFrenzyTriggerAtFivePerfectWords() {
        assertTrue(mechanics.checkSushiFrenzyTrigger(5), "Frenzy should trigger at exactly 5 consecutive perfect words.");
        assertFalse(mechanics.checkSushiFrenzyTrigger(4), "Frenzy should not trigger below 5 perfect words.");
    }

    @Test
    void testFoodWasteConsumesLifesaver() {
        int currentStrikes = 1;
        boolean hasLifesaver = true;

        int newStrikes = mechanics.handleFoodWasteStrike(currentStrikes, hasLifesaver);
        
        assertEquals(1, newStrikes, "Strikes should remain 1 because lifesaver was consumed.");
    }

    @Test
    void testFoodWasteIncrementsStrikeWithoutLifesaver() {
        int currentStrikes = 1;
        boolean hasLifesaver = false;

        int newStrikes = mechanics.handleFoodWasteStrike(currentStrikes, hasLifesaver);
        
        assertEquals(2, newStrikes, "Strikes should increment by 1 when no lifesaver is active.");
    }

    @Test
    void testFoodWasteTriggersFailStateAtThreeStrikes() {
        int currentStrikes = 2;
        boolean hasLifesaver = false;

        assertThrows(IllegalStateException.class, () -> {
            mechanics.handleFoodWasteStrike(currentStrikes, hasLifesaver);
        }, "Should throw an exception or trigger fail state when strikes reach 3.");
    }

    // --- Boundary Edge Cases ---

    @Test
    void testLifesaverStackingIsCapped() {
        int maximumLifesavers = 1;

        // Player types 20 words perfectly.
        mechanics.checkLifesaverTrigger(10);
        mechanics.checkLifesaverTrigger(20);

        int accumulatedLifesavers = mechanics.getActiveLifesavers();
        assertEquals(maximumLifesavers, accumulatedLifesavers, "Lifesavers should not stack beyond 1 to prevent overpowered gameplay.");
    }

    @Test
    void testSushiFrenzyExpiresExactlyAfterTenSeconds() {
        mechanics.triggerSushiFrenzy();
        
        // Inside window
        assertTrue(mechanics.isSushiFrenzyActive(5.0), "Frenzy should be active at t=5s.");
        assertTrue(mechanics.isSushiFrenzyActive(9.9), "Frenzy should be active at t=9.9s.");
        
        // Exact boundary
        assertFalse(mechanics.isSushiFrenzyActive(10.0), "Frenzy should immediately expire at exactly t=10.0s.");
        
        // Outside window
        assertFalse(mechanics.isSushiFrenzyActive(11.0), "Frenzy should be inactive after t=10s.");
    }
}
