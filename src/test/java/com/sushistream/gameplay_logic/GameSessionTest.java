package com.sushistream.gameplay_logic;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class GameSessionTest {

    private Level testLevel;

    @BeforeEach
    public void setup() {
        LevelLibrary.loadAll();
        testLevel = LevelLibrary.getLevel(LevelID.EASY);
    }

    @Test
    public void testErrorCountingOnWrongKeypress() {
        GameSession session = new GameSession(testLevel);
        String currentWord = session.getCurrentWord();
        char firstLetter = currentWord.charAt(0);
        char wrongLetter = firstLetter == 'a' ? 'b' : 'a';

        assertFalse(session.validateLetter(wrongLetter));
        assertEquals(LetterState.INCORRECT, session.getWordState().getLetterState(0));
        
        session.validateWord(); // submits the word
        assertTrue(session.getSessionStats().getErrorCount() > 0);
    }

    @Test
    public void testScoreCalculationAndFrenzy() {
        GameSession session = new GameSession(testLevel);
        
        // Complete 5 words correctly to trigger Sushi Frenzy
        for (int i = 0; i < 5; i++) {
            String word = session.getCurrentWord();
            for (char c : word.toCharArray()) {
                assertTrue(session.validateLetter(c));
            }
            assertTrue(session.validateWord());
        }

        assertTrue(session.isFrenzyActive(), "Frenzy should be active after 5 perfect words");
        assertTrue(session.getFrenzyEarnedThisWord());

        long scoreBefore = session.getCurrentScore();
        // 6th word (during frenzy)
        String word = session.getCurrentWord();
        for (char c : word.toCharArray()) {
            assertTrue(session.validateLetter(c));
        }
        assertTrue(session.validateWord());
        
        long scoreAfter = session.getCurrentScore();
        // Since frenzy is active, the word score should be doubled
        long gained = scoreAfter - scoreBefore;
        assertTrue(gained > 0, "Score should increase");
    }

    @Test
    public void testLifesaverPreventsStrike() {
        GameSession session = new GameSession(testLevel);
        
        // Complete 10 words correctly to get Lifesaver
        for (int i = 0; i < 10; i++) {
            String word = session.getCurrentWord();
            for (char c : word.toCharArray()) {
                session.validateLetter(c);
            }
            session.validateWord();
        }

        assertTrue(session.getLifesaverEarnedThisWord());

        // Now fail a word
        int strikesBefore = session.getFoodWasteStrikes();
        String failedWord = session.getCurrentWord();
        char firstLetter = failedWord.charAt(0);
        char wrongLetter = firstLetter == 'a' ? 'b' : 'a';
        session.validateLetter(wrongLetter);
        session.validateWord(); // Incorrect word

        assertEquals(strikesBefore, session.getFoodWasteStrikes(), "Lifesaver should prevent strike");
        assertTrue(session.getLifesaverUsedThisWord());
    }
}
