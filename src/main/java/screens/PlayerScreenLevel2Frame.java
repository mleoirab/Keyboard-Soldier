package screens;

import javax.swing.*;

import controller.SoundManager;

import java.awt.*;

//Player screen frame for level 2
public class PlayerScreenLevel2Frame {

    public PlayerScreenLevel2Frame() {
        //play music
        SoundManager.playLoopingSound("level music.wav");

        //Title of the level
        JLabel levelTitle = new JLabel();
        levelTitle.setText("LEVEL 2");
        levelTitle.setFont(new Font("Courier New", Font.BOLD, 25));
        levelTitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        //Add the player screen style
        ZombiePanelLevel1 zombiePanelLevel1 = new ZombiePanelLevel1();
        PlayerScreenFrame playerLevel2ScreenFrame = new PlayerScreenFrame(levelTitle, zombiePanelLevel1, 2  );
  

        playerLevel2ScreenFrame.setVisible(true);

    }
}
