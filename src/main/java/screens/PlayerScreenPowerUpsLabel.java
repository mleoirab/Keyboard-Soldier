package screens;

import javax.swing.*;
import java.awt.*;

public class PlayerScreenPowerUpsLabel {
    //Power Ups {1-orange, 2-blue, 3-pink, 4-green, 5-purple}
    private final ImageIcon powerUp1Icon;
    private final ImageIcon powerUp2Icon;
    private final ImageIcon powerUp3Icon;
    private final ImageIcon powerUp4Icon;
    private final ImageIcon powerUp5Icon;

    PlayerScreenPowerUpsLabel() {
        //Resize the powerUps image
        ImageIcon powerUp1 = new ImageIcon(PlayerScreenZombie1Label.class.getResource("/Images/orangeFlame.png"));
        Image powerUp1Image = powerUp1.getImage();
        Image resizedPowerUp1Image = powerUp1Image.getScaledInstance(30, 30, Image.SCALE_SMOOTH);
        powerUp1Icon = new ImageIcon(resizedPowerUp1Image);

        ImageIcon powerUp2 = new ImageIcon(PlayerScreenZombie1Label.class.getResource("/Images/blueFlame.png"));
        Image powerUp2Image = powerUp2.getImage();
        Image resizedPowerUp2Image = powerUp2Image.getScaledInstance(30, 30, Image.SCALE_SMOOTH);
        powerUp2Icon = new ImageIcon(resizedPowerUp2Image);

        ImageIcon powerUp3 = new ImageIcon(PlayerScreenZombie1Label.class.getResource("/Images/pinkFlame.png"));
        Image powerUp3Image = powerUp3.getImage();
        Image resizedPowerUp3Image = powerUp3Image.getScaledInstance(30, 30, Image.SCALE_SMOOTH);
        powerUp3Icon = new ImageIcon(resizedPowerUp3Image);

        ImageIcon powerUp4 = new ImageIcon(PlayerScreenZombie1Label.class.getResource("/Images/greenFlame.png"));
        Image powerUp4Image = powerUp4.getImage();
        Image resizedPowerUp4Image = powerUp4Image.getScaledInstance(30, 30, Image.SCALE_SMOOTH);
        powerUp4Icon = new ImageIcon(resizedPowerUp4Image);

        ImageIcon powerUp5 = new ImageIcon(PlayerScreenZombie1Label.class.getResource("/Images/purpleFlame.png"));
        Image powerUp5Image = powerUp5.getImage();
        Image resizedPowerUp5Image = powerUp5Image.getScaledInstance(30, 30, Image.SCALE_SMOOTH);
        powerUp5Icon = new ImageIcon(resizedPowerUp5Image);
    }

    public ImageIcon getPowerUpIcon(int powerUp) {
        switch (powerUp) {
            case 1: return powerUp1Icon;
            case 2: return powerUp2Icon;
            case 3: return powerUp3Icon;
            case 4: return powerUp4Icon;
            case 5: return powerUp5Icon;
            default:
                System.out.println("Invalid Power Up Number");
                return null;
        }
    }

    //Methods that will set the stats as the game is going

}
