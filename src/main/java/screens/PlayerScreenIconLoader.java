package screens;

import javax.imageio.ImageIO;
import javax.swing.ImageIcon;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.InputStream;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Shared icon loader for PlayerScreen views.
 * Keeps resource access centralized and prevents repeated scaling work.
 * Uses ImageIO with InputStream for reliable transparency and stream cleanup.
 * Method taken from Claude.ai conversation: https://claude.ai/share/c9bed51a-6d2a-4cb4-b21d-235acb2dda11 
 * @author Fatima Bala, with contributions from Claude.ai
 * @version 2.0
 */
public final class PlayerScreenIconLoader {
    /** Singleton instance for static access and caching */
    private static final PlayerScreenIconLoader INSTANCE = new PlayerScreenIconLoader();
    
    /** Thread-safe map to store and cache the loaded and scaled icons */
    private final Map<String, BufferedImage> icons = new ConcurrentHashMap<>();
    /** The target width for scaled icons */
    private final int targetW;
    /** The target height for scaled icons */
    private final int targetH;

    /** Default constructor that sets default dimensions */
    public PlayerScreenIconLoader() {
        this(64, 64);
    }
    
    /** Constructor that allows for custom target width and height for the icons
     * @param targetW The target width for the scaled icons
     * @param targetH The target height for the scaled icons
     */
    public PlayerScreenIconLoader(int targetW, int targetH) {
        this.targetW = targetW;
        this.targetH = targetH;
    }
    
    /**
     * Static method for loading and scaling icons from resources/sprites.
     * Caches results to avoid repeated scaling work.
     * 
     * @param width target width in pixels
     * @param height target height in pixels
     * @param filename sprite filename (e.g., "zombie1.png")
     * @return ImageIcon with scaled BufferedImage, or empty ImageIcon if load fails
     */
    public static ImageIcon loadScaled(int width, int height, String filename) {
        PlayerScreenIconLoader loader = new PlayerScreenIconLoader(width, height);
        BufferedImage img = loader.load(filename);
        
        if (img == null) {
            System.err.println("Warning: Failed to load " + filename);
            return new ImageIcon();
        }
        
        return new ImageIcon(img);
    }

    /** Loads an icon by filename, scaling it to the target dimensions if necessary
     * @param filename The name of the icon file to load (relative to the resources/data/sprites directory)
     * @return A BufferedImage of the loaded and scaled icon, or null if loading fails
     */
    public BufferedImage load(String filename) {
        return icons.computeIfAbsent(filename, this::loadAndScale); // Load and cache the icon if not already loaded
    }
    /** Static helper method to load and scale an icon, returning it as an ImageIcon
     * @param filename The name of the icon file to load (relative to the resources/data/sprites directory)
     * @return An ImageIcon of the loaded and scaled icon, or null if loading fails
     */
    private BufferedImage loadAndScale(String filename) {
        BufferedImage src = readFromResources(filename);
        if (src == null) return null;
        return scaleNearest(src, targetW, targetH);
    }
    /** Reads an image from the resources directory
     * @param filename The name of the image file to read (relative to the resources/sprites directory)
     * @return A BufferedImage of the loaded image, or null if loading fails
     */
    private BufferedImage readFromResources(String filename) {
        String path = "/sprites/" + filename;
        try (InputStream in = PlayerScreenIconLoader.class.getResourceAsStream(path)) {
            return (in == null) ? null : ImageIO.read(in);
        } catch (Exception e) {
            System.err.println("Failed to load " + path);
            return null;
        }
    }
    /**
     * Scales a BufferedImage to the specified width and height using nearest neighbor interpolation.
     * @param src The source BufferedImage to scale
     * @param w The target width for the scaled image
     * @param h The target height for the scaled image
     * @return A new BufferedImage that is the scaled version of the source image
     */
    private static BufferedImage scaleNearest(BufferedImage src, int w, int h) {
        if (src.getWidth() == w && src.getHeight() == h) return src;
        BufferedImage dst = new BufferedImage(w, h, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g2 = dst.createGraphics();
        g2.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_NEAREST_NEIGHBOR);
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_OFF);
        g2.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_SPEED);
        g2.drawImage(src, 0, 0, w, h, null);
        g2.dispose();
        return dst;
    }

}