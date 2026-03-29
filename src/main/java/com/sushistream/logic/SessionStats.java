package com.sushistream.logic;

public class SessionStats {
    private int wordsTyped = 0;
    private int lettersTotal = 0;
    private int errorCount = 0;

    private double currentWPM = 0;

    private long timePlayed = 0;

    // GETTERS:

    public int getLettersTotal() {
        return lettersTotal;
    }

    public int getWordsTyped() {
        return wordsTyped;
    }

    public long getTimePlayed() {
        return timePlayed;
    }

    public double getCurrentWPM() {
        return currentWPM;
    }

    public int getErrorCount() {
        return errorCount;
    }

    public double getAccuracy() {
        return 1 - ((double) errorCount / (double) lettersTotal);
    }

    // SETTERS:

    public void addWordCount() {
        wordsTyped++;
    }

    public void updateWordStats(int newErrorCount, int newLettersTyped) {
        errorCount += newErrorCount;
        lettersTotal += newLettersTyped;
    }

    public void setWPM(double wpm) {
        currentWPM = wpm;
    }

    public void setTimePlayed(long time) {
        timePlayed += time;
    }
}
