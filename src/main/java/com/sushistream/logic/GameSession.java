package com.sushistream.logic;

// Import Packages:
import java.util.*;

/** Runs entire logic behind the typing game!**/
public class GameSession {
    private Level currentLevel;
    private Object gameProgress;
    private SessionStats stats = new SessionStats();

    private ArrayList<Object> activePowerups = new ArrayList<Object>();
    private int currentScore = 0;
    private int foodWasteStrikes = 0;

    private ArrayList<String> words = new ArrayList<String>();
    private int currentWord = 0;

    private WordState wordState;
    private int currentLetter = 0;

    private long startTime;

    // Power Up Condition Tracker:
    private int wordsCorrectInRow = 0;
    private int wordsCorrectSinceBackspace = 0;

    // Word Stat Tracker:
    private int wordErrorCount = 0;
    private int wordLetterCount = 0;

    public GameSession(Level level, Object gameProgress) {
        // Store Current Level:
        currentLevel = level;
        // Store Game Progress:
        this.gameProgress = gameProgress;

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
    }

    // GETTERS:

    public Level getLevel() {
        return currentLevel;
    }

    public Object getGameProgress() {
        return gameProgress;
    }

    public SessionStats getSessionStats() {
        return stats;
    }

    public ArrayList<Object> getPowerUps() {
        return activePowerups;
    }

    public int getCurrentScore() {
        return currentScore;
    }

    public int getFoodWasteStrikes() {
        return foodWasteStrikes;
    }

    public double getCurrentWPM() {
        return stats.getCurrentWPM();
    }
    
    public String getWord(int index) {
        if (index >= 0 && index < words.size()) return words.get(index);
        else return null;
    }

    public WordState getWordState() {
        return wordState;
    }

    public int getCurrentLetterIndex() {
        return currentLetter;
    }
    
    public int getCurrentWordIndex() {
        return currentWord;
    }

    // SETTERS:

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
            wordState.deleteLetter(currentLetter);
            currentLetter--;
            wordsCorrectSinceBackspace = -1;

            return true;
        }
    }

    public boolean validateWord() {
        // Return False if Invalid Check:
        if (currentWord == words.size()) 
            return false;

        // Get Elapsed Time:
        long currentTime = System.currentTimeMillis();
        long timeElapsed = currentTime - startTime;

        // Calculate WPM:
        stats.addWordCount();
        int wordsTyped = stats.getWordsTyped();
        double wpm = (wordsTyped * 60) / (timeElapsed/1000);

        // Update WPM in Session Stats:
        stats.setWPM(wpm);

        // Check if Word is Correct:
        boolean isCorrect = wordState.isAllCorrect();

        // Update Food Waste Strikes If Incorrect:
        if (!isCorrect) foodWasteStrikes ++;

        // Calculate Accuracy:
        double accuracy = 0;
        if (wordLetterCount == 0) accuracy = 0;
        else if (wordLetterCount < words.get(currentWord).length()) {
            int errorDifference = words.get(currentWord).length() - wordLetterCount;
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
        }

        // Activate Power Ups:
        //if (wordsCorrectInRow == 10) activePowerups.add(new Object());
        //else if (wordsCorrectSinceBackspace == 5) activePowerups.add(new Object());

        // Calculate Score:
        currentScore = (int) ((75 * accuracy + wpm));
        if (isCorrect) currentScore += 25;
        currentScore = currentScore * levelNum;
        if (accuracy == 0) currentScore = 0;

        // Power Up Effects:
        //for(Object powerup: activePowerups) {
            // Power Up Stuff
            // If SushiFrenzy: double score
            // If LifeSaver: check if incorrect (if incorrect, redo word), add 1 back to food waste strikes)
        //}

        // Update High Score:
        // Check Game Progress for high score and update if current score > high score
        
        // Update Coins:
        // Update coins in Game Progress

        // Next Word:
        currentWord ++;
        if (currentWord < words.size()) {
            wordState = new WordState(words.get(currentWord));
        }

        // Refresh Current Word Stats:
        currentLetter = 0;
        wordErrorCount = 0;
        wordLetterCount = 0;

        // Return If Word is Correct:
        return isCorrect;
    }

    public void endSession() {
        // Get Elapsed Time:
        long endTime = System.currentTimeMillis();
        long elapsedTime = endTime - startTime;

        // Update Time Played in Session Stats:
        stats.setTimePlayed(elapsedTime);
    }
}