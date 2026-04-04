package com.sushistream.gameplay_logic;

// Import Packages:
import java.util.*;

/**
 * Game Session represents a single gameplay session of the game, storing all the temporary
 * data required to play the game and controlling the gameplay logic of the game. This class
 * contains getters to get the level of the session, session stats, current score, food waste 
 * strikes, current WPM, current word, word at a certain index
 * get whether power ups
 * were earned, active or used, 
 */
public class GameSession {
    // Current Level:
    private Level currentLevel;
    // Session Stats:
    private SessionStats stats = new SessionStats();

    // Active Power Ups:
    private int activeLifesavers = 0;
    private long frenzyEndTimeMillis = 0;

    // Power-up flags for UI events
    private boolean lifesaverEarnedThisWord = false;
    private boolean lifesaverUsedThisWord = false;
    private boolean frenzyEarnedThisWord = false;
    // Current Score:
    private long currentScore = 0;
    // Current Food Waste Strikes:
    private int foodWasteStrikes = 0;

    // Word List:
    private ArrayList<String> words = new ArrayList<String>();
    // Index of Current Word:
    private int currentWord = 0;

    // Word State of Current Word:
    private WordState wordState;
    // Index of Current Letter:
    private int currentLetter = 0;

    // Start Time:
    private long startTime;
    // Word Start Time:
    private long wordStartTime;

    // Power Up Condition Trackers:
    // 10 Correct In Row = LifeSaver Power Up:
    private int wordsCorrectInRow = 0;
    // 5 Correct Without Backspace In Row = Sushi Frenzy Power Up:
    private int wordsCorrectSinceBackspace = 0;

    // Word Statistics Trackers:
    // Total Count of Letters Typed Wrong in Word:
    private int wordErrorCount = 0;
    // Total Count of Letters Typed in Word:
    private int wordLetterCount = 0;

    /**
     * Constructs a new game session with the given level and sets up the word list, the
     * current score, food waste strikes and the current time.
     * @param level The level of the game session
     */
    public GameSession(Level level) {
        // Store Current Level:
        currentLevel = level;

        // Set Current Score to 0:
        currentScore = 0;
        // Set Food Waste Strikes to 0:
        foodWasteStrikes = 0;

        // Get Level Word List:
        words = level.getWordList();
        // Shuffle Word List:
        Collections.shuffle(words);

        // Make Word State for First Word:
        wordState = new WordState(words.get(currentWord));

        // Get Start Time of Session:
        startTime = System.currentTimeMillis();
        // Get Start Time of First Word:
        wordStartTime = startTime;
    }

    /**
     * Gets the level of this game session
     * @return The level of this game session
     */
    public Level getLevel() {
        // Return the Level:
        return currentLevel;
    }

    /**
     * Gets the session statistics for this game session
     * @return The session statistics
     */
    public SessionStats getSessionStats() {
        // Return Session Statistics:
        return stats;
    }

    /**
     * Gets the current score 
     * @return The current score
     */
    public long getCurrentScore() {
        // Return Current Score:
        return currentScore;
    }

    /**
     * Gets the current number of food waste strikes
     * @return
     */
    public int getFoodWasteStrikes() {
        // Return Food Waste Strikes:
        return foodWasteStrikes;
    }

    /**
     * Gets the current WPM
     * @return The current WPM
     */
    public double getCurrentWPM() {
        // Return Current WPM:
        return stats.getCurrentWPM();
    }
    
    /**
     * Gets the current word
     * @return The current word. Returns null if no more words
     */
    public String getCurrentWord() {
        return wordState.getWord();
        // Check if Index in In Bounds:
        //if (currentWord >= words.size()) return null;
        // Return Current Word:
        //return words.get(currentWord);
    }

    /**
     * Gets the word at a specific index
     * @param index The index of the word
     * @return The word if index is within bounds. Returns null if invalid index.
     */
    public String getWord(int index) {
        // Return Word at Index:
        if (index >= 0 && index < words.size()) return words.get(index);
        // Return Null if Invalid Index:
        else return null;
    }

    /**
     * Gets the current letter of the current word
     * @return The current word. Returns null if no current word or letter
     */
    public Character getCurrentLetter() {
        // Check if Index in In Bounds:
        if (getCurrentWord() != null && currentLetter >= getCurrentWord().length()) return null;
        // Return Current Word:
        return getCurrentWord().charAt(currentLetter);
    }

    /**
     * Gets the state of the current word for each letter
     * @return The state of the current word for each letter
     */
    public WordState getWordState() {
        // Return the Word State of the Current Word:
        return wordState;
    }

    /**
     * Gets the index of the current letter
     * @return The index of the current letter
     */
    public int getCurrentLetterIndex() {
        // Return Index of Current Letter:
        return currentLetter;
    }
    
    /**
     * Gets the index of the current word
     * @return The index of the current word
     */
    public int getCurrentWordIndex() {
        // Return Index of Current Word:
        return currentWord;
    }

    /**
     * Gets the start time of the game session in milliseconds
     * @return The start time of the game in milliseconds
     */
    public long getStartTime() {
        // Return Start Time:
        return startTime;
    }

    /**
     * Gets the start time of the current word in milliseconds
     * @return The start time of the current word in milliseconds
     */
    public long getWordStartTime() {
        // Return Word Start Time:
        return wordStartTime;
    }

    /**
     * Gets the amount of time left for the current word in milliseconds
     * @return The amount of time left for the current word in milliseconds
     */
    public long getTimeLeft() {
        // Get Level Time Limit:
        int timeLimitSeconds = currentLevel.getTimeLimit();

        // Calculate End Time:
        long endTime = wordStartTime + ((long) timeLimitSeconds) * 1000;

        // Calculate Time Left:
        long timeLeft = endTime - System.currentTimeMillis();
        if (timeLeft < 0) timeLeft = 0;

        // Return Time Left:
        return timeLeft;
    }

    /**
     * Gets whether the timer is up for the current word
     * @return True if timer is up and false if timer is not up
     */
    public boolean isTimerUp() {
        // Get Time Left:
        long timeLeft = getTimeLeft();
        
        // Return If Timer is Up:
        return (timeLeft <= 0);
    }    
    
    // @author Clara
    public boolean getLifesaverEarnedThisWord() { return lifesaverEarnedThisWord; }

    // @author Clara
    public boolean getLifesaverUsedThisWord() { return lifesaverUsedThisWord; }

    // @author Clara
    public boolean getFrenzyEarnedThisWord() { return frenzyEarnedThisWord; }

    // @author Clara
    public boolean isFrenzyActive() { return System.currentTimeMillis() <= frenzyEndTimeMillis; }

    public boolean validateLetter(char letter) {
        // Return False if Invalid Check:
        if (currentWord == words.size() || currentLetter == words.get(currentWord).length()) 
            return false;

        // Correct Letter:
        if (words.get(currentWord).charAt(currentLetter) == letter) {
            // Update State:
            wordLetterCount++;
            wordState.setCorrectLetter(currentLetter);

            // Increment Letter:
            currentLetter++;

            // Return True:
            return true;
        }
        // Incorrect Letter:
        else {
            // Update State:
            wordLetterCount++;
            wordErrorCount++;
            wordState.setIncorrectLetter(currentLetter);

            // Increment Letter:
            currentLetter++;

            // Return False:
            return false;
        }
    }

    public boolean deleteLetter() {
        if (currentLetter == 0) return false;
        else {
            currentLetter--;
            wordState.deleteLetter(currentLetter);
            wordsCorrectSinceBackspace = -1;

            return true;
        }
    }

    public boolean validateWord() {
        // Return False if Invalid Check:
        if (currentWord == words.size()) return false;

        // Get Elapsed Time:
        long currentTime = System.currentTimeMillis();
        long timeElapsed = currentTime - startTime;

        // Calculate WPM:
        stats.addWordCount();
        int wordsTyped = stats.getWordsTyped();
        double wpm = 0;
        if (timeElapsed > 0) wpm = (wordsTyped * 60.0) / (timeElapsed/1000.0);

        // Update WPM in Session Stats:
        stats.setWPM(wpm);

        // Check if Word is Correct:
        boolean isCorrect = wordState.isAllCorrect();

        // Reset flags for this word
        lifesaverEarnedThisWord = false;
        lifesaverUsedThisWord = false;
        frenzyEarnedThisWord = false;

        // Update Food Waste Strikes If Incorrect:
        if (!isCorrect) {
            if (activeLifesavers > 0) {
                // Negate the strike
                activeLifesavers--;
                lifesaverUsedThisWord = true;
            } else {
                foodWasteStrikes ++;
            }
        }

        // Calculate Accuracy:
        double accuracy = 0.0;
        if (wordLetterCount == 0) accuracy = 0;
        else if (wordLetterCount < wordState.getWord().length()) {
            int errorDifference = wordState.getWord().length() - wordLetterCount;
            wordLetterCount += errorDifference;
            wordErrorCount += errorDifference;
        }
        accuracy = 1 - ((double) wordErrorCount / (double) wordLetterCount);

        // Update Word Stats in Session Stats:
        stats.updateWordStats(wordErrorCount, wordLetterCount);

        // Find Level:
        int levelNum;

        if (currentLevel.getLevelID() == LevelID.EASY)
            levelNum = 1;
        else if (currentLevel.getLevelID() == LevelID.MEDIUM)
            levelNum = 2;
        else levelNum = 3;

        // Update Power Up Conditions:
        if (isCorrect) {
            wordsCorrectInRow ++;
            wordsCorrectSinceBackspace ++;
        } else {
            wordsCorrectInRow = 0;
            wordsCorrectSinceBackspace = 0;
        }

        // Activate Power Ups:
        if (wordsCorrectInRow == 10) {
            if (activeLifesavers < 1) {
                activeLifesavers++;
                lifesaverEarnedThisWord = true;
            }
            wordsCorrectInRow = 0;
        }
        if (wordsCorrectSinceBackspace == 5) {
            if (!isFrenzyActive()) {
                frenzyEndTimeMillis = System.currentTimeMillis() + 10000;
                frenzyEarnedThisWord = true;
            }
            wordsCorrectSinceBackspace = 0;
        }

        // Calculate Word Score:
        long wordScore = (long) ((75 * accuracy + wpm));
        if (isCorrect) wordScore += 25;
        wordScore = wordScore * levelNum;
        if (accuracy == 0) wordScore = 0;

        if (isFrenzyActive()) wordScore *= 2;

        // Add Score:
        currentScore += wordScore;

        // Next Word:

        // Increment Index of Current Word:
        currentWord ++;
        if (currentWord < words.size()) {
            // Get Word State for New Word:
            wordState = new WordState(words.get(currentWord));
            // Reset Word Timer:
            wordStartTime = System.currentTimeMillis();        }

        // Refresh Current Word Stats:
        currentLetter = 0;
        wordErrorCount = 0;
        wordLetterCount = 0;

        // Return If Word is Correct:
        return isCorrect;
    }
    
    public boolean isGameOver() {
        if (foodWasteStrikes >= currentLevel.getMaxFoodWaste()) return true;
        else if (currentWord >= words.size()) {
            // Update Whether Level Cleared in Session Stats:
            stats.setLevelCleared(true);
            System.out.println("Next Level Unlocked!");
            return true;
        }
        else return false;
    }

    public void endSession() {
        // Get Elapsed Time:
        long endTime = System.currentTimeMillis();
        long elapsedTime = endTime - startTime;

        // Update Time Played in Session Stats:
        stats.setTimePlayed(elapsedTime);
    }
}