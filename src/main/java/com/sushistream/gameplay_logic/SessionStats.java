package com.sushistream.gameplay_logic;

/**
 * Session Stats stores all the statistics for a single gameplay session. There are getters for the
 * total letters typed, total words typed, total time played, the total number of letters that 
 * were wrong (error count), the current words per minute (WPM), the peak WPM, the accuracy
 * and whether the level has been cleared this session. There are setters (used by GameSession)
 * to add a word to the word count, to add error counts and total letters typed, to set the 
 * WPM (which updates peak WPM), set the time played (in milliseconds) and set whether the 
 * level was cleared.
 * @see GameSession
 * @author Anqi Wu
 */
public class SessionStats {
    // Total Words Typed:
    private int wordsTyped = 0;
    // Total Letters Typed:
    private int lettersTotal = 0;
    // Total Error Count (Letters):
    private int errorCount = 0;
    // Current WPM:
    private double currentWPM = 0;
    // Peak WPM:
    private double peakWPM = 0;
    // Time Played in Milliseconds:
    private long timePlayed = 0;
    // Level Cleared:
    private boolean isLevelCleared = false;

    /**
     * Gets the total letters typed in the game session
     * @return The total amount of letters typed in the game session
     */
    public int getLettersTotal() {
        // Return Letters Typed:
        return lettersTotal;
    }

    /**
     * Gets the total words typed in the game session
     * @return The total amount of words typed in the game session
     */
    public int getWordsTyped() {
        // Return Words Typed:
        return wordsTyped;
    }

    /**
     * Gets the total amount of time played (in milliseconds) in the game session
     * @return The total amount of time played (in milliseconds) in the game session
     */
    public long getTimePlayed() {
        // Return Time Played:
        return timePlayed;
    }

    /**
     * Gets the most cumulative words per minute in the game session
     * @return The cumulative WPM of the game session
     */
    public double getCurrentWPM() {
        // Return Current WPM:
        return currentWPM;
    }

    /**
     * Gets the peak cumulative words per minute in the game session
     * @return The peak cumulative WPM of the game session
     */
    public double getPeakWPM() {
        // Return Peak WPM:
        return peakWPM;
    }

    /**
     * Gets the total number of errors (number of wrong letters) typed in the game session
     * @return The total number of wrong letters typed in the game session
     */
    public int getErrorCount() {
        // Return Error Count:
        return errorCount;
    }

    /**
     * Gets (calculates) the accuracy (as a proportion, e.g. 0.7) based on the total number 
     * of wrong letters and the total number of letters typed in the game session
     * @return The accuracy as a proportion (from 0 to 1)
     */
    public double getAccuracy() {
        // Return 0 if No Letters Typed:
        if (lettersTotal == 0) return 0;

        // Calculate and Return Accuracy:
        return 1 - ((double) errorCount / (double) lettersTotal);
    }

    /**
     * Gets whether the level was cleared in this game session (and the next level should be unlocked)
     * @return Whether the level was cleared in this game session
     */
    public boolean getIsLevelCleared() {
        // Return If Level Cleared:
        return isLevelCleared;
    }

    /**
     * Adds a single word to the total word count
     */
    public void addWordCount() {
        // Increment Total Words Typed:
        wordsTyped++;
    }

    /**
     * Updates the error count and number of new letters typed by adding onto the existing totals
     * @param newErrorCount The error count to add to the existing total
     * @param newLettersTyped The number of letters typed to add to the existing total
     */
    public void updateWordStats(int newErrorCount, int newLettersTyped) {
        // Update Letter Error Count:
        errorCount += newErrorCount;
        // Update Total Letters Typed:
        lettersTotal += newLettersTyped;
    }

    /**
     * Sets the words per minute (WPM) by the given WPM and updates peak WPM if necessary
     * @param wpm The given WPM
     */
    public void setWPM(double wpm) {
        // Set Current WPM:
        currentWPM = wpm;
        
        // Update Peak WPM:
        if (currentWPM > peakWPM) peakWPM = currentWPM;
    }

    /**
     * Sets the total time played by the given time played (in milliseconds) in the game session
     * @param time Time played in the game session
     */
    public void setTimePlayed(long time) {
        // Set Total Time Played:
        timePlayed = time;
    }

    /**
     * Sets whether the level has been cleared in this game session
     * @param isLevelCleared Whether the level has been cleared in this game session
     */
    public void setLevelCleared(boolean isLevelCleared) {
        // Set Level Cleared:
        this.isLevelCleared = isLevelCleared;
    }
}
