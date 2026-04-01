package screens;

import javax.swing.*;
import java.awt.*;

public class PlayerScreenLivesLabel {
    private ImageIcon livesResizedIcon; //zombie 1 image

    PlayerScreenLivesLabel() {
        //Resize the zombie1.png image
        ImageIcon lives = new ImageIcon(PlayerScreenZombie1Label.class.getResource("/Images/life.png"));
        Image livesImage = lives.getImage();
        Image resizedLivesImage = livesImage.getScaledInstance(30, 30, Image.SCALE_SMOOTH);
        livesResizedIcon = new ImageIcon(resizedLivesImage);
    }

    public ImageIcon getLivesIcon() {
        return livesResizedIcon;
    }
}
