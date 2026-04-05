package com.sushistream.gameplay_logic;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

public class WordStateTest {

    @Test
    public void testConstructorAndGetWord() {
        WordState wordState = new WordState("sushi");
        assertEquals("sushi", wordState.getWord());
        assertEquals(LetterState.UNATTEMPTED, wordState.getLetterState(0));
        assertFalse(wordState.isAllCorrect());
    }

    @Test
    public void testSetCorrectLetter() {
        WordState wordState = new WordState("cat");
        wordState.setCorrectLetter(0);
        assertEquals(LetterState.CORRECT, wordState.getLetterState(0));
        assertEquals(LetterState.UNATTEMPTED, wordState.getLetterState(1));
    }

    @Test
    public void testSetIncorrectLetter() {
        WordState wordState = new WordState("cat");
        wordState.setIncorrectLetter(1);
        assertEquals(LetterState.INCORRECT, wordState.getLetterState(1));
    }

    @Test
    public void testDeleteLetter() {
        WordState wordState = new WordState("cat");
        wordState.setIncorrectLetter(1);
        wordState.deleteLetter(1);
        assertEquals(LetterState.UNATTEMPTED, wordState.getLetterState(1));
    }

    @Test
    public void testIsAllCorrect() {
        WordState wordState = new WordState("cat");
        wordState.setCorrectLetter(0);
        wordState.setCorrectLetter(1);
        wordState.setCorrectLetter(2);
        assertTrue(wordState.isAllCorrect());
    }

    @Test
    public void testOutOfBoundsSafe() {
        WordState wordState = new WordState("a");
        // Should not crash
        wordState.setCorrectLetter(5); 
        wordState.setIncorrectLetter(-1);
        wordState.deleteLetter(10);
        assertNull(wordState.getLetterState(5));
    }
}
