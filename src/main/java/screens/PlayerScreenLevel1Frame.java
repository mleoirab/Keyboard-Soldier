package screens;

import javax.swing.*;
import java.awt.*;

//Player screen frame for level 1
public class PlayerScreenLevel1Frame {

    public PlayerScreenLevel1Frame() {
        //Title of the level
        JLabel levelTitle = new JLabel();
        levelTitle.setText("LEVEL 1");
        levelTitle.setFont(new Font("Courier New", Font.BOLD, 25));
        levelTitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        //Add the player screen style
        PlayerScreenFrame playerLevel1ScreenFrame = new PlayerScreenFrame(levelTitle);

        //Add zombie label
        PlayerScreenZombie1Label playerScreenZombie1Label = new PlayerScreenZombie1Label();


        //Arrange zombie 1 in the war zone panel
        for (int i = 0; i < 5; i++) {
            JLabel zombie1Label = new JLabel();
            zombie1Label.setIcon(playerScreenZombie1Label.getZombie1Icon());
            zombie1Label.setVerticalAlignment(JLabel.CENTER);
            zombie1Label.setHorizontalAlignment(JLabel.CENTER);
            playerLevel1ScreenFrame.addToWarZone(zombie1Label);
        }


        playerLevel1ScreenFrame.setVisible(true);
    }
}
