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
}
