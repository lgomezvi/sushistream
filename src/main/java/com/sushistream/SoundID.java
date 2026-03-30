package com.sushistream;

/** The keys which define all the audio/sound assets stored in AssetLibrary.
 * @author Anqi Wu
 */
public enum SoundID {
    // Background Music: All Except Gameplay
    BACKGROUND,
    // Background Music for Levels:
    EASY, MEDIUM, HARD,
    // Button Sound Effect: When Pressed
    BUTTON,
    // Gameplay Sound Effects:
    TIMER, BITE, POWER_UP_GET, POWER_UP_USE, LEVEL_COMPLETE, SAVE,
    // Item Shop Sound Effect:
    PURCHASE_SUCCESS,
}