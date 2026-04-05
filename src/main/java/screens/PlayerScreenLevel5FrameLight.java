package screens;

import javax.swing.*;

import controller.GameEngine;
import controller.SoundManager;

import java.awt.*;

public class PlayerScreenLevel5FrameLight {
    public PlayerScreenLevel5FrameLight() {
        //play music
        SoundManager.playLoopingSound("level music.wav");

        //Title of the level
        JLabel levelTitle = new JLabel();
        levelTitle.setText("LEVEL 5");
        levelTitle.setFont(new Font("Courier New", Font.BOLD, 25));
        levelTitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        //Add the player screen style
        // Create shared GameEngine for this level
        GameEngine gameEngine = new GameEngine();
        ZombiePanelLevel5 zombiePanelLevel5 = new ZombiePanelLevel5(gameEngine);
        PlayerScreenFrameLight playerLevel5ScreenFrame = new PlayerScreenFrameLight(levelTitle, zombiePanelLevel5, 5, gameEngine);

        playerLevel5ScreenFrame.setVisible(true);

    }

        public static void main(String[] args) {
            new PlayerScreenLevel5FrameLight();
        }
}