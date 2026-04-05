package com.sushistream.gameplay_logic;

// Import Packages:
import java.util.*;

/**
 * Game Session represents a single gameplay session of the game, storing all the temporary
 * data required to play the game and controlling the gameplay logic of the game. This class
 * contains a constructor which starts the current game session with the given level and
 * methods to validate the current letter of the current word with the given letter, delete 
 * the current letter from the current word, validate the current word with the letters
 * typed so far, determine if the game is over and end the session. In addition, this class
 * contains getters to get the level of the session, session stats, current score, food waste 
 * strikes, current WPM, current word, word at a certain index, word state of the current 
 * word, current word index, current letter, current letter index, the amount of time left 
 * for the current word, whether power ups were earned or used for this word, and whether the 
 * sushi frenzy power up is active or not. 
 * @see Level
 * @see SessionStats
 * @see WordState
 * @author Anqi Wu
 */
public class GameSession {
    // Current Level:
    private Level currentLevel;
    // Session Stats:
    private SessionStats stats = new SessionStats();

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
    // Active Power Ups:
    private int activeLifesavers = 0;
    private long frenzyEndTimeMillis = 0;
    // Power Up Flags for UI Events:
    private boolean lifesaverEarnedThisWord = false;
    private boolean lifesaverUsedThisWord = false;
    private boolean frenzyEarnedThisWord = false;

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
     * Gets the state of the current word for each letter
     * @return The state of the current word for each letter
     */
    public WordState getWordState() {
        // Return the Word State of the Current Word:
        return wordState;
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
     * Gets the index of the current letter
     * @return The index of the current letter
     */
    public int getCurrentLetterIndex() {
        // Return Index of Current Letter:
        return currentLetter;
    }

    /**
     * Gets the letter of the current word by the given index. Will not
     * work if the index is out of bounds of the word.
     * @param index The given index
     * @return The letter at the given index
     */
    public Character getLetter(int index) {
        // If In Bounds: Get Letter
        if (index >= 0 && index < getCurrentWord().length()) return getCurrentWord().charAt(index);
        // Otherwise: Return Null
        else return null;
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
     * Gets whether a lifesaver power up was earned this word
     * @return Whether a lifesaver power up was earned this word
     * @author Clara
     */
    public boolean getLifesaverEarnedThisWord() { 
        // Return Whether Lifesaver Power Up Earned:
        return lifesaverEarnedThisWord; 
    }

    /**
     * Gets whether a lifesaver power up was used this word
     * @return Whether a lifesaver power up was used this word
     * @author Clara
     */
    public boolean getLifesaverUsedThisWord() {
        // Return Whether Lifesaver Power Up Used:
        return lifesaverUsedThisWord; 
    }

    /**
     * Gets whether a sushi frenzy power up was used this word
     * @return Whether a sushi frenzy powerup was used this word
     * @author Clara
     */
    public boolean getFrenzyEarnedThisWord() {
        // Return Whether Sushi Frenzy Power Up Earned:
        return frenzyEarnedThisWord; 
    }

    /**
     * Returns whether a sushi frenzy power up is active
     * @return Whether a sushi frenzy power up is active
     * @author Clara
     */
    public boolean isFrenzyActive() {
        // Return Whether Sushi Frenzy Power Up is Active:
        return System.currentTimeMillis() <= frenzyEndTimeMillis; 
    }

    /**
     * Validates whether the given letter is correct or not. Will automatically increment to 
     * the next letter in the current word. Will not automatically increment to the next word.
     * @param letter The given letter to be validated
     * @return Whether the letter is correct or not (true = correct, false = incorrect). Will
     * also return false if it is an invalid check, such as no words remaining or no letters
     * remaining in the current word.
     */
    public boolean validateLetter(char letter) {
        // If Invalid Check:
        if (currentWord == words.size() || currentLetter == words.get(currentWord).length()) 
            // Return False:
            return false;

        // Correct Letter:
        if (words.get(currentWord).charAt(currentLetter) == letter) {
            // Update Total Word Letter Count:
            wordLetterCount++;
            // Update Letter State in Word State:
            wordState.setCorrectLetter(currentLetter);

            // Increment Letter:
            currentLetter++;

            // Return True:
            return true;
        }
        // Incorrect Letter:
        else {
            // Update Total Word Letter Count:
            wordLetterCount++;
            // Update Total Word Error Letter Count:
            wordErrorCount++;
            // Update Letter State in Word State:
            wordState.setIncorrectLetter(currentLetter);

            // Increment Letter:
            currentLetter++;

            // Return False:
            return false;
        }
    }

    /**
     * Deletes the last letter of the current word
     * @return Whether the letter was deleted or not. Will return false if no letters typed yet.
     */
    public boolean deleteLetter() {
        // If Waiting for First Letter: Return False
        if (currentLetter == 0) return false;
        // Otherwise:
        else {
            // Decrement Letter:
            currentLetter--;
            // Update Letter State in Word State:
            wordState.deleteLetter(currentLetter);
            // Set Words Correct Since Backspace to -1 (Will be 0 When Word Entered) for Sushi Frenzy Condition
            wordsCorrectSinceBackspace = -1;

            // Return True
            return true;
        }
    }

    /**
     * Validates whether the letters typed for the given word are all correct or not. Will
     * automatically calculate the cumulative words per minute, update this in the session
     * stats, update power up states, conditions and use them if applicable, calculate the
     * accuracy of the word and update this in session stats, calculate and update the score
     * for this session, increment to the next word to be validated if applicable.
     * @return Whether all the letters typed in the given word are all correct or not. 
     * (true = correct, false = incorrect). Will return false if it is an invalid check, such
     * as if there are no more words to validate.
     */
    public boolean validateWord() {
        // If Invalid Check: Return False
        if (currentWord == words.size()) return false;

        // Get Elapsed Time:
        long currentTime = System.currentTimeMillis();
        long timeElapsed = currentTime - startTime;

        // Add Word Count to Session Stats (Even if Not Typed)
        stats.addWordCount();

        // Calculate WPM:
        int wordsTyped = stats.getWordsTyped();
        double wpm = 0;
        if (timeElapsed > 0) wpm = (wordsTyped * 60.0) / (timeElapsed/1000.0);
        // Update WPM in Session Stats:
        stats.setWPM(wpm);

        // Check if Word is Correct:
        boolean isCorrect = wordState.isAllCorrect();

        // Reset Power Up Flags for Word:
        // @author Clara
        lifesaverEarnedThisWord = false;
        lifesaverUsedThisWord = false;
        frenzyEarnedThisWord = false;

        // Update Food Waste Strikes If Incorrect:
        if (!isCorrect) {
            // If Life Saver Power Up Active: Negate Strike
            if (activeLifesavers > 0) {
                // Reduce Active Life Saver Power Up Count:
                activeLifesavers--;
                // Set Lifesaver Used = True
                lifesaverUsedThisWord = true;
            } else {
                // Increment Strike:
                foodWasteStrikes ++;
            }
        }

        // Calculate Accuracy:
        double accuracy = 0.0;
        // If No Letters Typed: Accuracy = 0
        if (wordLetterCount == 0) accuracy = 0;
        // If Letter Count Less Than Word Letters:
        else if (wordLetterCount < wordState.getWord().length()) {
            // Get Untyped Letters as Errors:
            int errorDifference = wordState.getWord().length() - wordLetterCount;
            // Add Error to Word Letter Count:
            wordLetterCount += errorDifference;
            // Add Error to Word Error Letter Count:
            wordErrorCount += errorDifference;
        }
        // Calculate Accuracy
        accuracy = 1 - ((double) wordErrorCount / (double) wordLetterCount);

        // Update Word Stats in Session Stats:
        stats.updateWordStats(wordErrorCount, wordLetterCount);

        // Update Power Up Conditions:
        // If Correct:
        if (isCorrect) {
            // Increment Power Up Conditions:
            wordsCorrectInRow ++;
            wordsCorrectSinceBackspace ++;
        // If Incorrect:
        } else {
            // Reset Power Up Conditions:
            wordsCorrectInRow = 0;
            wordsCorrectSinceBackspace = 0;
        }

        // Activate Power Ups:
        // If 10 Words Correct in Row:
        if (wordsCorrectInRow == 10) {
            // Activate Lifesaver Power Up: Max = 3
            if (activeLifesavers < 3) {
                // Add Lifesaver Power Up:
                activeLifesavers++;
                // Set Lifesaver Earned:
                lifesaverEarnedThisWord = true;
            }
            // Reset Power Up Condition:
            wordsCorrectInRow = 0;
        }
        // If 5 Words Correct in Row without Backspace:
        if (wordsCorrectSinceBackspace == 5) {
            // Activate Sushi Frenzy Power Up: Max = 1
            if (!isFrenzyActive()) {
                // Get End Time:
                frenzyEndTimeMillis = System.currentTimeMillis() + 10000;
                // Set Sushi Frenzy Earned:
                frenzyEarnedThisWord = true;
            }
            // Reset Power Up Condition:
            wordsCorrectSinceBackspace = 0;
        }

        // Find Level as Number:
        int levelNum;
        if (currentLevel.getLevelID() == LevelID.EASY) levelNum = 1;
        else if (currentLevel.getLevelID() == LevelID.MEDIUM) levelNum = 2;
        else levelNum = 3;

        // Calculate Word Score:
        // Take Accuracy and WPM into Account:
        long wordScore = (long) ((75 * accuracy + wpm));
        // Add Bonus for All Correct:
        if (isCorrect) wordScore += 25;
        // Multiply Score by Level
        wordScore = wordScore * levelNum;
        // If No Words Right: Score = 0
        if (accuracy == 0) wordScore = 0;
        // If Sushi Frenzy Active: Multiply Score by 2
        if (isFrenzyActive()) wordScore *= 2;

        // Add Word Score to Session Score:
        currentScore += wordScore;

        // Next Word:
        // Increment Index of Current Word:
        currentWord ++;
        // If More Words:
        if (currentWord < words.size()) {
            // Get Word State for New Word:
            wordState = new WordState(words.get(currentWord));
            // Reset Word Timer:
            wordStartTime = System.currentTimeMillis();        
        }
        // Refresh Word Stats:
        currentLetter = 0;
        wordErrorCount = 0;
        wordLetterCount = 0;

        // Return If Word is Correct:
        return isCorrect;
    }
    
    /**
     * Gets whether the game is over (either maximum food waste strikes reached or all words 
     * are typed.
     * @return Whether the game is over
     */
    public boolean isGameOver() {
        // If Max Food Waste: Return True
        if (foodWasteStrikes >= currentLevel.getMaxFoodWaste()) return true;
        // If All Words Attempted:
        else if (currentWord >= words.size()) {
            // Set Level Cleared in Session Stats:
            stats.setLevelCleared(true);
            // Return True
            return true;
        }
        // Not Game Over: Return False
        else return false;
    }

    /** 
     * Ends this game session. Calculates the total time of the game session and updates
     * session stats.
     */
    public void endSession() {
        // Get Elapsed Time:
        long endTime = System.currentTimeMillis();
        long elapsedTime = endTime - startTime;

        // Update Time Played in Session Stats:
        stats.setTimePlayed(elapsedTime);
    }
}