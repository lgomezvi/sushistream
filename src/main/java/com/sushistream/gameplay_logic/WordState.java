package com.sushistream.gameplay_logic;

// Import Packages:
import java.util.ArrayList;

public class WordState {
    private ArrayList<LetterState> wordState = new ArrayList<LetterState>();
    
    public WordState(String word) {
        for(int i = 0; i < word.length(); i++) {
            wordState.add(LetterState.UNATTEMPTED);
        }
    }

    public void deleteLetter(int index) {
        if (index >= 0 && index < wordState.size()) wordState.set(index, LetterState.UNATTEMPTED);
    }

    public void setCorrectLetter(int index) {
        if (index >= 0 && index < wordState.size()) wordState.set(index, LetterState.CORRECT);
    }

    public void setIncorrectLetter(int index) {
        if (index >= 0 && index < wordState.size()) wordState.set(index, LetterState.INCORRECT);

    }

    public LetterState getLetterState(int index) {
        if (index >= 0 && index < wordState.size()) return wordState.get(index);
        else return null;
    }

    public int getSize() {
        return wordState.size();
    }

    public boolean isAllCorrect() {
        boolean isCorrect = true;

        for(LetterState state: wordState) {
            if(state == LetterState.UNATTEMPTED || state == LetterState.INCORRECT) {
                isCorrect = false;
                break;
            }
        }

        return isCorrect;
    }
}
