package screens;

import javax.swing.*;
import java.awt.*;
import controller.ScreenManager;
import controller.SoundManager;


/**
 * Main Menu Panel for Keyboard Soldier.
 * Follows the pattern of the Professor's Duck Demo by being a modular JPanel.
 */
public class Menu extends JPanel {

    private ScreenManager app;
    private RoundedButton loginButton;
    private RoundedButton highScoresButton;
    private RoundedButton tutorialButton;
    private RoundedButton parentalControlsButton;
    private RoundedButton exitButton;

    public Menu(ScreenManager app) {
        this.app = app;
        this.setupUI();
    }

    private void setupUI() {
        // Use BorderLayout instead of null for better resizing
        this.setLayout(new BorderLayout());
        this.setBackground(Color.BLUE); // Matches your PlayerScreenMenu

        //Set up title and credits
        this.add(getTopPanel(), BorderLayout.NORTH);

        //Set up center for graphical representation and buttons
        this.add(getCenterPanel(), BorderLayout.CENTER);
        
        }

        public JPanel getTopPanel() {
            JPanel topPanel = new JPanel(new GridLayout(3, 1));
            topPanel.setOpaque(false);

            JLabel title = new JLabel();
            title.setText("KEYBOARD SOLDIER");
            title.setFont(new Font("Courier New", Font.BOLD, 40));
            title.setForeground(Color.YELLOW);
            title.setHorizontalAlignment(JLabel.CENTER);

            JLabel credits = new JLabel();
            credits.setText("<html><center>CS 2212 - Winter 2026 - Group 42 - Created By:<br>Cheung Yu Fan, Declan Hallam, Fatima Bala, Matthew Horack and Miracle LEO-Irabor\ncreated as part of CS2212 at Western University</center></html>");
            credits.setFont(new Font("Courier New", Font.BOLD, 16));
            credits.setForeground(Color.WHITE);
            credits.setHorizontalAlignment(JLabel.CENTER);

            topPanel.add(title, BorderLayout.CENTER);
            topPanel.add(credits, BorderLayout.SOUTH);
            return topPanel;
        }
        
        public JPanel getCenterPanel() {
            JPanel centerPanel = new JPanel(new BorderLayout());
            centerPanel.setOpaque(false);

            // Image panel for graphical representation
            JPanel graphicalRepresentation = new JPanel();
            graphicalRepresentation.setOpaque(false);
            graphicalRepresentation.setBorder(BorderFactory.createEmptyBorder(20, 0, 30, 0));

            java.net.URL imgURL = getClass().getResource("/sprites/zombie1.png");
            if (imgURL != null) {
                ImageIcon originalIcon = new ImageIcon(imgURL);
                int targetHeight = 100;
                Image scaledImage = originalIcon.getImage().getScaledInstance(-1, targetHeight, Image.SCALE_SMOOTH);
                JLabel imageLabel = new JLabel(new ImageIcon(scaledImage));
                imageLabel.setHorizontalAlignment(JLabel.CENTER);
                graphicalRepresentation.add(imageLabel);
            } else {
                // Image missing 
                System.err.println("Warning: /sprites/zombie1.png not found in resources.");
            }

            // Button panel 
            JPanel buttonContainer = new JPanel(new GridLayout(5, 1, 10, 10));
            buttonContainer.setOpaque(false);
            buttonContainer.setBorder(BorderFactory.createEmptyBorder(30, 100, 30, 100));

            loginButton = new RoundedButton(160, 120, 200);
            loginButton.setPreferredSize(new Dimension(250, 60));
            loginButton.setText("LOGIN");
            loginButton.setFont(new Font("Courier New", Font.BOLD, 18));
            loginButton.addActionListener(e -> {
                SoundManager.playSound("clickButton.wav");
                app.showScreen(ScreenManager.LOGIN);
            });

            highScoresButton = new RoundedButton(160, 120, 200);
            highScoresButton.setPreferredSize(new Dimension(250, 60));
            highScoresButton.setText("HIGH SCORES");
            highScoresButton.setFont(new Font("Courier New", Font.BOLD, 18));
            highScoresButton.addActionListener(e -> {
                SoundManager.playSound("clickButton.wav");
                app.showScreen(ScreenManager.LEADERBOARD);
            });

            tutorialButton = new RoundedButton(160, 120, 200);
            tutorialButton.setPreferredSize(new Dimension(250, 60));
            tutorialButton.setText("TUTORIAL");
            tutorialButton.setFont(new Font("Courier New", Font.BOLD, 18));
            tutorialButton.addActionListener(e -> {
                SoundManager.playSound("clickButton.wav");
                app.showScreen(ScreenManager.TUTORIAL);
            });

            parentalControlsButton = new RoundedButton(160, 120, 200);
            parentalControlsButton.setPreferredSize(new Dimension(250, 60));
            parentalControlsButton.setText("PARENTAL CONTROLS");
            parentalControlsButton.setFont(new Font("Courier New", Font.BOLD, 18));
            parentalControlsButton.addActionListener(e -> {
                SoundManager.playSound("clickButton.wav");
                app.showScreen(ScreenManager.PARENTAL);
            });

            exitButton = new RoundedButton(160, 120, 200);
            exitButton.setPreferredSize(new Dimension(250, 60));
            exitButton.setText("EXIT");
            exitButton.setFont(new Font("Courier New", Font.BOLD, 18));
            exitButton.addActionListener(e -> {
                SoundManager.playSound("clickButton.wav");
                System.exit(0);
            });

            buttonContainer.add(loginButton);
            buttonContainer.add(highScoresButton);
            buttonContainer.add(tutorialButton);
            buttonContainer.add(parentalControlsButton);
            buttonContainer.add(exitButton);

            centerPanel.add(graphicalRepresentation, BorderLayout.NORTH);
            centerPanel.add(buttonContainer,BorderLayout.CENTER);

            return centerPanel;
            }

}