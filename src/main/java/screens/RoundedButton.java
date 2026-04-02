package screens;

import javax.swing.*;
import java.awt.*;

//Class to design the shapes of the buttons
public class RoundedButton extends JButton {
    private int cornerRadius = 30;
    private int green;
    private int blue;
    private int red;

    public RoundedButton(int red, int green, int blue) {
        this.green = green;
        this.blue = blue;
        this.red = red;

        setOpaque(false);
        setContentAreaFilled(false);
        setBorderPainted(false);
        setFocusPainted(false);
        setForeground(Color.BLACK);
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setColor(new Color(red, green, blue));
        g2.fillRoundRect(0, 0, getWidth(), getHeight(), cornerRadius, cornerRadius);

        super.paintComponent(g);
    }

}
