package com.sushistream.gameplay_logic;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

public class GameSessionTest {
    private Level testLevel;
    private GameSession session;

    @BeforeEach
    public void setup() {
        LevelLibrary.loadAll();
        testLevel = LevelLibrary.getLevel(LevelID.EASY);
        session = new GameSession(testLevel);
    }

    @Test
    public void testGetLevel() {
        LevelID expected = LevelID.EASY;
        LevelID result = session.getLevel().getLevelID();
        assertEquals(expected, result);
    }

    @Test
    public void testInitialConditions() {
        // Test Initial Score:
        assertEquals(0, session.getCurrentScore());

        // Test Initial Food Waste Strikes:
        assertEquals(0, session.getFoodWasteStrikes());

        // Test Initial WPM:
        assertEquals(0, session.getCurrentWPM());

        // Test Initial Word Index:
        assertEquals(0, session.getCurrentWordIndex());

        // Test Initial Letter Index:
        assertEquals(0, session.getCurrentLetterIndex());

        // Test Initial Power Up Conditions:
        assertFalse(session.getLifesaverEarnedThisWord());
        assertFalse(session.getLifesaverUsedThisWord());
        assertFalse(session.getFrenzyEarnedThisWord());
        assertFalse(session.isFrenzyActive());

        // Test Not Game Over:
        assertFalse(session.isGameOver());
    }

    @Test
    public void testGetWordAndLetter() {
        // Test First Word:
        assertEquals(session.getCurrentWord(), session.getWord(0));

        // Test Out of Bounds:
        assertNull(session.getWord(100));
        assertNull(session.getWord(-1));

        // Test First Letter:
        assertEquals(session.getCurrentLetter(), session.getLetter(0));

        // Test Out of Bounds Letter:
        assertNull(session.getLetter(100));
        assertNull(session.getLetter(-1));
    }

    @Test
    public void testErrorCountingOnWrongKeypress() {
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
        long scoreInitial = session.getCurrentScore();   

        String word = session.getCurrentWord();

        // Complete 5 words correctly to trigger Sushi Frenzy
        for (int i = 0; i < 5; i++) {
            word = session.getCurrentWord();
            for (char c : word.toCharArray()) {
                assertTrue(session.validateLetter(c));
            }
            assertTrue(session.validateWord());
        }

        long scoreBefore = session.getCurrentScore();
        long gained = scoreBefore - scoreInitial;

        // Test Score Increase:
        assertTrue(gained > 0, "Score should increase");

        assertTrue(session.isFrenzyActive(), "Frenzy should be active after 5 perfect words");
        assertTrue(session.getFrenzyEarnedThisWord());

        // 6th word (during frenzy)
        word = session.getCurrentWord();
        for (char c : word.toCharArray()) {
            assertTrue(session.validateLetter(c));
        }
        assertTrue(session.validateWord());
        
        long scoreAfter = session.getCurrentScore();
        // Since frenzy is active, the word score should be doubled
        gained = scoreAfter - scoreBefore;
        assertTrue(gained > 0, "Score should increase");
    }

    @Test
    public void testCalculations() {
        String word = session.getCurrentWord();
        int size = word.length();

        session.validateLetter(word.charAt(0));
        
        for(int i = 0; i < word.length() - 1; i++) {
            session.validateLetter('0');
        }

        session.validateWord();

        SessionStats sessionStats = session.getSessionStats();

        // Test Accuracy:
        assertEquals((1.0 / (double) word.length()), sessionStats.getAccuracy(), 0.0001);

        // Test Error Total:
        assertEquals(sessionStats.getErrorCount(), word.length() - 1);

        // Test Letters Total:
        assertEquals(sessionStats.getLettersTotal(), word.length());

        // Test Words Typed:
        assertEquals(sessionStats.getWordsTyped(), 1);
    }

    @Test
    public void testLifesaverPreventsStrike() {       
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

    @Test
    public void testIncorrectWordAddsStrike() {
        int strikesBefore = session.getFoodWasteStrikes();

        char wrongCharacter = '0';

        session.validateLetter(wrongCharacter);
        session.validateWord();
        
        assertEquals(strikesBefore + 1, session.getFoodWasteStrikes());
    }
    
    @Test
    public void testGameOverOnMaxStrikes() {
        int maxStrikes = testLevel.getMaxFoodWaste();

        for (int i = 0; i < maxStrikes; i++) {
            session.validateLetter('0');
            session.validateWord();
        }
        
        assertTrue(session.isGameOver());
    }

    @Test
    public void testDeleteLetterWorks() {
        session.validateLetter('a');
        assertEquals(1, session.getCurrentLetterIndex());
        
        assertTrue(session.deleteLetter());
        assertEquals(0, session.getCurrentLetterIndex());

        // Delete Letter Out of Bounds:
        assertFalse(session.deleteLetter());
    }

    @Test
    public void testGameOverOnWin() {
        String word;

        // Complete All Words Correctly
        for (int i = 0; i < testLevel.getWordList().size(); i++) {
            word = session.getCurrentWord();
            for (char c : word.toCharArray()) {
                session.validateLetter(c);
            }
            session.validateWord();
        }

        // Check if Game Over:
        assertTrue(session.isGameOver(), "Should end game when words all complete");

        SessionStats stats = session.getSessionStats();

        // Check Level Complete:
        assertTrue(stats.getIsLevelCleared(), "Level should be complete");

    }
}
