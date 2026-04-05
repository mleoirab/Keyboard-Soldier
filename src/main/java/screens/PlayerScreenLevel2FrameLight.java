package screens;

import javax.swing.*;

import controller.GameEngine;
import controller.SoundManager;

import java.awt.*;

//Player screen frame for level 2
public class PlayerScreenLevel2FrameLight {

    public PlayerScreenLevel2FrameLight() {
        //play music
        SoundManager.playLoopingSound("level music.wav");

        //Title of the level
        JLabel levelTitle = new JLabel();
        levelTitle.setText("LEVEL 2");
        levelTitle.setFont(new Font("Courier New", Font.BOLD, 25));
        levelTitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Create shared GameEngine for this level
        GameEngine gameEngine = new GameEngine();
        ZombiePanelLevel2 zombiePanelLevel2 = new ZombiePanelLevel2(gameEngine);
        PlayerScreenFrameLight playerLevel2ScreenFrame = new PlayerScreenFrameLight(levelTitle, zombiePanelLevel2, 2, gameEngine);
  

        playerLevel2ScreenFrame.setVisible(true);

    }

    public static void main(String[] args) {
        new PlayerScreenLevel2Frame();
    }
}
