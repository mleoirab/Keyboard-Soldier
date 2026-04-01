package screens;

import javax.swing.*;
import java.awt.*;

public class PlayerScreenShooterLabel {
    private ImageIcon shooterIcon; //zombie 1 image

    PlayerScreenShooterLabel() {
        //Resize the zombie1.png image
        ImageIcon shooter = new ImageIcon(PlayerScreenZombie1Label.class.getResource("/Images/editedUFO.png"));
        Image shooterImage = shooter.getImage();
        Image resizedShooter = shooterImage.getScaledInstance(100, 100, Image.SCALE_SMOOTH);
        shooterIcon = new ImageIcon(resizedShooter);
    }

    public ImageIcon getShooterIcon() {
        return shooterIcon;
    }
}
