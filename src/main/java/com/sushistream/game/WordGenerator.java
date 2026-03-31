package com.sushistream.game;

import java.util.Random;

public class WordGenerator {
    private static final String[] EASY_WORDS = {
        "cat", "dog", "sun", "run", "fox", "bat", "log", "box", "hat", "mat",
        "red", "blue", "fish", "fast", "slow", "tree", "bird", "door", "desk"
    };

    private static final String[] MEDIUM_WORDS = {
        "apple", "orange", "planet", "rocket", "forest", "window", "cookie",
        "pencil", "bottle", "camera", "bridge", "flower", "guitar", "puzzle"
    };

    private static final String[] HARD_WORDS = {
        "elephant", "computer", "mountain", "keyboard", "sunflower",
        "dinosaur", "butterfly", "pineapple", "adventure", "waterfall",
        "chocolate", "umbrella", "astronaut"
    };

    private static final Random random = new Random();

    public static String getRandomWord(int level) {
        if (level == 1) {
            return EASY_WORDS[random.nextInt(EASY_WORDS.length)];
        } else if (level == 2) {
            return MEDIUM_WORDS[random.nextInt(MEDIUM_WORDS.length)];
        } else {
            return HARD_WORDS[random.nextInt(HARD_WORDS.length)];
        }
    }
}
