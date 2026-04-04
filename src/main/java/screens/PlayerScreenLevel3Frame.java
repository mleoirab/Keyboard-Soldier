package screens;

import javax.swing.*;

import controller.SoundManager;

import java.awt.*;

public class PlayerScreenLevel3Frame {
    public PlayerScreenLevel3Frame() {
        //play music
        SoundManager.playLoopingSound("level music.wav");

        //Title of the level
        JLabel levelTitle = new JLabel();
        levelTitle.setText("LEVEL 3");
        levelTitle.setFont(new Font("Courier New", Font.BOLD, 25));
        levelTitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        //Add the player screen style
        ZombiePanelLevel3 zombiePanelLevel3 = new ZombiePanelLevel3();
        PlayerScreenFrame playerLevel3ScreenFrame = new PlayerScreenFrame(levelTitle, zombiePanelLevel3, 3);

        playerLevel3ScreenFrame.setVisible(true);

    }

    
}
