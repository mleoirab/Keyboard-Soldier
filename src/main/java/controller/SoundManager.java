//This was created by this ai conversation: https://claude.ai/share/39cecd06-c9f9-4a72-a034-bc2f3a554376
package controller;

/**
 * Handles the sound clips, playing, looping and stopping them where required
 * @author Matthew Horack with the help of this AI conversation: https://claude.ai/share/39cecd06-c9f9-4a72-a034-bc2f3a554376
 * @version 1.0
 */
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import java.net.URL;

public class SoundManager {
    /** Whether sound is enabled */
    private static boolean soundEnabled = true;
    /** The looping sound clip */
    private static Clip loopingClip = null;

    /**
     * Plays a looping sound
     * @param fileName the name of the sound file to play
     */
    public static void playLoopingSound(String fileName) {
        stopLoopingSound();
        if (!soundEnabled) return;

        URL soundUrl = SoundManager.class.getResource("/sounds/" + fileName);
        if (soundUrl == null) {
            System.err.println("Sound file not found: /sounds/" + fileName);
            return;
        }

        try {
            AudioInputStream audioStream = AudioSystem.getAudioInputStream(soundUrl);
            loopingClip = AudioSystem.getClip();
            loopingClip.open(audioStream);
            loopingClip.loop(Clip.LOOP_CONTINUOUSLY);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void stopLoopingSound() {
        if (loopingClip != null && loopingClip.isRunning()) {
            loopingClip.stop();
            loopingClip.close();
        }
        loopingClip = null;
    }
    /**
     * Plays the specified sound effect once
     * @param fileName the name of the sound file to play
     */
    public static void playSound(String fileName) {
        if (!soundEnabled) {
            return;
        }

        URL soundUrl = SoundManager.class.getResource("/sounds/" + fileName);

        if (soundUrl == null) {
            System.err.println("Sound file not found: /sounds/" + fileName);
            return;
        }

        try (AudioInputStream audioStream = AudioSystem.getAudioInputStream(soundUrl)) {
            Clip clip = AudioSystem.getClip();
            clip.open(audioStream);
            clip.start();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * Sets whether sound is enabled
     * @param enabled true if sound should be enabled, false otherwise
     */
    public static void setSoundEnabled(boolean enabled) {
        soundEnabled = enabled;
    }
    /**
     * Checks if sound is enabled
     * @return true if sound is enabled, false otherwise
     */
    public static boolean isSoundEnabled() {
        return soundEnabled;
    }
}