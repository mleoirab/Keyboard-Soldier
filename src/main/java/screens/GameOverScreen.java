package screens;

import javax.swing.*;
import java.awt.*;

import controller.GameEngine;
import controller.ScreenManager;
import models.Player;
import models.ScreenPlayerDatabase;

/**
 * Game Over screen displayed when a level is completed or player runs out of lives.
 * Shows final score, statistics, and navigation options.
 * 
 * @author Fatima Bala
 * @author 
 * @version 1.0
 */
public class GameOverScreen extends JPanel {

    private ScreenManager app;
    private GameEngine gameEngine;
    private Player activePlayer;
    private int currentLevel;
    private int finalScore;
    private boolean levelCompleted;
    private JLabel confirmationLabel;

    /**
     * Creates a new GameOverScreen
     * @param gameEngine The game engine containing current stats
     * @param activePlayer The player whose stats we're displaying
     * @param currentLevel The level that just ended
     * @param levelCompleted Whether the level was completed or failed (ran out of lives)
     */
    public GameOverScreen(GameEngine gameEngine, Player activePlayer, int currentLevel, boolean levelCompleted) {
        this.gameEngine = gameEngine;
        this.activePlayer = activePlayer;
        this.currentLevel = currentLevel;
        this.levelCompleted = levelCompleted;
        this.finalScore = gameEngine.getScore();
  
        // Create main content panel
        JPanel contentPanel = new JPanel();
        contentPanel.setLayout(new BoxLayout(contentPanel, BoxLayout.Y_AXIS));
        contentPanel.setBackground(Color.BLUE);
        contentPanel.setBorder(BorderFactory.createEmptyBorder(40, 40, 40, 40));

        // Title
        JLabel titleLabel = new JLabel(levelCompleted ? "LEVEL COMPLETED!" : "GAME OVER");
        titleLabel.setFont(new Font("Courier New", Font.BOLD, 48));
        titleLabel.setForeground(levelCompleted ? Color.YELLOW : Color.RED);
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        contentPanel.add(titleLabel);

        contentPanel.add(Box.createVerticalStrut(30));

        // Score display
        JLabel scoreLabel = new JLabel(String.format("Final Score: %d", finalScore));
        scoreLabel.setFont(new Font("Courier New", Font.BOLD, 32));
        scoreLabel.setForeground(Color.WHITE);
        scoreLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        contentPanel.add(scoreLabel);

        contentPanel.add(Box.createVerticalStrut(20));

        // Statistics panel
        JPanel statsPanel = createStatsPanel();
        statsPanel.setAlignmentX(Component.CENTER_ALIGNMENT);
        contentPanel.add(statsPanel);

        contentPanel.add(Box.createVerticalStrut(30));

        // Confirmation label (initially hidden)
        confirmationLabel = new JLabel("");
        confirmationLabel.setFont(new Font("Courier New", Font.BOLD, 14));
        confirmationLabel.setForeground(Color.WHITE);
        confirmationLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        contentPanel.add(confirmationLabel);

        contentPanel.add(Box.createVerticalStrut(20));

        // Button panel
        JPanel buttonPanel = createButtonPanel();
        buttonPanel.setAlignmentX(Component.CENTER_ALIGNMENT);
        contentPanel.add(buttonPanel);

        // Add content to main panel
        JScrollPane scrollPane = new JScrollPane(contentPanel);
        scrollPane.setBackground(Color.BLUE);
        scrollPane.setBorder(null);
        this.add(scrollPane, BorderLayout.CENTER);
    }


    /**
     * Creates a panel displaying game statistics
     * @return JPanel containing WPM, accuracy, errors, time remaining, and level info
     */
    private JPanel createStatsPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(5, 1, 10, 10));
        panel.setBackground(Color.BLUE); // Darker blue
        panel.setMaximumSize(new Dimension(400, 250));

        // Image panel for graphical representation
        JPanel graphicalRepresentation = new JPanel();
        graphicalRepresentation.setOpaque(false);
        graphicalRepresentation.setBorder(BorderFactory.createEmptyBorder(20, 0, 30, 0));

        
        ImageIcon zombie1Icon = PlayerScreenIconLoader.loadScaled(100, 100, "zombie1.png");
        JLabel imageLabel = new JLabel(zombie1Icon);
        imageLabel.setHorizontalAlignment(JLabel.CENTER);
        graphicalRepresentation.add(imageLabel);
        panel.add(graphicalRepresentation);

        // WPM
        float currentWPM = GameEngine.calculateCurrentWPM();
        JLabel wpmLabel = new JLabel(String.format("Words Per Minute: %.1f", currentWPM));
        wpmLabel.setFont(new Font("Courier New", Font.PLAIN, 18));
        wpmLabel.setForeground(Color.WHITE);
        panel.add(wpmLabel);

        // Accuracy
        float accuracy = GameEngine.getStatistics().getCurrentAccuracy();
        JLabel accuracyLabel = new JLabel(String.format("Accuracy: %.1f%%", accuracy));
        accuracyLabel.setFont(new Font("Courier New", Font.PLAIN, 18));
        accuracyLabel.setForeground(Color.WHITE);
        panel.add(accuracyLabel);

        // Error count
        int errorCount = GameEngine.getStatistics().getErrorCount();
        JLabel errorLabel = new JLabel(String.format("Errors: %d", errorCount));
        errorLabel.setFont(new Font("Courier New", Font.PLAIN, 18));
        errorLabel.setForeground(Color.WHITE);
        panel.add(errorLabel);

        // Time remaining
        int timeRemaining = gameEngine.getTimeRemaining();
        JLabel timeLabel = new JLabel(String.format("Time Remaining: %d seconds", Math.max(0, timeRemaining)));
        timeLabel.setFont(new Font("Courier New", Font.PLAIN, 18));
        timeLabel.setForeground(Color.WHITE);
        panel.add(timeLabel);

        // Level info
        JLabel levelLabel = new JLabel(String.format("Level: %d / 5", currentLevel));
        levelLabel.setFont(new Font("Courier New", Font.PLAIN, 18));
        levelLabel.setForeground(Color.WHITE);
        panel.add(levelLabel);

        return panel;
    }

    /**
     * Creates a panel with navigation and save buttons
     */
    private JPanel createButtonPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new FlowLayout(FlowLayout.CENTER, 20, 10));
        panel.setBackground(Color.BLUE);
        

        // Back to Menu button
        RoundedButton backButton = new RoundedButton(160, 120, 200);
        backButton.setText("BACK TO MENU");
        backButton.setPreferredSize(new Dimension(150, 50));
        backButton.setFont(new Font("Courier New", Font.BOLD, 18    ));
        backButton.setFocusPainted(false);
        backButton.addActionListener(e -> {
            GameEngine.stopGame();
            app.showScreen(ScreenManager.MENU);
        });
        panel.add(backButton);

        // Restart Level button
        RoundedButton restartButton = new RoundedButton(160, 120, 200);
        restartButton.setText("RESTART LEVEL");
        restartButton.setPreferredSize(new Dimension(150, 50));
        restartButton.setFont(new Font("Courier New", Font.BOLD, 18));
        restartButton.setFocusPainted(false);
        restartButton.addActionListener(e -> restartCurrentLevel());
        panel.add(restartButton);

        // Next Level button (only if level completed and not last level)
        if (levelCompleted && currentLevel < 5) {
            RoundedButton nextButton = new RoundedButton(160, 120, 200);
            nextButton.setText("NEXT LEVEL");
            nextButton.setPreferredSize(new Dimension(150, 50));
            nextButton.setFont(new Font("Courier New", Font.BOLD, 18));
            nextButton.setFocusPainted(false);
            nextButton.addActionListener(e -> advanceToNextLevel());
            panel.add(nextButton);
        }

        // Save Progress button
        RoundedButton saveButton = new RoundedButton(160, 120, 200);
        saveButton.setText("SAVE PROGRESS");
        saveButton.setPreferredSize(new Dimension(150, 50));
        saveButton.setFont(new Font("Courier New", Font.BOLD, 18));
        saveButton.setFocusPainted(false);
        saveButton.addActionListener(e -> saveProgress());
        panel.add(saveButton);

        return panel;
    }

    /**
     * Saves the player's progress and shows a confirmation message
     */
    private void saveProgress() {
        if (activePlayer != null) {
            // Update player's progress
            activePlayer.getProgress().setCurrentLevel(currentLevel);
            if (levelCompleted && currentLevel < 5) {
                activePlayer.getProgress().setMaxLevelUnlocked(currentLevel + 1);
            }

            // Update player's statistics
            activePlayer.getStatistics().setPlayerMaxHighScore(
                Math.max(activePlayer.getStatistics().getPlayerMaxHighScore(), finalScore)
            );

            // Save to database
            ScreenPlayerDatabase.loadPlayers(); // Ensure we have the latest data
            ScreenPlayerDatabase.updatePlayer(activePlayer);

            // Show confirmation
            confirmationLabel.setText("✓ Progress saved successfully!");
            
            // Fade out confirmation after 3 seconds
            Timer timer = new Timer(3000, e -> {
                confirmationLabel.setText("");
            });
            timer.setRepeats(false);
            timer.start();
        }
    }

    /**
     * Restarts the current level
     */
    private void restartCurrentLevel() {
        GameEngine.stopGame();
        switch(currentLevel) {
            case 1: new PlayerScreenLevel1Frame(); break;
            case 2: new PlayerScreenLevel2Frame(); break;
            case 3: new PlayerScreenLevel3Frame(); break;
            case 4: new PlayerScreenLevel4Frame(); break;
            case 5: new PlayerScreenLevel5Frame(); break;
        }
        // Close the parent frame
        SwingUtilities.getWindowAncestor(this).dispose();
    }

    /**
     * Advances to the next level
     */
    private void advanceToNextLevel() {
        if (currentLevel < 5) {
            GameEngine.stopGame();
            switch(currentLevel + 1) {
                case 2: new PlayerScreenLevel2Frame(); break;
                case 3: new PlayerScreenLevel3Frame(); break;
                case 4: new PlayerScreenLevel4Frame(); break;
                case 5: new PlayerScreenLevel5Frame(); break;
            }
            // Close the parent frame
            SwingUtilities.getWindowAncestor(this).dispose();
        }
    }
}
