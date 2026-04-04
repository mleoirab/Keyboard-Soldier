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

    private static boolean soundEnabled = true;
    private static Clip loopingClip = null;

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

    public static void setSoundEnabled(boolean enabled) {
        soundEnabled = enabled;
    }

    public static boolean isSoundEnabled() {
        return soundEnabled;
    }
}