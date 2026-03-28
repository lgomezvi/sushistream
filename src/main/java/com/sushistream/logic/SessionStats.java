package com.sushistream.logic;

public class SessionStats {
    private int lettersTyped = 0;
    private int wordsTyped = 0;
    private long timePlayed = 0;

    // Set Current WPM to 0:
    private long currentWPM = 0;
    private int errorCount = 0;

    // GETTERS:

    public int getLettersTyped() {
        return lettersTyped;
    }

    public int getWordsTyped() {
        return wordsTyped;
    }

    public long getTimePlayed() {
        return timePlayed;
    }

    public long getCurrentWPM() {
        return currentWPM;
    }

    public int getErrorCount() {
        return errorCount;
    }

    public double getAccuracy() {
        return 1 - errorCount/lettersTyped;
    }

    // CALCULATORS

    /**
     * Calculates the accuracy of a word with the given number of errors and the number of letters typed in total.
     * Updates the cumulative stats of 
     * @param newErrorCount
     * @param newLettersTyped
     * @return
     */
    public double calculateWordAccuracy(int newErrorCount, int newLettersTyped) {
        // Update Cumulative Stats
        errorCount += newErrorCount;
        lettersTyped += newLettersTyped;
        wordsTyped ++;

        // Return Word Accuracy:
        return 1 - newErrorCount/newLettersTyped;
    }

    public void setWPM(long wpm) {
        currentWPM = wpm;
    }

    public void setTimePlayed(long time) {
        timePlayed += time;
    }
}
