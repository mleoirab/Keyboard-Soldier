package screens;

import javax.swing.*;
import java.awt.*;
import controller.ScreenManager;
import controller.SoundManager;
import models.Player;
import models.ScreenPlayerDatabase;

/**
 * Login screen for the Keyboard Soldier game.
 * @author Fatima Bala
 * @version 1.0
 */
public class Login extends JPanel {
    /** The screen manager for handling screen transitions. */
    private ScreenManager app;
    /** Text field for entering the username. */
    private JTextField userText;
    /** Password field for entering the password. */
    private JPasswordField passwordText;
    /** Button to submit the login form. */
    private RoundedButton loginButton;
    /** Button to navigate to the account creation screen. */
    private RoundedButton createAccountButton;
    /** Button to exit the game. */
    private RoundedButton exitButton;
    /** Label to display login status messages. */
    private JLabel statusLabel;
    /**
     * Constructor for the Login screen.
     * @param app The screen manager for handling screen transitions.
     */
    public Login(ScreenManager app) {
        this.app = app;
        this.setUI();
    }
    /** Sets up the UI components for the login screen. */
    public void setUI() {
        this.setLayout(new BorderLayout());
        this.setBackground(Color.BLUE);

        this.add(getTopPanel(),    BorderLayout.NORTH);
        this.add(getMiddlePanel(), BorderLayout.CENTER);
    }

    /** Panel to contain game title 
     * @return JPanel containing the game title label
    */
    public JPanel getTopPanel() {
        JPanel topPanel = new JPanel();
        topPanel.setBackground(Color.BLUE);
        topPanel.setLayout(new BorderLayout());

        JLabel title = new JLabel("KEYBOARD SOLDIER");
        title.setFont(new Font("Courier New", Font.BOLD, 40));
        title.setForeground(Color.YELLOW);
        title.setHorizontalAlignment(JLabel.CENTER);

        topPanel.add(title, BorderLayout.CENTER);
        topPanel.setBorder(BorderFactory.createEmptyBorder(30, 0, 15, 0));

        return topPanel;
    }

    /** Middle panel that holds the login form and buttons 
     * @return JPanel containing the login form and buttons
     */
    public JPanel getMiddlePanel() {
        JPanel panel = new JPanel();
        panel.setBackground(Color.BLUE);
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));

        // Username row
        JPanel usernameRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        usernameRow.setBackground(Color.BLUE);
        usernameRow.setAlignmentX(Component.CENTER_ALIGNMENT);
        usernameRow.setMaximumSize(new Dimension(450, 40));

        JLabel userLabel = new JLabel("USERNAME:");
        userLabel.setFont(new Font("Courier New", Font.BOLD, 15));
        userLabel.setForeground(Color.WHITE);
        userLabel.setPreferredSize(new Dimension(110, 35));

        userText = new JTextField();
        userText.setFont(new Font("Courier New", Font.PLAIN, 15));
        userText.setPreferredSize(new Dimension(220, 35));
        userText.setBackground(new Color(230, 230, 255));
        userText.setForeground(Color.BLACK);
        userText.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(Color.YELLOW, 1),
            BorderFactory.createEmptyBorder(2, 6, 2, 6)
        ));

        usernameRow.add(userLabel);
        usernameRow.add(userText);

        // Password row
        JPanel passwordRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        passwordRow.setBackground(Color.BLUE);
        passwordRow.setAlignmentX(Component.CENTER_ALIGNMENT);
        passwordRow.setMaximumSize(new Dimension(450, 40));

        JLabel passwordLabel = new JLabel("PASSWORD:");
        passwordLabel.setFont(new Font("Courier New", Font.BOLD, 15));
        passwordLabel.setForeground(Color.WHITE);
        passwordLabel.setPreferredSize(new Dimension(110, 35));

        passwordText = new JPasswordField();
        passwordText.setFont(new Font("Courier New", Font.PLAIN, 15));
        passwordText.setPreferredSize(new Dimension(220, 35));
        passwordText.setBackground(new Color(230, 230, 255));
        passwordText.setForeground(Color.BLACK);
        passwordText.setBorder(BorderFactory.createCompoundBorder(
                                BorderFactory.createLineBorder(Color.YELLOW, 1),
                                BorderFactory.createEmptyBorder(2, 6, 2, 6)
        ));

        passwordText.addActionListener(e -> handleLogin());

        passwordRow.add(passwordLabel);
        passwordRow.add(passwordText);

        // Status label
        statusLabel = new JLabel(" ");
        statusLabel.setFont(new Font("Courier New", Font.BOLD, 13));
        statusLabel.setForeground(Color.WHITE);
        statusLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        statusLabel.setHorizontalAlignment(JLabel.CENTER);
        statusLabel.setMaximumSize(new Dimension(450, 20));

        // Buttons
        loginButton = new RoundedButton(160, 120, 200);
        loginButton.setPreferredSize(new Dimension(280, 48));
        loginButton.setMaximumSize(new Dimension(280, 48));
        loginButton.setText("LOGIN");
        loginButton.setFont(new Font("Courier New", Font.BOLD, 20));
        loginButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        loginButton.addActionListener(e -> {
            SoundManager.playSound("clickButton.wav");
            handleLogin();
        });

        createAccountButton = new RoundedButton(160, 120, 200);
        createAccountButton.setPreferredSize(new Dimension(280, 48));
        createAccountButton.setMaximumSize(new Dimension(280, 48));
        createAccountButton.setText("CREATE ACCOUNT");
        createAccountButton.setFont(new Font("Courier New", Font.BOLD, 16));
        createAccountButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        createAccountButton.addActionListener(e -> {
            SoundManager.playSound("clickButton.wav");
            app.showScreen(ScreenManager.CREATE_ACCOUNT);
        });

        exitButton = new RoundedButton(160, 120, 200);
        exitButton.setPreferredSize(new Dimension(280, 48));
        exitButton.setMaximumSize(new Dimension(280, 48));
        exitButton.setText("GO BACK");
        exitButton.setFont(new Font("Courier New", Font.BOLD, 18));
        exitButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        exitButton.addActionListener(e -> {
            SoundManager.playSound("clickButton.wav");
            app.showScreen(ScreenManager.MENU);
        });

        // Add components to the panel with spacing
        panel.add(Box.createVerticalStrut(20));
        panel.add(usernameRow);
        panel.add(Box.createVerticalStrut(12));
        panel.add(passwordRow);
        panel.add(Box.createVerticalStrut(10));
        panel.add(statusLabel);
        panel.add(Box.createVerticalStrut(10));
        panel.add(Box.createVerticalStrut(20));
        panel.add(loginButton);
        panel.add(Box.createVerticalStrut(10));
        panel.add(createAccountButton);
        panel.add(Box.createVerticalStrut(10));
        panel.add(exitButton);
        return panel;
    }

    /**
     * Handles the login process when the login button is clicked.
     */
    private void handleLogin() {
        // Trim whitespace from username and password inputs
        String username = userText.getText().trim();
        // Convert password char array to String and trim whitespace
        String password = new String(passwordText.getPassword()).trim();

        // Validate that both fields are filled
        if (username.isEmpty() || password.isEmpty()) {
            statusLabel.setText("Please enter username and password.");
            statusLabel.setForeground(Color.WHITE);
            return;
        }
        // Attempt to find the player in the database
        Player player = ScreenPlayerDatabase.findPlayer(username);

        if (player == null) {
            statusLabel.setText("Username not found.");
            statusLabel.setForeground(Color.WHITE);
            return; // Stop login process if username is not found
        }

        if (player.login(username, password)) {
            SoundManager.playSound("clickButton.wav");
            statusLabel.setText("");
            app.onLoginSuccess(player);
        } else {
            statusLabel.setText("Incorrect password.");
            statusLabel.setForeground(Color.WHITE);
            passwordText.setText("");
        }
    }

    public void updateBackground(Color bg) {
    this.setBackground(bg);
    updateAllBackgrounds(this, bg);
}

private void updateAllBackgrounds(Component comp, Color bg) {
    if (comp instanceof JPanel) {
        comp.setBackground(bg);
    }
    if (comp instanceof Container) {
        for (Component child : ((Container) comp).getComponents()) {
            updateAllBackgrounds(child, bg);
        }
    }
}

}