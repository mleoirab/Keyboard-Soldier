package screens;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import models.WordDatabase;
import controller.GameEngine;

//This class handles the zombie animations of level 4
public class ZombiePanelLevel4 extends JPanel implements ActionListener, TypingAwareZombiePanel {

    final int PANEL_HEIGHT = 500;
    final int PANEL_WIDTH = 500;

    ImageIcon zombie1Icon = PlayerScreenIconLoader.loadScaled(100, 100, "zombie1.png");
    ImageIcon zombie2Icon = PlayerScreenIconLoader.loadScaled(100, 100, "zombie2.png");

    private Timer timer;       // For movement and repaint
    private Timer spawnTimer1;  // For spawning new zombies
    private Timer spawnTimer2;  // For spawning new zombies
    private double y1Velocity = 1.3; // downward speed of zombie 1
    private double y2Velocity = 1.6; // downward speed of zombie 2
    private GameEngine gameEngine;
    private String currentTypedText = "";

    private ArrayList<Zombie1> zombies1 = new ArrayList<>();
    private ArrayList<Zombie2> zombies2 = new ArrayList<>();

    private WordDatabase db = new WordDatabase(); // single instance

    public ZombiePanelLevel4(GameEngine gameEngine) {
        this.gameEngine = gameEngine;
        this.setPreferredSize(new Dimension(PANEL_WIDTH, PANEL_HEIGHT));
        this.setOpaque(false); // Transparent background so level background shows through

        // Load word database once
        db.loadDatabase();

        // Spawn the first zombie immediately
        spawnZombie1();

        
        // Timer for smooth movement (~33 FPS)
        timer = new Timer(30, this);
        timer.start();


        // Timer to spawn new zombies every 5 seconds
        spawnTimer1 = new Timer(5000, e -> {
                spawnZombie1();
        });
        spawnTimer1.start();

        // Timer to spawn a new zombie 1 every 5 seconds
        spawnTimer2 = new Timer(5000, e -> {
                spawnZombie2();
        });
        spawnTimer2.start();
    }

    // Inner class representing a zombie 1
    class Zombie1 {
        int x, y;
        String word;

        public Zombie1(int x, int y, String word) {
            this.x = x;
            this.y = y;
            this.word = word;
        }
    }


    // Inner class representing a zombie 2
    class Zombie2 {
        int x, y;
        String word;

        public Zombie2(int x, int y, String word) {
            this.x = x;
            this.y = y;
            this.word = word;
        }
    }

    // Spawn a new zombie 1 at random horizontal position
    public void spawnZombie1() {
        int x = (int) (Math.random() * (PANEL_WIDTH - zombie1Icon.getIconWidth()));
        int y = 0; // spawn at top

        int[] wordLengthRange = GameEngine.getWordLengthRange();
        String word = db.getRandomWord(4, wordLengthRange[0], wordLengthRange[1]); // get word from DB based on level
        if (word == null) word = "???"; // fallback
        Zombie1 tmpZombie = new Zombie1(x, y, word);
        zombies1.add(tmpZombie);
        gameEngine.spawnZombie(word);
    }

     // Spawn a new zombie 2 at random horizontal position
    public void spawnZombie2() {
        int x = (int) (Math.random() * (PANEL_WIDTH - zombie1Icon.getIconWidth()));
        int y = 0; // spawn at top

        String word = db.getRandomWord(4, 3, 10); // get word from DB
        if (word == null) word = "???"; // fallback
        Zombie2 tmpZombie = new Zombie2(x, y, word);
        zombies2.add(new Zombie2(x, y, word));
        gameEngine.spawnZombie(word);
    }


    @Override
    public void setCurrentTypedText(String text) {
        currentTypedText = text == null ? "" : text;
        repaint();
    }

    public void removeZombieByWord(String word) {
        for (int i = zombies1.size() - 1; i >= 0; i--) {
            if (zombies1.get(i).word.equalsIgnoreCase(word)) {
                zombies1.remove(i);
                break;
            }
        }
        for (int i = zombies2.size() - 1; i >= 0; i--) {
            if (zombies2.get(i).word.equalsIgnoreCase(word)) {
                zombies2.remove(i);
                break;
            }
        }
        repaint();
    }

    @Override
    public void clearAllZombies() {
        zombies1.clear();
        zombies2.clear();
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        Graphics2D g2d = (Graphics2D) g;
        g2d.setFont(new Font("Courier New", Font.BOLD, 16));
        g2d.setColor(Color.WHITE);

        for (Zombie1 z : zombies1) {
            // Draw zombie
            g2d.drawImage(zombie1Icon.getImage(), z.x, z.y, null);

            // Draw the word centered above the zombie
            FontMetrics fm = g2d.getFontMetrics();
            int wordWidth = fm.stringWidth(z.word);
            int wordX = z.x + (zombie1Icon.getIconWidth() - wordWidth) / 2;
            int wordY = z.y - 5; // above the zombie
            WordHighlightRenderer.drawHighlightedWord(g2d, z.word, wordX, wordY, currentTypedText);
        }

        for (Zombie2 z : zombies2) {
            g2d.drawImage(zombie2Icon.getImage(), z.x, z.y, null);

            FontMetrics fm = g2d.getFontMetrics();
            int wordWidth = fm.stringWidth(z.word);
             int wordX = z.x + (zombie2Icon.getIconWidth() - wordWidth) / 2;
            int wordY = z.y - 5;
            WordHighlightRenderer.drawHighlightedWord(g2d, z.word, wordX, wordY, currentTypedText);
}
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        // Move zombies 1 down
        for (int i = zombies1.size() - 1; i >= 0; i--) {
            Zombie1 z = zombies1.get(i);
            z.y += y1Velocity;

            // Remove if reaches shore and lose a life
            if (z.y >= PANEL_HEIGHT - 60) {
                gameEngine.removeZombieByWord(z.word);
                zombies1.remove(i);
                gameEngine.removeLife();
            }
            // Remove if off-screen
            else if (z.y >= PANEL_HEIGHT) {
                zombies1.remove(i);
            }
        }

        // Move zombies 2 down
        for (int i = zombies2.size() - 1; i >= 0; i--) {
            Zombie2 z = zombies2.get(i);
            z.y += y2Velocity;

            // Remove if reaches shore and lose a life
            if (z.y >= PANEL_HEIGHT - 60) {
                gameEngine.removeZombieByWord(z.word);
                zombies2.remove(i);
                gameEngine.removeLife();
            }
            // Remove if off-screen
            else if (z.y >= PANEL_HEIGHT) {
                zombies2.remove(i);
            }
        }

        repaint();
    }
}