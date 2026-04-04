package com.sushistream.gameplay_logic;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class LevelLibraryTest {

    @Test
    public void testLoadAllAndGetLevel() {
        LevelLibrary.loadAll();
        
        Level easy = LevelLibrary.getLevel(LevelID.EASY);
        assertNotNull(easy);
        assertEquals(10, easy.getTimeLimit());
        assertTrue(easy.getWordList().size() > 0, "Word list should not be empty");

        Level medium = LevelLibrary.getLevel(LevelID.MEDIUM);
        assertNotNull(medium);
        assertEquals(8, medium.getTimeLimit());
        assertTrue(medium.getWordList().size() > 0);

        Level hard = LevelLibrary.getLevel(LevelID.HARD);
        assertNotNull(hard);
        assertEquals(6, hard.getTimeLimit());
        assertTrue(hard.getWordList().size() > 0);
    }
}
