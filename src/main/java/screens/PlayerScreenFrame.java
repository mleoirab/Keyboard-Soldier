package screens;

import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.image.BufferedImage;

import controller.GameEngine;
import models.Zombie;

public class PlayerScreenFrame extends JFrame {
    private JPanel topPanel; //Panel for the header and title
    private JPanel warZone;
    private GameEngine gameEngine;
    private int levelNumber;
    private TypingAwareZombiePanel zombiePanel; // To communicate typed text for highlighting


    public PlayerScreenFrame(JLabel titleLabel, JPanel zombiePanel, int levelNumber, GameEngine gameEngine) {
        this.gameEngine = gameEngine;
        //Some default layouts of the player screens
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setResizable(true);
        this.levelNumber = levelNumber;
        
        // Store the zombie panel if it implements TypingAwareZombiePanel
        if (zombiePanel instanceof TypingAwareZombiePanel) {
            this.zombiePanel = (TypingAwareZombiePanel) zombiePanel;
        }

        //Initialize game engine
        gameEngine.setCurrentLevel(levelNumber);
        GameEngine.startGame(); // starts countdown and WPM timers
    
        //Logo of the window
        ImageIcon logo = new ImageIcon("/sprites/zombie1.png");
        this.setIconImage(logo.getImage());

        this.getContentPane().setBackground(Color.BLUE); //window colour

        this.setLayout(new BorderLayout()); //Set a layout
        this.addToTopPanel(titleLabel);

        //Add the title and header panel
        this.add(topPanel, BorderLayout.NORTH);

       // Wrap the zombie panel in a horizontally centered container with transparent background
        JPanel centerWrapper = new JPanel(new FlowLayout(FlowLayout.CENTER));
        centerWrapper.setOpaque(false); // Transparent so background shows through
        centerWrapper.add(zombiePanel);

         // Now add the wrapper to the frame instead of the raw zombie panel
        warZone = addWarZone(centerWrapper, levelNumber);
        this.add(warZone, BorderLayout.CENTER);

        //Add the typing box panel
        this.add(addTypingBoxPanel(), BorderLayout.SOUTH);

        this.pack();
        this.setVisible(true);

        // Start a timer to check for game over
        Timer gameOverCheckTimer = new Timer(500, e -> {
            if (gameEngine.isGameOver()) {
                // Dispose of the current frame
                this.dispose();
                
                // Show the game over screen
                JFrame gameOverFrame = new JFrame("Game Over");
                GameOverScreen gameOverScreen = new GameOverScreen(gameEngine, gameEngine.getActivePlayer(), levelNumber, false);
                gameOverFrame.add(gameOverScreen);
                gameOverFrame.setSize(1000, 700);
                gameOverFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
                gameOverFrame.setLocationRelativeTo(null);
                gameOverFrame.setVisible(true);
                
                // Stop the timer
                ((Timer) e.getSource()).stop();
            }
        });
        gameOverCheckTimer.start();

    }

    //Method to add a panel for level title and header
    public void addToTopPanel(JLabel titleLabel){
        topPanel = new PlayerScreenHeaderLabel(titleLabel, gameEngine);

    }
    /**
     * Adds the background image to the zombie panel
     * Logic modified by Gemini on Apr 3, 2026 to integrate background image in war zone properly
     */
    public JPanel addWarZone(JPanel zombiePanel, int levelNumber) {
        
        BufferedImage backgroundImage = BackgroundGenerator.getBackgroundForLevel(levelNumber, 1000, 500);
        
        // Create the warPanel with background image
        BackgroundPanel warPanel = new BackgroundPanel(backgroundImage, true);
        warPanel.setLayout(new BorderLayout());

        JLabel shooterLabel = new JLabel();
        ImageIcon shooterIcon = new ImageIcon("/sprites/editedUFO.png");
        shooterLabel.setIcon(shooterIcon);
        shooterLabel.setHorizontalAlignment(JLabel.CENTER);
        
        // Make zombie panel transparent so background shows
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

    //Panel that will have the typing box
    public JPanel addTypingBoxPanel() {
    JPanel bottomPanel = new JPanel();
    //Panel that will position the typing box
    bottomPanel.setBackground(Color.BLUE);
    bottomPanel.setPreferredSize(new Dimension(1000, 120));
    bottomPanel.setLayout(new BorderLayout());

    // Side padding
    JPanel emptySidePanel = new JPanel();
    emptySidePanel.setBackground(Color.BLUE);
    emptySidePanel.setPreferredSize(new Dimension(100, 80));
    bottomPanel.add(emptySidePanel, BorderLayout.WEST);

    // Bottom padding
    JPanel emptyBottomPanel = new JPanel();
    emptyBottomPanel.setBackground(Color.BLUE);
    emptyBottomPanel.setPreferredSize(new Dimension(1000, 15));
    bottomPanel.add(emptyBottomPanel, BorderLayout.SOUTH);

    // Center — typing box sits here
    JPanel emptyCenterPanel = new JPanel();
    emptyCenterPanel.setBackground(Color.BLUE);
    emptyCenterPanel.setLayout(new FlowLayout(FlowLayout.LEFT, 0, 15));
    bottomPanel.add(emptyCenterPanel, BorderLayout.CENTER);

    // Typing box — short, white, rounded
    RoundedPanel typingBox = new RoundedPanel();
    typingBox.setPreferredSize(new Dimension(350, 55));
    typingBox.setBackground(Color.WHITE);
    typingBox.setLayout(new BoxLayout(typingBox, BoxLayout.X_AXIS));
    typingBox.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));

    // Prompt label inside the box
    JLabel promptLabel = new JLabel("TYPE: ");
    promptLabel.setFont(new Font("Courier New", Font.BOLD, 16));
    promptLabel.setForeground(Color.DARK_GRAY);

    // Input field — transparent so box background shows through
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
    
    // Text that the player is currently typing
    JLabel typedText = new JLabel("");
    

        inputField.addKeyListener(new KeyAdapter() {
            boolean zombieSelected = false;
            Zombie selectedZombie;
            int currentLetterPosition = 0;
            public void keyReleased(KeyEvent e) {
                String text = inputField.getText();
                
                // Update word highlighting in the zombie panel
                if (PlayerScreenFrame.this.zombiePanel != null) {
                    PlayerScreenFrame.this.zombiePanel.setCurrentTypedText(text);
                }
                
                // Ignore empty input
                if (text.isEmpty()) {
                    return;
                }
                
                if (e.getKeyCode() == KeyEvent.VK_BACK_SPACE) {
                    // Do nothing
                } else if(zombieSelected == true){
                    // Check bounds before accessing character arrays
                    if (currentLetterPosition < text.length() && currentLetterPosition < selectedZombie.getWord().length()) {
                        if(text.toCharArray()[currentLetterPosition] != selectedZombie.getWord().toCharArray()[currentLetterPosition]){ 
                            gameEngine.setErrorCount(gameEngine.getErrorCount() + 1);
                            gameEngine.setTotalTyped(gameEngine.getTotalTyped() + 1);
                        } 
                        gameEngine.setTotalTyped(gameEngine.getTotalTyped() + 1);
                    }
                    if(text.length() == selectedZombie.getWord().length()){
                        boolean wasCorrect = true;
                        for (int i = 0; i < text.length(); i++) {
                            if(text.toCharArray()[i] != selectedZombie.getWord().toCharArray()[i]){
                                wasCorrect = false;
                            }
                        }
                        if(!wasCorrect){
                            gameEngine.setErrorCount(gameEngine.getErrorCount() + 1);
                            gameEngine.setHp(gameEngine.getHp() - 1);
                            if(gameEngine.getHp() <= 0){
                                gameEngine.gameOver();
                            }
                        } else {
                            zombiePanelRef.removeZombieByWord(selectedZombie.getWord());
                            gameEngine.removeZombie(selectedZombie);
                            gameEngine.addScore(25 * selectedZombie.getWord().length());
                            // Remove from zombie panel display
                            if (PlayerScreenFrame.this.zombiePanel != null) {
                                PlayerScreenFrame.this.zombiePanel.removeZombieByWord(selectedZombie.getWord());
                            }
                        }
                        zombieSelected = false;
                        selectedZombie = null;
                        currentLetterPosition = 0;
                        text = "";
                        inputField.setText("");
                        typedText.setText("");
                        GameEngine.stopTyping();
                    }
                    currentLetterPosition += 1;
                } else {
                    boolean foundWord = false;
                    for (Zombie zombie : gameEngine.getActiveZombies()) {
                        if (text.length() > 0 && zombie.getWord().length() > 0 && text.toCharArray()[0] == zombie.getWord().toCharArray()[0]) {
                            zombie.setIsFocused(true);
                            typedText.setText(zombie.getWord());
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
                        typedText.setText("");
                    }
                }
            }
        });

        return bottomPanel;
    }

    public JPanel getWarZone(JPanel warZone) {
         return warZone;
    }



}

