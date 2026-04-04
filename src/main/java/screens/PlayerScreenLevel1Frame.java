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

        playerLevel1ScreenFrame.setVisible(true);
    }
}
