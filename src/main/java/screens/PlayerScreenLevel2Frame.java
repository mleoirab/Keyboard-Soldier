package screens;

import javax.swing.*;
import java.awt.*;

//Player screen frame for level 2
public class PlayerScreenLevel2Frame {

    public PlayerScreenLevel2Frame() {
        //Title of the level
        JLabel levelTitle = new JLabel();
        levelTitle.setText("LEVEL 2");
        levelTitle.setFont(new Font("Courier New", Font.BOLD, 25));
        levelTitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        //Add the player screen style
        PlayerScreenFrame playerLevel2ScreenFrame = new PlayerScreenFrame(levelTitle);

        //Add zombie label
        PlayerScreenZombie1Label playerScreenZombie1Label = new PlayerScreenZombie1Label();
        PlayerScreenZombie2Label playerScreenZombie2Label = new PlayerScreenZombie2Label();

        //Arrange zombies
        //Arrange zombie 1 in the war zone panel
        for (int i = 0; i < 5; i++) {
            JLabel zombie1Label = new JLabel();
            zombie1Label.setIcon(playerScreenZombie1Label.getZombie1Icon());
            zombie1Label.setVerticalAlignment(JLabel.CENTER);
            zombie1Label.setHorizontalAlignment(JLabel.CENTER);
            playerLevel2ScreenFrame.addToWarZone(zombie1Label);
        }

        playerLevel2ScreenFrame.setVisible(true);

    }
}
