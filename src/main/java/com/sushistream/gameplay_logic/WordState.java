package com.sushistream.gameplay_logic;

// Import Packages:
import java.util.ArrayList;

/**
 * Word State represents a word with the state of each letter for a word given by a letter state. 
 * Contains a constructor to create a word state by a given word, and methods to set a specific 
 * letter of the word to unattempted, correct or incorrect, to get the letter state of a given 
 * letter, to get the word of the word state and to get whether all the letters are correct.
 * @see LetterState
 * @author Anqi Wu
 */
public class WordState {
    // Word of Word State:
    private String word;
    // Array List of Letter States:
    private ArrayList<LetterState> letterStates = new ArrayList<LetterState>();
    
    /**
     * Constructs a word state from a given word
     * @param word The given word
     */
    public WordState(String word) {
        // Set Word:
        this.word = word;

        // Set All Letter States to be Unattempted:
        for(int i = 0; i < word.length(); i++) {
            letterStates.add(LetterState.UNATTEMPTED);
        }
    }

    /**
     * Sets the state of the letter at the given index to be unattempted (deleted).
     * @param index The index of the letter to be deleted
     */
    public void deleteLetter(int index) {
        // If Index is Within Bounds: Set Letter State to Unattempted
        if (index >= 0 && index < word.length()) letterStates.set(index, LetterState.UNATTEMPTED);
    }

    /**
     * Sets the state of the letter at the given index to be correct
     * @param index The index of the letter to be correct
     */
    public void setCorrectLetter(int index) {
        // If Index is Within Bounds: Set Letter State to Correct
        if (index >= 0 && index < word.length()) letterStates.set(index, LetterState.CORRECT);
    }

    /**
     * Sets the state of the letter at the given index to be incorrect
     * @param index The index of the letter to be incorrect
     */
    public void setIncorrectLetter(int index) {
        // If Index is Within Bounds: Set Letter State to Incorrect
        if (index >= 0 && index < word.length()) letterStates.set(index, LetterState.INCORRECT);

    }

    /**
     * Gets the state of the letter at the given index
     * @param index The given index
     * @return The state of the letter
     * @see LetterState
     */
    public LetterState getLetterState(int index) {
        // If Index is Within Bounds: Get Letter State
        if (index >= 0 && index < word.length()) return letterStates.get(index);
        // If Index Not Within Bounds: Return Null
        else return null;
    }

    /**
     * Gets the word for this word state
     * @return The word of this word state
     */
    public String getWord() {
        // Return Word:
        return word;
    }

    /**
     * Checks if all letter states in this word state is correct
     * @return Whether all letter states in this word state is correct
     */
    public boolean isAllCorrect() {
        // Set Correct to be True by Default:
        boolean isCorrect = true;

        // Loop Through All Letter States:
        for(LetterState letterState: letterStates) {
            // If Letter State Not Correct:
            if(letterState == LetterState.UNATTEMPTED || letterState == LetterState.INCORRECT) {
                // Set Correct to be False:
                isCorrect = false;
                // Break Loop:
                break;
            }
        }

        // Return Whether All Correct:
        return isCorrect;
    }
}
