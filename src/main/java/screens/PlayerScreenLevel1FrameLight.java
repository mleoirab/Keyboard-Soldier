package screens;

import javax.swing.*;

import controller.GameEngine;
import controller.SoundManager;

import java.awt.*;

//Player screen frame for level 1
public class PlayerScreenLevel1FrameLight {

    public PlayerScreenLevel1FrameLight() {
        //play music
        SoundManager.playLoopingSound("level music.wav");

        //Title of the level
        JLabel levelTitle = new JLabel();
        levelTitle.setText("LEVEL 1");
        levelTitle.setFont(new Font("Courier New", Font.BOLD, 25));
        levelTitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Create shared GameEngine for this level
        GameEngine gameEngine = new GameEngine();
        ZombiePanelLevel1 zombiePanelLevel1 = new ZombiePanelLevel1(gameEngine);

        //Add the player screen style
        PlayerScreenFrameLight playerLevel1ScreenFrame = new PlayerScreenFrameLight(levelTitle, zombiePanelLevel1, 1, gameEngine);

        playerLevel1ScreenFrame.setVisible(true);
    }

    public static void main(String[] args) {
        
        new PlayerScreenLevel1Frame();
    }
}
