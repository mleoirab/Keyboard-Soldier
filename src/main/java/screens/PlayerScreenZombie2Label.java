package screens;

import javax.swing.*;
import java.awt.*;

public class PlayerScreenZombie2Label {
    private ImageIcon zombie2ResizedIcon; //zombie 2 image

    PlayerScreenZombie2Label() {
        //Resize the zombie2.png image
        ImageIcon zombie2 = new ImageIcon(PlayerScreenZombie2Label.class.getResource("/Images/zombie2.png"));
        Image zombie2Image = zombie2.getImage();
        Image resizedZombie2Image = zombie2Image.getScaledInstance(100, 100, Image.SCALE_SMOOTH);
        zombie2ResizedIcon = new ImageIcon(resizedZombie2Image);
    }

    public ImageIcon getZombie2Icon() {
        return zombie2ResizedIcon;
    }
}
