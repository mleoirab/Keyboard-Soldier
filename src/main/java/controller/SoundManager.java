//This was created by this ai conversation: https://claude.ai/share/39cecd06-c9f9-4a72-a034-bc2f3a554376
package controller;

import javax.sound.sampled.*;
import java.io.*;

public class SoundManager {
    
    public static void playSound(String fileName) {
        try {
            AudioInputStream audioStream = AudioSystem.getAudioInputStream(
                new File("src/main/resources/sounds/" + fileName)
            );
            Clip clip = AudioSystem.getClip();
            clip.open(audioStream);
            clip.start();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}