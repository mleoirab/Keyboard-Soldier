package screens;

import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;

/**
 * Custom JPanel that paints the background image for the player screen.
 * @author Fatima Bala
 * <p> Moddified from GamePanel in CS2112 typing demo</p>
 * @version 1.0
 */
public class BackgroundPanel extends JPanel {
    /** The background image to be displayed */
    private BufferedImage backgroundImage;
    /** Whether to scale the image to fit the panel */
    private boolean scaleImage;

    /**
     * Create a BackgroundPanel with a background image
     * @param backgroundImage The BufferedImage to use as background
     * @param scaleImage Whether to scale the image to fit the panel
     */
    public BackgroundPanel(BufferedImage backgroundImage, boolean scaleImage) {
        this.backgroundImage = backgroundImage;
        this.scaleImage = scaleImage;
        this.setOpaque(true);
    }

    /**
     * Set a new background image for the panel
     * @param image The new BufferedImage to use as background
     */
    public void setBackgroundImage(BufferedImage image) {
        this.backgroundImage = image;
        repaint(); 
    }

    /**
     * Paint the background image on the panel
     * @param g The Graphics object to draw on
     */
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        if (backgroundImage != null) {
            Graphics2D g2d = (Graphics2D) g;
            g2d.setRenderingHint(RenderingHints.KEY_INTERPOLATION, 
                                RenderingHints.VALUE_INTERPOLATION_BICUBIC);
            
            if (scaleImage) {
                // Scale image to fit panel
                g2d.drawImage(backgroundImage, 0, 0, getWidth(), getHeight(), this);
            } else {
                
                // Center the image horizontally and vertically
                int x = (getWidth() - backgroundImage.getWidth()) / 2;
                int y = (getHeight() - backgroundImage.getHeight()) / 2;
                g2d.drawImage(backgroundImage, x, y, this); //draw the image
            }
        }
    }
}
