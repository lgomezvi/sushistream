package com.sushistream.gameplay_logic;

import com.sushistream.ImageID;
import com.sushistream.SoundID;
import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.Arrays;
import static org.junit.jupiter.api.Assertions.*;

public class LevelTest {

    @Test
    public void testConstructorAndGetters() {
        ArrayList<String> words = new ArrayList<>(Arrays.asList("cat", "dog"));
        Level level = new Level(LevelID.EASY, words, 10, 5, ImageID.EASY_TANUKI_IDLE_2, ImageID.BACKGROUND_EASY_1, SoundID.EASY);

        assertEquals(LevelID.EASY, level.getLevelID());
        assertEquals(words, level.getWordList());
        assertEquals(10, level.getTimeLimit());
        assertEquals(5, level.getMaxFoodWaste());
        assertEquals(ImageID.EASY_TANUKI_IDLE_2, level.getCharacter());
        assertEquals(ImageID.BACKGROUND_EASY_1, level.getBackground());
        assertEquals(SoundID.EASY, level.getMusic());
    }
}
