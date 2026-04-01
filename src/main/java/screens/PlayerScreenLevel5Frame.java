package screens;

import javax.swing.*;
import java.awt.*;

public class PlayerScreenLevel5Frame {
    public PlayerScreenLevel5Frame() {
        //Title of the level
        JLabel levelTitle = new JLabel();
        levelTitle.setText("LEVEL 5");
        levelTitle.setFont(new Font("Courier New", Font.BOLD, 25));
        levelTitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        //Add the player screen style
        PlayerScreenFrame playerLevel5ScreenFrame = new PlayerScreenFrame(levelTitle);

        //Add zombie label
        PlayerScreenZombie1Label playerScreenZombie1Label = new PlayerScreenZombie1Label();
        PlayerScreenZombie2Label playerScreenZombie2Label = new PlayerScreenZombie2Label();
        PlayerScreenZombie3Label playerScreenZombie3Label = new PlayerScreenZombie3Label();

        //Arrange zombies
        //Arrange zombie 1 in the war zone panel
        for (int i = 0; i < 2; i++) {
            JLabel zombie1Label = new JLabel();
            zombie1Label.setIcon(playerScreenZombie1Label.getZombie1Icon());
            zombie1Label.setVerticalAlignment(JLabel.CENTER);
            zombie1Label.setHorizontalAlignment(JLabel.CENTER);
            playerLevel5ScreenFrame.addToWarZone(zombie1Label);
        }

        //Arrange zombie 2 in the war zone panel
        for (int i = 0; i < 2; i++) {
            JLabel zombie2Label = new JLabel();
            zombie2Label.setIcon(playerScreenZombie2Label.getZombie2Icon());
            zombie2Label.setVerticalAlignment(JLabel.CENTER);
            zombie2Label.setHorizontalAlignment(JLabel.CENTER);
            playerLevel5ScreenFrame.addToWarZone(zombie2Label);
        }

        //Arrange zombie 3 in the war zone panel
        JLabel zombie3Label = new JLabel();
        zombie3Label.setIcon(playerScreenZombie3Label.getZombie3Icon());
        zombie3Label.setVerticalAlignment(JLabel.CENTER);
        zombie3Label.setHorizontalAlignment(JLabel.CENTER);
        playerLevel5ScreenFrame.addToWarZone(zombie3Label);

        playerLevel5ScreenFrame.setVisible(true);

    }
}