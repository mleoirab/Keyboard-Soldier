package screens;

import javax.swing.*;
import java.awt.event.*;
import java.awt.*;
import controller.ScreenManager;
import controller.SoundManager;
import java.awt.Container;


/**
 * Main Menu Panel for Keyboard Soldier that provides navigation to login, high scores, tutorial, parental controls, and exit options.
 * @author Fatima Bala
 * @version 1.0
 */
public class Menu extends JPanel {
    /** The screen manager for handling screen transitions. */
    private ScreenManager app;
    /** Button to navigate to the login screen. */
    private RoundedButton loginButton;
    /** Button to navigate to the high scores screen. */
    private RoundedButton highScoresButton;
    /** Button to navigate to the tutorial screen. */
    private RoundedButton tutorialButton;
    /** Button to navigate to the parental controls screen. */
    private RoundedButton parentalControlsButton;
    /** Button to exit the game. */
    private RoundedButton exitButton;

    /* Constructor for the Menu screen.
     * @param app The screen manager for handling screen transitions.
     */
    public Menu(ScreenManager app) {
        this.app = app;
        this.setupUI();
    }
    /* Sets up the UI components for the menu screen, including title, credits, graphical representation, buttons, and keybinds. */
    private void setupUI() {
        
        this.setLayout(new BorderLayout());
        this.setBackground(Color.BLUE);
        
        //Set up title and credits
        this.add(getTopPanel(), BorderLayout.NORTH);

        //Set up center for graphical representation and buttons
        this.add(getCenterPanel(), BorderLayout.CENTER);
        
    }
    /* Helper method to create the top panel containing the game title and credits
        * @return JPanel containing the title and credits
        */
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
    
    /* Helper method to create the center panel containing the graphical representation and navigation buttons
        * @return JPanel containing the graphical representation and buttons
        */
    public JPanel getCenterPanel() {
        JPanel centerPanel = new JPanel(new BorderLayout());
        centerPanel.setOpaque(false);

        // Image panel for graphical representation
        JPanel graphicalRepresentation = new JPanel();
        graphicalRepresentation.setOpaque(false);
        graphicalRepresentation.setBorder(BorderFactory.createEmptyBorder(20, 0, 30, 0));

        ImageIcon zombie1Icon = PlayerScreenIconLoader.loadScaled(150, 200, "zombie1.png");
        JLabel imageLabel = new JLabel(zombie1Icon);
        imageLabel.setHorizontalAlignment(JLabel.CENTER);
        graphicalRepresentation.add(imageLabel);
        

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
            new TutorialScreen1(app);
            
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

    //this section for keybinds is taken from this ai conversation: https://claude.ai/share/39cecd06-c9f9-4a72-a034-bc2f3a554376
    // Keybinds
    InputMap inputMap = getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW);
    ActionMap actionMap = getActionMap();

        // Ctrl+L for Login
        inputMap.put(KeyStroke.getKeyStroke(KeyEvent.VK_L, InputEvent.CTRL_DOWN_MASK), "login");
            actionMap.put("login", new AbstractAction() {
            public void actionPerformed(ActionEvent e) {
            app.showScreen(ScreenManager.LOGIN);
            }
        });

        // Ctrl+H for High Scores
        inputMap.put(KeyStroke.getKeyStroke(KeyEvent.VK_H, InputEvent.CTRL_DOWN_MASK), "highscores");
            actionMap.put("highscores", new AbstractAction() {
            public void actionPerformed(ActionEvent e) {
            app.showScreen(ScreenManager.LEADERBOARD);
                }
        });

        // Ctrl+P for Parental Controls
        inputMap.put(KeyStroke.getKeyStroke(KeyEvent.VK_P, InputEvent.CTRL_DOWN_MASK), "parental");
            actionMap.put("parental", new AbstractAction() {
            public void actionPerformed(ActionEvent e) {
            app.showScreen(ScreenManager.PARENTAL);
            }
        });

        // Ctrl+Q to Exit
        inputMap.put(KeyStroke.getKeyStroke(KeyEvent.VK_Q, InputEvent.CTRL_DOWN_MASK), "exit");
            actionMap.put("exit", new AbstractAction() {
            public void actionPerformed(ActionEvent e) {
            System.exit(0);
            }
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

               public static void main(String[] args) {
            new Menu(new ScreenManager());
        }

}