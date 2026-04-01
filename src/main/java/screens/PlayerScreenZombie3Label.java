package screens;

import javax.swing.*;
import java.awt.*;

public class PlayerScreenZombie3Label {
    private ImageIcon zombie3ResizedIcon; //zombie 3 image

    PlayerScreenZombie3Label() {
        //Resize the zombie3.png image
        ImageIcon zombie3 = new ImageIcon(PlayerScreenZombie2Label.class.getResource("/Images/zombie3.png"));
        Image zombie3Image = zombie3.getImage();
        Image resizedZombie3Image = zombie3Image.getScaledInstance(100, 100, Image.SCALE_SMOOTH);
        zombie3ResizedIcon = new ImageIcon(resizedZombie3Image);
    }

    public ImageIcon getZombie3Icon() {
        return zombie3ResizedIcon;
    }
}
