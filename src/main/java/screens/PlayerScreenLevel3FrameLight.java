package screens;

import javax.swing.*;

import controller.GameEngine;
import controller.SoundManager;

import java.awt.*;

public class PlayerScreenLevel3FrameLight {
    public PlayerScreenLevel3FrameLight() {
        //play music
        SoundManager.playLoopingSound("level music.wav");

        //Title of the level
        JLabel levelTitle = new JLabel();
        levelTitle.setText("LEVEL 3");
        levelTitle.setFont(new Font("Courier New", Font.BOLD, 25));
        levelTitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Create shared GameEngine for this level
        GameEngine gameEngine = new GameEngine();
        ZombiePanelLevel3 zombiePanelLevel3 = new ZombiePanelLevel3(gameEngine);
        PlayerScreenFrameLight playerLevel3ScreenFrame = new PlayerScreenFrameLight(levelTitle, zombiePanelLevel3, 3, gameEngine);

        playerLevel3ScreenFrame.setVisible(true);

    }

    public static void main(String[] args) {
        new PlayerScreenLevel3Frame();
    }

    
}
