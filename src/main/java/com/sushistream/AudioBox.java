package com.sushistream;

// Import Packages:
import javax.sound.sampled.Clip;
import javax.sound.sampled.FloatControl;

/**
 * Audio Box is currently only for playing music (no sound effects). It can set the music from
 * a key ({@link SoundID}), play the music that was set, stop the music that is playing, reset
 * the music back to the start, mute the music, unmute the music and check if the music is muted.
 * @author Anqi Wu
 */
public class AudioBox {
    // Current Clip:
    private static Clip currentClip = null;
    // Whether Clip is Muted:
    private static boolean isMuted = false;

    /**
     * Sets the music in the audio box to the given SoundID key
     * @param audioID The key of the music you want
     */
    public static void setMusic(SoundID audioID) {
        // If Music Exists: Stop Current Music
        if (currentClip != null) stopMusic();
        // Set Current Clip:
        currentClip = AssetLibrary.getSound(audioID);

        // Set Volume:
        FloatControl gainControl = (FloatControl) currentClip.getControl(FloatControl.Type.MASTER_GAIN);
        if (audioID != SoundID.BACKGROUND) gainControl.setValue(-30);
        else gainControl.setValue(-15);
    }

    /**
     * Plays the music in the audio box on a loop. The music should be set first. The music
     * will not play if there is no clip set or if the audio box is muted
     */
    public static void playMusic () {
        // Return if No Clip or Muted:
        if (currentClip == null || isMuted) return;
        currentClip.loop(Clip.LOOP_CONTINUOUSLY);
        currentClip.start();
    }

    /**
     * Stops the music in the audio box. Will not reset the clip to the beginning. See 
     * {@link #resetMusic()} to reset the clip if needed
     */
    public static void stopMusic() {
        if (currentClip == null) return;
        currentClip.stop();
    }

    /**
     * Resets the music to the beginning, if it exists
     */
    public static void resetMusic() {
        if (currentClip == null) return;
        currentClip.flush();
        currentClip.setFramePosition(0);
    }

    /**
     * Mutes the audio box and stops the music
     */
    public static void mute() {
        isMuted = true;
        stopMusic();
    }

    /**
     * Unmutes the audio box and plays the music
     */
    public static void unmute() {
        isMuted = false;
        playMusic();
    }

    /**
     * Gets if audio box is muted
     * @return True if the audio box is muted, false if the audio box is not muted
     */
    public static boolean isMuted() {
        return isMuted;
    } 
}
