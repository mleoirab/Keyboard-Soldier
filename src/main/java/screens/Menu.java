package screens;

import javax.swing.*;
import java.awt.event.*;
import java.util.List;
import controller.ScreenManager;
import controller.SoundManager;
import models.HighScoreDatabase;

public class Menu extends JPanel implements ActionListener {

    private ScreenManager app;
    private JLabel title, creditspt1, creditspt2;
    private JButton login, highScores, tutorial, controls, exit;
    private JFrame frame; // for standalone mode

    // Constructor WITH ScreenManager
    public Menu(ScreenManager app) {
        this.app = app;
        setupUI();
    }

    // Constructor WITHOUT ScreenManager (standalone)
    public Menu() {
        frame = new JFrame("Keyboard Soldier");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setResizable(true);
        frame.setSize(1000, 800);
        frame.setLayout(null);

        setupUI();
        this.setBounds(0, 0, 1000, 800);

        frame.add(this);
        frame.setVisible(true);
    }

    private void setupUI() {
        setLayout(null);

        title = new JLabel("Keyboard Soldier");
        title.setBounds(10, 20, 300, 25);
        add(title);

        creditspt1 = new JLabel("Created in 2026 winter semester for CS 2212");
        creditspt1.setBounds(10, 40, 300, 25);
        add(creditspt1);

        creditspt2 = new JLabel("Created by : names");
        creditspt2.setBounds(10, 60, 300, 25);
        add(creditspt2);

        login = new JButton("Login");
        login.setBounds(10, 100, 200, 25);
        login.addActionListener(this);
        add(login);

        highScores = new JButton("View High Scores");
        highScores.setBounds(10, 130, 200, 25);
        highScores.addActionListener(this);
        add(highScores);

        tutorial = new JButton("Tutorial");
        tutorial.setBounds(10, 160, 200, 25);
        tutorial.addActionListener(this);
        add(tutorial);

        controls = new JButton("Parental/Teacher Controls");
        controls.setBounds(10, 190, 200, 25);
        controls.addActionListener(this);
        add(controls);

        exit = new JButton("Exit");
        exit.setBounds(10, 220, 200, 25);
        exit.addActionListener(this);
        add(exit);


        //this section for keybinds is taken from this ai conversation: https://claude.ai/share/39cecd06-c9f9-4a72-a034-bc2f3a554376
        // Keybinds
        InputMap inputMap = getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW);
        ActionMap actionMap = getActionMap();

        // Ctrl+L for Login
        inputMap.put(KeyStroke.getKeyStroke(KeyEvent.VK_L, InputEvent.CTRL_DOWN_MASK), "login");
        actionMap.put("login", new AbstractAction() {
        public void actionPerformed(ActionEvent e) {
            handleNavigation(ScreenManager.LOGIN);
            }
        });

        // Ctrl+H for High Scores
        inputMap.put(KeyStroke.getKeyStroke(KeyEvent.VK_H, InputEvent.CTRL_DOWN_MASK), "highscores");
        actionMap.put("highscores", new AbstractAction() {
        public void actionPerformed(ActionEvent e) {
        handleNavigation(ScreenManager.LEADERBOARD);
            }
        });

        // Ctrl+P for Parental Controls
        inputMap.put(KeyStroke.getKeyStroke(KeyEvent.VK_P, InputEvent.CTRL_DOWN_MASK), "parental");
        actionMap.put("parental", new AbstractAction() {
        public void actionPerformed(ActionEvent e) {
            handleNavigation(ScreenManager.PARENTAL);
        }
        });

        // Ctrl+Q to Exit
        inputMap.put(KeyStroke.getKeyStroke(KeyEvent.VK_Q, InputEvent.CTRL_DOWN_MASK), "exit");
        actionMap.put("exit", new AbstractAction() {
            public void actionPerformed(ActionEvent e) {
            System.exit(0);
        }
        });

    }

    @Override
    public void actionPerformed(ActionEvent e) {
        //sound
        SoundManager.playSound("clickButton.wav");

        if (e.getSource() == login) {
            handleNavigation(ScreenManager.LOGIN);
        } else if (e.getSource() == highScores) {
            handleNavigation(ScreenManager.LEADERBOARD);
        } else if (e.getSource() == controls) {
            handleNavigation(ScreenManager.PARENTAL);
        } else if (e.getSource() == tutorial) {
            new PlayerTutorialScreen1Frame();
            closeMenuIfStandalone();
        } else if (e.getSource() == exit) {
            System.exit(0);
        }
    }

    private void handleNavigation(String screen) {
        if (app != null) {
            app.showScreen(screen);
        } else {
            // Standalone frame
            JFrame newFrame = new JFrame();
            newFrame.setSize(1000, 800);
            newFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
            newFrame.setLayout(null);

            JPanel panelToShow = null;

            switch (screen) {
                case ScreenManager.LOGIN:
                    panelToShow = new LoginStandalone();
                    break;
                case ScreenManager.LEADERBOARD:
                    panelToShow = createHighScoresScreen(newFrame);
                    break;
                case ScreenManager.PARENTAL:
                    panelToShow = createParentalControlsScreen(newFrame);
                    break;
            }

            if (panelToShow != null) newFrame.add(panelToShow);

            newFrame.setVisible(true);
            closeMenuIfStandalone();
        }
    }

    private void closeMenuIfStandalone() {
        if (frame != null) frame.dispose();
    }

    // -----------------------------
    // Standalone screens
    // -----------------------------

    /** Standalone login panel */
    private static class LoginStandalone extends JPanel implements ActionListener {
        private JTextField userText;
        private JPasswordField passwordText;
        private JButton loginButton, createAccountButton, exitButton;
        private JLabel statusLabel;

        public LoginStandalone() {
            setLayout(null);
            setBounds(0, 0, 1000, 800);

            JLabel userLabel = new JLabel("Username:");
            userLabel.setBounds(10, 20, 80, 25);
            add(userLabel);

            userText = new JTextField();
            userText.setBounds(100, 20, 165, 25);
            add(userText);

            JLabel passwordLabel = new JLabel("Password:");
            passwordLabel.setBounds(10, 50, 80, 25);
            add(passwordLabel);

            passwordText = new JPasswordField();
            passwordText.setBounds(100, 50, 165, 25);
            add(passwordText);

            loginButton = new JButton("Login");
            loginButton.setBounds(10, 80, 100, 25);
            loginButton.addActionListener(this);
            add(loginButton);

            createAccountButton = new JButton("Create Account");
            createAccountButton.setBounds(120, 80, 150, 25);
            createAccountButton.addActionListener(this);
            add(createAccountButton);

            statusLabel = new JLabel("");
            statusLabel.setBounds(10, 110, 300, 25);
            add(statusLabel);

            exitButton = new JButton("Exit");
            exitButton.setBounds(10, 140, 100, 25);
            exitButton.addActionListener(e -> {
                SwingUtilities.getWindowAncestor(this).dispose();
            });
            add(exitButton);
        }

        @Override
        public void actionPerformed(ActionEvent e) {
            String username = userText.getText();
            String password = new String(passwordText.getPassword());

            if (e.getSource() == loginButton) {
                statusLabel.setText("Logged in as " + username);
            } else if (e.getSource() == createAccountButton) {
                statusLabel.setText("Create account for " + username);
            }
        }
    }

    /** High Scores panel */
    private JPanel createHighScoresScreen(JFrame parentFrame) {
        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBounds(0, 0, 1000, 800);

        JLabel titleLabel = new JLabel("High Scores");
        titleLabel.setBounds(10, 20, 300, 25);
        panel.add(titleLabel);

        List<HighScoreDatabase.HighScore> topTen = HighScoreDatabase.getTopTen();
        int y = 60;
        for (int i = 0; i < topTen.size(); i++) {
            HighScoreDatabase.HighScore hs = topTen.get(i);
            String displayText = (i + 1) + ". " + hs.username + " - " + hs.highestScore;
            JLabel scoreLabel = new JLabel(displayText);
            scoreLabel.setBounds(10, y, 400, 25);
            panel.add(scoreLabel);
            y += 30;
        }

        JButton backButton = new JButton("Back to Menu");
        backButton.setBounds(10, y + 20, 150, 25);
        backButton.addActionListener(e -> {
            if (frame != null) frame.setVisible(true);
            parentFrame.dispose();
        });
        panel.add(backButton);

        return panel;
    }

    /** Parental/Teacher Controls panel */
    private JPanel createParentalControlsScreen(JFrame parentFrame) {
        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBounds(0, 0, 1000, 800);

        JLabel titleLabel = new JLabel("Parental/Teacher Controls");
        titleLabel.setBounds(10, 20, 400, 25);
        panel.add(titleLabel);

        JLabel infoLabel = new JLabel("Controls and settings go here.");
        infoLabel.setBounds(10, 60, 400, 25);
        panel.add(infoLabel);

        JButton backButton = new JButton("Back to Menu");
        backButton.setBounds(10, 100, 150, 25);
        backButton.addActionListener(e -> {
            if (frame != null) frame.setVisible(true);
            parentFrame.dispose();
        });
        panel.add(backButton);

        return panel;
    }
}