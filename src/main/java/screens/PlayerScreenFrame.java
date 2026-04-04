package screens;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.time.chrono.JapaneseChronology;

import controller.GameEngine;
import models.Zombie;

public class PlayerScreenFrame extends JFrame {
    private JPanel topPanel; //Panel for the header and title
    private JPanel typingBox; //Panel for the typing box
    private JPanel warZone;
    private GameEngine gameEngine = new GameEngine();


    public PlayerScreenFrame(JLabel titleLabel, JPanel zombiePanel, int levelNumber) {
        //Some default layouts of the player screens
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setResizable(true);

        //Initialize game engine
        gameEngine.setCurrentLevel(1);
        gameEngine.startGame(); // starts countdown and WPM timers
       
        //Logo of the window
        ImageIcon logo = new ImageIcon("Images/zombie1.png");
        this.setIconImage(logo.getImage());

        this.getContentPane().setBackground(Color.BLUE); //window colour

        this.setLayout(new BorderLayout()); //Set a layout
        
        //Add the title and header panel
        this.addToTopPanel(titleLabel);
        this.add(topPanel, BorderLayout.NORTH);

       // Wrap the zombie panel in a horizontally centered container
        JPanel centerWrapper = new JPanel(new FlowLayout(FlowLayout.CENTER));
        centerWrapper.setBackground(Color.BLUE); // match background
        centerWrapper.add(zombiePanel);

         // Now add the wrapper to the frame instead of the raw zombie panel
        warZone = addWarZone(centerWrapper);
        this.add(warZone, BorderLayout.CENTER);

        //Add the typing box panel
        JPanel typingBoxPanel = addTypingBoxPanel();
        this.add(typingBoxPanel, BorderLayout.SOUTH);

        JPanel textPanel = new JPanel(new FlowLayout());
        JLabel typedText = new JLabel("");
        textPanel.add(typedText);

        typingBoxPanel.add(textPanel, BorderLayout.SOUTH);


        this.pack();
        this.setVisible(true);

    }

    //Method to add a panel for level title and header
    public void addToTopPanel(JLabel titleLabel){
    topPanel = new JPanel(new BorderLayout());
    topPanel.setBackground(Color.BLUE);

    // Header goes at the TOP, not CENTER
    PlayerScreenHeaderLabel header = new PlayerScreenHeaderLabel(titleLabel, gameEngine);
    topPanel.add(header, BorderLayout.NORTH);

    // Exit button on the right
    RoundedButton exitButton = new RoundedButton(255, 255, 255);
    exitButton.setPreferredSize(new Dimension(100, 50));
    exitButton.setText("EXIT");
    exitButton.addActionListener(e -> {
        gameEngine.stopGame();
        dispose();
    });

    JPanel rightPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
    rightPanel.setOpaque(false);
    rightPanel.add(exitButton);

    topPanel.add(rightPanel, BorderLayout.EAST);
}

    //Method to add a panel that will be the container for the zombies and the shooter (war zone)
        public JPanel addWarZone(JPanel zombiePanel) {
    JPanel warPanel = new JPanel(new BorderLayout());
    warPanel.setBackground(Color.BLUE);

    JLabel shooterLabel = new JLabel();
    PlayerScreenShooterLabel shooter = new PlayerScreenShooterLabel();
    shooterLabel.setIcon(shooter.getShooterIcon());
    shooterLabel.setHorizontalAlignment(JLabel.CENTER);

    warPanel.add(zombiePanel, BorderLayout.CENTER); 
    warPanel.add(shooterLabel, BorderLayout.SOUTH);

    return warPanel;
}

        //Method to add to the war zone
    public void addToWarZone(JLabel label) {
        warZone.add(label);
    }

    //Panel that will have the typing box
    public JPanel addTypingBoxPanel() {
        //Panel that will position the typing box
        JPanel bottomPanel = new JPanel();
        bottomPanel.setBackground(Color.BLUE);
        bottomPanel.setPreferredSize(new Dimension(1000, 300));
        bottomPanel.setLayout(new BorderLayout());

        //Empty panels to help push around the typing box
        //Side
        JPanel emptySidePanel = new JPanel();
        emptySidePanel.setBackground(Color.BLUE);
        emptySidePanel.setPreferredSize(new Dimension(100,200));
        bottomPanel.add(emptySidePanel, BorderLayout.WEST);

        //Bottom
        JPanel emptyBottomPanel = new JPanel();
        emptyBottomPanel.setBackground(Color.BLUE);
        emptyBottomPanel.setPreferredSize(new Dimension(1000, 25));
        bottomPanel.add(emptyBottomPanel, BorderLayout.SOUTH);

        //Center
        JPanel emptyCenterPanel = new JPanel();
        emptyCenterPanel.setBackground(Color.BLUE);
        emptyCenterPanel.setLayout(new FlowLayout(FlowLayout.LEFT, 0, 70));
        bottomPanel.add(emptyCenterPanel, BorderLayout.CENTER);

        RoundedPanel typingBox = new RoundedPanel();
        typingBox.setPreferredSize(new Dimension(250, 150));
        emptyCenterPanel.add(typingBox);
        
        //Text that the player is currently typing
        typingBox.setPreferredSize(new Dimension(250, 150));
        typingBox.setLayout(new BoxLayout(typingBox, BoxLayout.Y_AXIS));
        
        JLabel typedText = new JLabel("");
        
        typedText.setAlignmentX(Component.CENTER_ALIGNMENT);
        typingBox.add(typedText);
        JTextField inputField = new JTextField(20);
        inputField.setMaximumSize(inputField.getPreferredSize());
        inputField.setAlignmentX(Component.CENTER_ALIGNMENT);
        typingBox.add(inputField);

        inputField.addKeyListener(new KeyAdapter() {
            boolean zombieSelected = false;
            Zombie selectedZombie;
            int currentLetterPosition = 0;
            public void keyReleased(KeyEvent e) {
                String text = inputField.getText();
                if (e.getKeyCode() == KeyEvent.VK_BACK_SPACE) {
                    // Do nothing
                } else if(zombieSelected == true){
                    if(text.toCharArray()[currentLetterPosition] != selectedZombie.getWord().toCharArray()[currentLetterPosition]){
                        gameEngine.setErrorCount(gameEngine.getErrorCount() + 1);
                        gameEngine.setTotalTyped(gameEngine.getTotalTyped() + 1);
                    } 
                    gameEngine.setTotalTyped(gameEngine.getTotalTyped() + 1);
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
                            gameEngine.removeZombie(selectedZombie);
                            gameEngine.addScore(25 * selectedZombie.getWord().length());
                        }
                        zombieSelected = false;
                        selectedZombie = null;
                        currentLetterPosition = 0;
                        text = "";
                        inputField.setText("");
                        typedText.setText("");
                        gameEngine.stopTyping();
                    }
                    currentLetterPosition += 1;
                } else {
                    boolean foundWord = false;
                    String targetText = "";
                    for (Zombie zombie : gameEngine.getActiveZombies()) {
                        if(text.toCharArray()[0] == zombie.getWord().toCharArray()[0]){
                            zombie.setIsFocused(true);
                            targetText = zombie.getWord();
                            typedText.setText(zombie.getWord());
                            zombieSelected = true;
                            foundWord = true;
                            currentLetterPosition = 1;
                            selectedZombie = zombie;
                            gameEngine.setTotalTyped(gameEngine.getTotalTyped() + 1);
                            gameEngine.startTyping();
                            break;
                        }
                    }
                    if (foundWord == false) {
                        gameEngine.setErrorCount(gameEngine.getErrorCount() + 1);
                        inputField.setText("");
                        typedText.setText("");
                        text = "";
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

