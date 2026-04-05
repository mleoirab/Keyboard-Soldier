package screens;

import javax.swing.*;
import java.awt.*;
import controller.GameEngine;
import controller.ScreenManager;
import models.Player;
import models.ScreenPlayerDatabase;

/**
 * GameOverScreen displays the end-of-level screen with stats and navigation options.
 * Shows either "GAME OVER" or "LEVEL COMPLETED" depending on how the level ended.
 * @author Fatima Bala
 * @version 1.0
 */
public class GameOverScreen extends JPanel {
    /** The game engine containing current stats */
    private GameEngine gameEngine;
    /** The player whose stats are being displayed */
    private Player activePlayer;
    /** The level that just ended */
    private int currentLevel;
    /** The final score achieved */
    private int finalScore;
    /** Whether the level was completed or failed */
    private boolean levelCompleted;
    /** Label to show save confirmation message */
    private JLabel confirmationLabel;

    /**
     * Creates a new GameOverScreen
     * @param gameEngine The game engine containing current stats
     * @param activePlayer The player whose stats we're displaying
     * @param currentLevel The level that just ended
     * @param levelCompleted Whether the level was completed or failed
     * @throws IllegalArgumentException if gameEngine or activePlayer is null
     * Modified from debugging code with ChatGPT
     */
    public GameOverScreen(GameEngine gameEngine, Player activePlayer, int currentLevel, boolean levelCompleted) {
        if (gameEngine == null) {
            throw new IllegalArgumentException("gameEngine cannot be null");
        }
        if (activePlayer == null) {
            throw new IllegalArgumentException("activePlayer cannot be null");
        }
        this.gameEngine     = gameEngine;
        this.activePlayer   = activePlayer;
        this.currentLevel   = currentLevel;
        this.levelCompleted = levelCompleted;
        this.finalScore     = gameEngine.getScore();

        this.setLayout(new BorderLayout());
        this.setBackground(Color.BLUE);

        JPanel contentPanel = new JPanel();
        contentPanel.setLayout(new BoxLayout(contentPanel, BoxLayout.Y_AXIS));
        contentPanel.setBackground(Color.BLUE);
        contentPanel.setBorder(BorderFactory.createEmptyBorder(30, 40, 30, 40));

        // 1. Title
        JLabel titleLabel = new JLabel(levelCompleted ? "LEVEL COMPLETED!" : "GAME OVER");
        titleLabel.setFont(new Font("Courier New", Font.BOLD, 48));
        titleLabel.setForeground(levelCompleted ? Color.YELLOW : Color.RED);
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        // 2. Score
        JLabel scoreLabel = new JLabel(String.format("FINAL SCORE: %d", finalScore));
        scoreLabel.setFont(new Font("Courier New", Font.BOLD, 28));
        scoreLabel.setForeground(Color.WHITE);
        scoreLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        // 3. Zombie image
        JLabel imageLabel = new JLabel(PlayerScreenIconLoader.loadScaled(100, 100,"zombie1.png"
        ));
        imageLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        // 4. Stats panel
        JPanel statsPanel = createStatsPanel();
        statsPanel.setAlignmentX(Component.CENTER_ALIGNMENT);

        // 5. Confirmation label
        confirmationLabel = new JLabel(" ");
        confirmationLabel.setFont(new Font("Courier New", Font.BOLD, 14));
        confirmationLabel.setForeground(new Color(50, 205, 50));
        confirmationLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        // 6. Button panel
        JPanel buttonPanel = createButtonPanel();
        buttonPanel.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Assemble in order
        contentPanel.add(titleLabel);
        contentPanel.add(Box.createVerticalStrut(10));
        contentPanel.add(scoreLabel);
        contentPanel.add(Box.createVerticalStrut(20));
        contentPanel.add(imageLabel);
        contentPanel.add(Box.createVerticalStrut(20));
        contentPanel.add(statsPanel);
        contentPanel.add(Box.createVerticalStrut(15));
        contentPanel.add(confirmationLabel);
        contentPanel.add(Box.createVerticalStrut(15));
        contentPanel.add(buttonPanel);

        JScrollPane scrollPane = new JScrollPane(contentPanel);
        scrollPane.setBackground(Color.BLUE);
        scrollPane.getViewport().setBackground(Color.BLUE);
        scrollPane.setBorder(null);
        this.add(scrollPane, BorderLayout.CENTER);
    }

    /**
     * Creates a panel displaying game statistics
     * @return JPanel containing WPM, accuracy, errors, time remaining, and level info
     */
    private JPanel createStatsPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(5, 1, 5, 8));
        panel.setBackground(Color.BLUE);
        panel.setMaximumSize(new Dimension(350, 200));
        panel.setAlignmentX(Component.CENTER_ALIGNMENT);

        float currentWPM  = GameEngine.calculateCurrentWPM();
        float accuracy    = GameEngine.getStatistics().getCurrentAccuracy();
        int errorCount    = GameEngine.getStatistics().getErrorCount();
        int timeRemaining = gameEngine.getTimeRemaining();

        panel.add(makeStatLabel(String.format("WPM:            %.1f", currentWPM)));
        panel.add(makeStatLabel(String.format("ACCURACY:       %.1f%%", accuracy)));
        panel.add(makeStatLabel(String.format("ERRORS:         %d", errorCount)));
        panel.add(makeStatLabel(String.format("TIME REMAINING: %d s", Math.max(0, timeRemaining)))); //suggested by chatGPT to avoid negative time display
        panel.add(makeStatLabel(String.format("LEVEL:          %d / 5", currentLevel)));

        return panel;
    }

    /**
     * Creates a styled stat label
     * @param text The stat text to display
     * @return A styled JLabel
     */
    private JLabel makeStatLabel(String text) {
        JLabel label = new JLabel(text);
        label.setFont(new Font("Courier New", Font.PLAIN, 18));
        label.setForeground(Color.WHITE);
        return label;
    }

    /**
     * Creates a panel with navigation and save buttons
     * @return JPanel containing the action buttons
     */
    private JPanel createButtonPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new FlowLayout(FlowLayout.CENTER, 20, 10));
        panel.setBackground(Color.BLUE);
        panel.setMaximumSize(new Dimension(600, 80));

        // Back button
        RoundedButton backButton = new RoundedButton(160, 120, 200);
        backButton.setText("BACK");
        backButton.setPreferredSize(new Dimension(140, 50));
        backButton.setFont(new Font("Courier New", Font.BOLD, 16));
        backButton.setFocusPainted(false);
        backButton.addActionListener(e -> {
            GameEngine.resetGameState();
            GameEngine.stopGame();
            // Use existing ScreenManager instead of creating new instance
            SwingUtilities.getWindowAncestor(this).dispose();
        });

        // Restart button
        RoundedButton restartButton = new RoundedButton(160, 120, 200);
        restartButton.setText("RESTART");
        restartButton.setPreferredSize(new Dimension(140, 50));
        restartButton.setFont(new Font("Courier New", Font.BOLD, 16));
        restartButton.setFocusPainted(false);
        restartButton.addActionListener(e -> restartCurrentLevel());

        // Save button
        RoundedButton saveButton = new RoundedButton(160, 120, 200);
        saveButton.setText("SAVE");
        saveButton.setPreferredSize(new Dimension(140, 50));
        saveButton.setFont(new Font("Courier New", Font.BOLD, 16));
        saveButton.setFocusPainted(false);
        saveButton.addActionListener(e -> saveProgress());

        panel.add(backButton);
        panel.add(restartButton);

        // Only shown if level completed and not last level
        if (levelCompleted && currentLevel < 5) {
            RoundedButton nextButton = new RoundedButton(160, 120, 200);
            nextButton.setText("NEXT");
            nextButton.setPreferredSize(new Dimension(140, 50));
            nextButton.setFont(new Font("Courier New", Font.BOLD, 16));
            nextButton.setFocusPainted(false);
            nextButton.addActionListener(e -> advanceToNextLevel());
            panel.add(nextButton);
        }

        panel.add(saveButton);

        return panel;
    }

    /**
     * Saves the player's progress and shows a confirmation message
     * <p> Saves: current level, max level unlocked, high score, and typing statistics <p>
     */
    private void saveProgress() {
        if (activePlayer == null) {
            return;
        }

        // Save progress
        activePlayer.getProgress().setCurrentLevel(currentLevel);
        if (levelCompleted && currentLevel < 5) {
            activePlayer.getProgress().setMaxLevelUnlocked(currentLevel + 1);
        }

        // Save high score
        activePlayer.getStatistics().setPlayerMaxHighScore(
            Math.max(activePlayer.getStatistics().getPlayerMaxHighScore(), finalScore)
        );

        // Save typing statistics from this session
        float currentWPM = GameEngine.calculateCurrentWPM();
        float currentAccuracy = GameEngine.getStatistics().getCurrentAccuracy();
        int currentErrorCount = GameEngine.getStatistics().getErrorCount();
        
        // Update peak WPM if applicable
        float peakWPM = activePlayer.getStatistics().getPlayerPeakWpm();
        if (currentWPM > peakWPM) {
            activePlayer.getStatistics().setPlayerPeakWpm(currentWPM);
        }
        
        // Update accuracy
        activePlayer.getStatistics().setPlayerAccuracy(currentAccuracy);

        // Update total error count
        activePlayer.getStatistics().setPlayerTotalErrorCount(
            activePlayer.getStatistics().getPlayerTotalErrorCount() + currentErrorCount
        );

        // Persist to database
        ScreenPlayerDatabase.updatePlayer(activePlayer);

        // Show confirmation with details
        String message = String.format("✓ Progress saved! WPM: %.1f | Accuracy: %.1f%% | Errors: %d", currentWPM, currentAccuracy, currentErrorCount);
        confirmationLabel.setText(message);

        // Auto-hide message after 4 seconds
        Timer timer = new Timer(4000, e -> confirmationLabel.setText(" "));
        timer.setRepeats(false);
        timer.start();
    }

    /**
     * Restarts the current level
     */
    private void restartCurrentLevel() {
        // Reset game state BEFORE starting new level
        GameEngine.resetGameState();
        GameEngine.stopGame();
        switch (currentLevel) {
            case 1: new PlayerScreenLevel1Frame(activePlayer); break;
            case 2: new PlayerScreenLevel2Frame(activePlayer); break;
            case 3: new PlayerScreenLevel3Frame(activePlayer); break;
            case 4: new PlayerScreenLevel4Frame(activePlayer); break;
            case 5: new PlayerScreenLevel5Frame(activePlayer); break;
        }
        // Start the game timer for the restarted level
        GameEngine.startGame();
        SwingUtilities.getWindowAncestor(this).dispose();
    }

    /**
     * Advances to the next level
     */
    private void advanceToNextLevel() {
        if (currentLevel >= 5) {
            return;
        }

        // Save progress before advancing to next level
        saveProgress();
        
        // Brief pause to show save confirmation before loading next level
        Timer delayTimer = new Timer(500, e -> {
            // Set the next level (currentLevel is 1-based, GameEngine expects 0-based index)
            GameEngine.setCurrentLevel(currentLevel);  // Sets to index for level currentLevel+1
            GameEngine.resetGameState();
            GameEngine.stopGame();
            switch (currentLevel + 1) {
                case 2: new PlayerScreenLevel2Frame(activePlayer); break;
                case 3: new PlayerScreenLevel3Frame(activePlayer); break;
                case 4: new PlayerScreenLevel4Frame(activePlayer); break;
                case 5: new PlayerScreenLevel5Frame(activePlayer); break;
            }
            SwingUtilities.getWindowAncestor(this).dispose();
        });
        delayTimer.setRepeats(false);
        delayTimer.start();
    }
}