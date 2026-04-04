package screens;

import javax.swing.*;
import java.awt.*;

public class PlayerScreenPowerUpsLabel {
    //Power Ups {1-orange, 2-blue, 3-pink}
    private final ImageIcon powerUp1Icon;
    private final ImageIcon powerUp2Icon;
    private final ImageIcon powerUp3Icon;

    PlayerScreenPowerUpsLabel() {
        //Resize the powerUps image
        ImageIcon powerUp1 = new ImageIcon(PlayerScreenPowerUpsLabel.class.getResource("Images/orangeFlame.png"));
        Image powerUp1Image = powerUp1.getImage();
        Image resizedPowerUp1Image = powerUp1Image.getScaledInstance(30, 30, Image.SCALE_SMOOTH);
        powerUp1Icon = new ImageIcon(resizedPowerUp1Image);

        ImageIcon powerUp2 = new ImageIcon(PlayerScreenPowerUpsLabel.class.getResource("Images/blueFlame.png"));
        Image powerUp2Image = powerUp2.getImage();
        Image resizedPowerUp2Image = powerUp2Image.getScaledInstance(30, 30, Image.SCALE_SMOOTH);
        powerUp2Icon = new ImageIcon(resizedPowerUp2Image);

        ImageIcon powerUp3 = new ImageIcon(PlayerScreenPowerUpsLabel.class.getResource("Images/pinkFlame.png"));
        Image powerUp3Image = powerUp3.getImage();
        Image resizedPowerUp3Image = powerUp3Image.getScaledInstance(30, 30, Image.SCALE_SMOOTH);
        powerUp3Icon = new ImageIcon(resizedPowerUp3Image);
    }

    public ImageIcon getPowerUpIcon(int powerUp) {
        switch (powerUp) {
            case 1: return powerUp1Icon;
            case 2: return powerUp2Icon;
            case 3: return powerUp3Icon;
            default:
                System.out.println("Invalid Power Up Number");
                return null;
        }
    }

    //Methods that will set the stats as the game is going

}
