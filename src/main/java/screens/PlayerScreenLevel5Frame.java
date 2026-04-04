package screens;

import javax.swing.*;

import controller.SoundManager;

import java.awt.*;

public class PlayerScreenLevel5Frame {
    public PlayerScreenLevel5Frame() {
        //play music
        SoundManager.playLoopingSound("level music.wav");

        //Title of the level
        JLabel levelTitle = new JLabel();
        levelTitle.setText("LEVEL 5");
        levelTitle.setFont(new Font("Courier New", Font.BOLD, 25));
        levelTitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        //Add the player screen style
        ZombiePanelLevel5 zombiePanelLevel5 = new ZombiePanelLevel5();
        PlayerScreenFrame playerLevel5ScreenFrame = new PlayerScreenFrame(levelTitle, zombiePanelLevel5, 5);;

    
        playerLevel5ScreenFrame.setVisible(true);

    }

        public static void main(String[] args) {
            new PlayerScreenLevel5Frame();
        }
}