package screens;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import models.WordDatabase;
import controller.GameEngine;

//This class handles the zombie animations of level 2
public class ZombiePanelLevel2 extends JPanel implements ActionListener, TypingAwareZombiePanel {

    final int PANEL_HEIGHT = 500;
    final int PANEL_WIDTH = 500;

    ImageIcon zombie1Icon = PlayerScreenIconLoader.loadScaled(100, 100, "zombie1.png");

    private Timer timer;       // For movement and repaint
    private Timer spawnTimer;  // For spawning new zombies
    private double yVelocity = 1.5; // downward speed
    private GameEngine gameEngine;
    private String currentTypedText = "";

    private ArrayList<Zombie> zombies = new ArrayList<>();
    private WordDatabase db = new WordDatabase(); // single instance

    public ZombiePanelLevel2(GameEngine gameEngine) {
        this.gameEngine = gameEngine;
        this.setPreferredSize(new Dimension(PANEL_WIDTH, PANEL_HEIGHT));
        this.setOpaque(false); // Transparent background so level background shows through

        // Load word database once
        db.loadDatabase();

        // Spawn the first zombie immediately
        spawnZombie();

        // Timer for smooth movement (~33 FPS)
        timer = new Timer(30, this);
        timer.start();

        // Timer to spawn new zombies every 5 seconds
        spawnTimer = new Timer(5000, e -> spawnZombie());
        spawnTimer.start();
    }

    // Inner class representing a zombie
    class Zombie {
        int x, y;
        String word;

        public Zombie(int x, int y, String word) {
            this.x = x;
            this.y = y;
            this.word = word;
        }
    }

    // Spawn a new zombie at random horizontal position
    public void spawnZombie() {
        int x = (int) (Math.random() * (PANEL_WIDTH - zombie1Icon.getIconWidth()));
        int y = 0; // spawn at top

        int[] wordLengthRange = GameEngine.getWordLengthRange();
        String word = db.getRandomWord(2, wordLengthRange[0], wordLengthRange[1]); // get word from DB based on level
        if (word == null) word = "???"; // fallback
        Zombie tmpZombie = new Zombie(x, y, word);
        zombies.add(tmpZombie);
        gameEngine.spawnZombie(word);
    }


    @Override
    public void setCurrentTypedText(String text) {
        currentTypedText = text == null ? "" : text;
        repaint();
    }

    public void removeZombieByWord(String word) {
        for (int i = zombies.size() - 1; i >= 0; i--) {
            if (zombies.get(i).word.equalsIgnoreCase(word)) {
                zombies.remove(i);
                break;
            }
        }
        repaint();
    }

    @Override
    public void clearAllZombies() {
        zombies.clear();
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        Graphics2D g2d = (Graphics2D) g;
        g2d.setFont(new Font("Courier New", Font.BOLD, 16));
        g2d.setColor(Color.WHITE);

        for (Zombie z : zombies) {
            // Draw zombie
            g2d.drawImage(zombie1Icon.getImage(), z.x, z.y, null);

            // Draw the word centered above the zombie
            FontMetrics fm = g2d.getFontMetrics();
            int wordWidth = fm.stringWidth(z.word);
            int wordX = z.x + (zombie1Icon.getIconWidth() - wordWidth) / 2;
            int wordY = z.y - 5; // above the zombie
            WordHighlightRenderer.drawHighlightedWord(g2d, z.word, wordX, wordY, currentTypedText);
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        // Move zombies down
        for (int i = zombies.size() - 1; i >= 0; i--) {
            Zombie z = zombies.get(i);
            z.y += yVelocity;

            // Remove if reaches shore and lose a life
            if (z.y >= PANEL_HEIGHT - 60) {
                gameEngine.removeZombieByWord(z.word);
                zombies.remove(i);
                gameEngine.removeLife();
            }
            // Remove if off-screen
            else if (z.y >= PANEL_HEIGHT) {
                zombies.remove(i);
            }
        }

        repaint();
    }
}