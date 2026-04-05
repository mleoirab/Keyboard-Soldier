package screens;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.image.BufferedImage;

import controller.GameEngine;
import controller.SoundManager;
import models.Zombie;

/* A class representing the main game frame for the player screen. 
 * @author Fatima Bala, Miracle
 * @version 1.0
 */
public class PlayerScreenFrame extends JFrame {
    private JPanel topPanel; // Panel for the header and title
    private JPanel warZone;
    private GameEngine gameEngine;
    private int levelNumber;
    private TypingAwareZombiePanel zombiePanel; 

    public PlayerScreenFrame(JLabel titleLabel, JPanel zombiePanel, int levelNumber, GameEngine gameEngine) {
        this.gameEngine = gameEngine;
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setResizable(true);
        this.levelNumber = levelNumber;
        
        if (zombiePanel instanceof TypingAwareZombiePanel) {
            this.zombiePanel = (TypingAwareZombiePanel) zombiePanel;
        }

        GameEngine.startGame(); 
    
        ImageIcon logo = new ImageIcon("/sprites/zombie1.png");
        this.setIconImage(logo.getImage());

        this.getContentPane().setBackground(Color.BLUE); 
        this.setLayout(new BorderLayout()); 

        // Logic to add title and header with the Exit button
        this.addToTopPanel(titleLabel);
        this.add(topPanel, BorderLayout.NORTH);

        // Wrap the zombie panel in a horizontally centered container
        JPanel centerWrapper = new JPanel(new FlowLayout(FlowLayout.CENTER));
        centerWrapper.setOpaque(false); 
        centerWrapper.add(zombiePanel);

        // Merged: Use the level-specific background generator
        warZone = addWarZone(centerWrapper, levelNumber);
        this.add(warZone, BorderLayout.CENTER);

        this.add(addTypingBoxPanel(), BorderLayout.SOUTH);

        this.pack();
        this.setVisible(true);

        Timer gameOverCheckTimer = new Timer(500, e -> {
            if (gameEngine.isGameOver()) {
                // Stop timer to prevent multiple dispose calls
                ((Timer) e.getSource()).stop();
                
                // Only dispose if frame is still showing
                if (PlayerScreenFrame.this.isVisible()) {
                    PlayerScreenFrame.this.dispose();
                    JFrame gameOverFrame = new JFrame("Game Over");
                    // Determine if level was completed by checking if all zombies are cleared
                    boolean levelCompleted = gameEngine.isLevelCompleted();
                    GameOverScreen gameOverScreen = new GameOverScreen(gameEngine, gameEngine.getActivePlayer(), levelNumber, levelCompleted);
                    gameOverFrame.add(gameOverScreen);
                    gameOverFrame.setSize(1000, 700);
                    gameOverFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
                    gameOverFrame.setLocationRelativeTo(null);
                    gameOverFrame.setVisible(true);
                }
            }
        });
        gameOverCheckTimer.start();
    }

    // Keeps your Exit button and Header layout
    public void addToTopPanel(JLabel titleLabel) {
        topPanel = new JPanel(new BorderLayout());
        topPanel.setBackground(Color.BLUE);

        PlayerScreenHeaderLabel header = new PlayerScreenHeaderLabel(titleLabel, gameEngine);
        header.setZombiePanel(this.zombiePanel);
        topPanel.add(header, BorderLayout.NORTH);

        RoundedButton exitButton = new RoundedButton(255, 255, 255);
        exitButton.setPreferredSize(new Dimension(100, 50));
        exitButton.setText("EXIT");
        exitButton.addActionListener(e -> {
            gameEngine.stopGame();
            PlayerScreenFrame.this.dispose();
        });

        JPanel rightPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        rightPanel.setOpaque(false);
        rightPanel.add(exitButton);

        topPanel.add(rightPanel, BorderLayout.EAST);
    }

    // Adds the war zone background and centers the zombie panel
    public JPanel addWarZone(JPanel zombiePanel, int levelNumber) {
        BufferedImage backgroundImage = BackgroundGenerator.getBackgroundForLevel(levelNumber, 1000, 500);
        
        BackgroundPanel warPanel = new BackgroundPanel(backgroundImage, true);
        warPanel.setLayout(new BorderLayout());

        JLabel shooterLabel = new JLabel();
        ImageIcon shooterIcon = new ImageIcon("/sprites/editedUFO.png");
        shooterLabel.setIcon(shooterIcon);
        shooterLabel.setHorizontalAlignment(JLabel.CENTER);
        
        if (zombiePanel instanceof JPanel) {
            ((JPanel) zombiePanel).setOpaque(false);
        }

        warPanel.add(zombiePanel, BorderLayout.CENTER);
        warPanel.add(shooterLabel, BorderLayout.SOUTH);

        return warPanel;
    }

    public void addToWarZone(JLabel label) {
        warZone.add(label);
    }

    public JPanel addTypingBoxPanel() {
        JPanel bottomPanel = new JPanel();
        bottomPanel.setBackground(Color.BLUE);
        bottomPanel.setPreferredSize(new Dimension(1000, 120));
        bottomPanel.setLayout(new BorderLayout());

        JPanel emptySidePanel = new JPanel();
        emptySidePanel.setBackground(Color.BLUE);
        emptySidePanel.setPreferredSize(new Dimension(100, 80));
        bottomPanel.add(emptySidePanel, BorderLayout.WEST);

        JPanel emptyBottomPanel = new JPanel();
        emptyBottomPanel.setBackground(Color.BLUE);
        emptyBottomPanel.setPreferredSize(new Dimension(1000, 15));
        bottomPanel.add(emptyBottomPanel, BorderLayout.SOUTH);

        JPanel emptyCenterPanel = new JPanel();
        emptyCenterPanel.setBackground(Color.BLUE);
        emptyCenterPanel.setLayout(new FlowLayout(FlowLayout.LEFT, 0, 15));
        bottomPanel.add(emptyCenterPanel, BorderLayout.CENTER);

        RoundedPanel typingBox = new RoundedPanel();
        typingBox.setPreferredSize(new Dimension(350, 55));
        typingBox.setBackground(Color.WHITE);
        typingBox.setLayout(new BoxLayout(typingBox, BoxLayout.X_AXIS));
        typingBox.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));

        JLabel promptLabel = new JLabel("TYPE: ");
        promptLabel.setFont(new Font("Courier New", Font.BOLD, 16));
        promptLabel.setForeground(Color.DARK_GRAY);

        JTextField inputField = new JTextField(20);
        inputField.setFont(new Font("Courier New", Font.PLAIN, 16));
        inputField.setForeground(Color.BLACK);
        inputField.setBackground(Color.WHITE);
        inputField.setCaretColor(Color.BLACK);
        inputField.setBorder(BorderFactory.createEmptyBorder(0, 4, 0, 4));
        inputField.setOpaque(false);

        typingBox.add(promptLabel);
        typingBox.add(inputField);
        emptyCenterPanel.add(typingBox);
        
        JLabel typedText = new JLabel("");

        inputField.addKeyListener(new KeyAdapter() {
            boolean zombieSelected = false;
            Zombie selectedZombie;
            int currentLetterPosition = 0;

            public void keyReleased(KeyEvent e) {
                String text = inputField.getText();
                
                if (PlayerScreenFrame.this.zombiePanel != null) {
                    PlayerScreenFrame.this.zombiePanel.setCurrentTypedText(text);
                }
                
                if (text.isEmpty()) {
                    if (zombieSelected && selectedZombie != null) {
                        selectedZombie.setIsFocused(false);
                    }
                    zombieSelected = false;
                    selectedZombie = null;
                    currentLetterPosition = 0;
                    GameEngine.stopTyping();
                    return;
                }
                
                if (e.getKeyCode() == KeyEvent.VK_BACK_SPACE) {
                    // Do nothing
                } else if (zombieSelected) {
                    // Check if selected zombie is still in active zombies (it may have fallen)
                    boolean zombieStillActive = false;
                    for (Zombie z : gameEngine.getActiveZombies()) {
                        if (z.equals(selectedZombie)) {
                            zombieStillActive = true;
                            break;
                        }
                    }
                    
                    if (!zombieStillActive) {
                        // Zombie fell, reset state and treat as error
                        zombieSelected = false;
                        selectedZombie = null;
                        currentLetterPosition = 0;
                        inputField.setText("");
                        GameEngine.stopTyping();
                        return;
                    }
                    
                    if (currentLetterPosition < text.length() && currentLetterPosition < selectedZombie.getWord().length()) {
                        if (text.toCharArray()[currentLetterPosition] != selectedZombie.getWord().toCharArray()[currentLetterPosition]) { 
                            gameEngine.setErrorCount(gameEngine.getErrorCount() + 1);
                        } 
                        gameEngine.setTotalTyped(gameEngine.getTotalTyped() + 1);
                    }
                    if (text.length() == selectedZombie.getWord().length()) {
                        boolean wasCorrect = text.equalsIgnoreCase(selectedZombie.getWord());
                        if (!wasCorrect) {
                            SoundManager.playSound("wrong.wav");
                            gameEngine.setErrorCount(gameEngine.getErrorCount() + 1);
                            gameEngine.removeLife();
                        } else {
                            SoundManager.playSound("correct.wav");
                            gameEngine.removeZombie(selectedZombie);
                            gameEngine.addScore(25 * selectedZombie.getWord().length());
                            if (PlayerScreenFrame.this.zombiePanel != null) {
                                PlayerScreenFrame.this.zombiePanel.removeZombieByWord(selectedZombie.getWord());
                            }
                        }
                        zombieSelected = false;
                        selectedZombie = null;
                        currentLetterPosition = 0;
                        inputField.setText("");
                        if (PlayerScreenFrame.this.zombiePanel != null) {
                            PlayerScreenFrame.this.zombiePanel.setCurrentTypedText("");
                        }
                        GameEngine.stopTyping();
                    } else {
                        currentLetterPosition += 1;
                    }
                } else {
                    boolean foundWord = false;
                    for (Zombie zombie : gameEngine.getActiveZombies()) {
                        if (text.length() > 0 && zombie.getWord().length() > 0 && Character.toLowerCase(text.charAt(0)) == Character.toLowerCase(zombie.getWord().charAt(0))) {
                            zombie.setIsFocused(true);
                            zombieSelected = true;
                            foundWord = true;
                            currentLetterPosition = 1;
                            selectedZombie = zombie;
                            gameEngine.setTotalTyped(gameEngine.getTotalTyped() + 1);
                            GameEngine.startTyping();
                            break;
                        }
                    }
                    if (!foundWord) {
                        gameEngine.setErrorCount(gameEngine.getErrorCount() + 1);
                        inputField.setText("");
                    }
                }
            }
        });

        return bottomPanel;
    }

    public JPanel getWarZone() {
        return warZone;
    }
}