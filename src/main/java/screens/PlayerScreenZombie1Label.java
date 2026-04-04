package screens;

import javax.swing.*;
import java.awt.*;
import java.net.URL;

//Label that holds Zombie 1 image
public class PlayerScreenZombie1Label {
    private ImageIcon zombie1ResizedIcon; //zombie 1 image

    PlayerScreenZombie1Label() {
        //Resize the zombie1.png image
        ImageIcon zombie1 = new ImageIcon(PlayerScreenZombie1Label.class.getResource("Images/zombie1.png"));
        Image zombie1Image = zombie1.getImage();
        Image resizedZombie1Image = zombie1Image.getScaledInstance(100, 100, Image.SCALE_SMOOTH);
        zombie1ResizedIcon = new ImageIcon(resizedZombie1Image);
    }

    public ImageIcon getZombie1Icon() {
        return zombie1ResizedIcon;
    }


}
