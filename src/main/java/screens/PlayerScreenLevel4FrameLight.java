package screens;

import javax.swing.*;

import controller.GameEngine;
import controller.SoundManager;

import java.awt.*;

public class PlayerScreenLevel4FrameLight {
    public PlayerScreenLevel4FrameLight() {
        //play music
        SoundManager.playLoopingSound("level music.wav");

        //Title of the level
        JLabel levelTitle = new JLabel();
        levelTitle.setText("LEVEL 4");
        levelTitle.setFont(new Font("Courier New", Font.BOLD, 25));
        levelTitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        //Add the player screen style
        // Create shared GameEngine for this level
        GameEngine gameEngine = new GameEngine();
        ZombiePanelLevel4 zombiePanelLevel4 = new ZombiePanelLevel4(gameEngine);
        PlayerScreenFrameLight playerLevel4ScreenFrame = new PlayerScreenFrameLight(levelTitle, zombiePanelLevel4, 4, gameEngine);


        playerLevel4ScreenFrame.setVisible(true);

    }

        public static void main(String[] args) {
            new PlayerScreenLevel4FrameLight();
        }
}
