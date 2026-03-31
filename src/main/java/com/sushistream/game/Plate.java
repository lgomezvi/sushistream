package com.sushistream.game;

import com.sushistream.ImageID;

public class Plate {
    private String word;
    private StringBuilder typedWord;
    private double x;
    private double y;
    private ImageID sushiId;

    public Plate(String word, double startX, double y, ImageID sushiId) {
        this.word = word;
        this.typedWord = new StringBuilder();
        this.x = startX;
        this.y = y;
        this.sushiId = sushiId;
    }

    public ImageID getSushiId() {
        return sushiId;
    }

    public String getWord() {
        return word;
    }

    public double getX() {
        return x;
    }

    public void setX(double x) {
        this.x = x;
    }

    public double getY() {
        return y;
    }

    public String getTypedWord() {
        return typedWord.toString();
    }

    public void typeChar(char c) {
        if (typedWord.length() < word.length()) {
            typedWord.append(c);
        }
    }

    public void backspace() {
        if (typedWord.length() > 0) {
            typedWord.deleteCharAt(typedWord.length() - 1);
        }
    }

    public boolean isCompleteAndCorrect() {
        return word.equalsIgnoreCase(typedWord.toString());
    }
}
