package screens;

import javax.swing.*;
import java.awt.*;
import controller.GameEngine;
import models.*;

public class PlayerScreenHeaderLabel extends JPanel {
    private int score = 0;
    private GameEngine gameEngine;
    private int timeRemaining = 0;
    private float wpm = 0;
    private int maxHighestScore = 0;
    private JPanel livesCell;
    private int livesLeft = 5;
    private JPanel powerUpsCell;
    private Boolean[] powerUpsLeft = {true, true, true};
    private JLabel scoreLabel;
    private JLabel timeRemainingLabel;
    private JLabel wpmLabel;
    private JLabel maxHighestScoreLabel;
    private JLabel[] powerUpLabels = new JLabel[3];
    private TypingAwareZombiePanel zombiePanel;

    // Merged: Added your High Score variables
    private int highScore = 0;
    private JLabel highScoreLabel;

    // Merged: Added teammate's Icon loading logic
    private static final ImageIcon LIFE_ICON = PlayerScreenIconLoader.loadScaled(30, 30, "life.png");
    private static final ImageIcon[] POWER_UP_ICONS = {
        PlayerScreenIconLoader.loadScaled(30, 30, "orangeFlame.png"),
        PlayerScreenIconLoader.loadScaled(30, 30, "blueFlame.png"),
        PlayerScreenIconLoader.loadScaled(30, 30, "pinkFlame.png")
    };

    private final Font STATS_FONT = new Font("Courier New", Font.BOLD, 20);
    
    Timer timer = new Timer(1000, e -> {
        if (gameEngine == null) {
            return;
        }
        timeRemaining = gameEngine.getTimeRemaining();
        score = gameEngine.getScore();
        wpm = GameEngine.calculateCurrentWPM();
        livesLeft = gameEngine.getHp();
        
        if (gameEngine.getActivePlayer() != null) {
            maxHighestScore = gameEngine.getActivePlayer().getStatistics().getPlayerMaxHighScore();
            // Updating local high score variable from engine
            highScore = gameEngine.getActivePlayer().getStatistics().getPlayerMaxHighScore();
        }
        
        scoreLabel.setText(String.valueOf(score));
        timeRemainingLabel.setText(String.valueOf(timeRemaining));
        wpmLabel.setText(String.valueOf(wpm));
        maxHighestScoreLabel.setText(String.valueOf(maxHighestScore));
        highScoreLabel.setText(String.valueOf(highScore)); // Update your label
        
        updateLivesPannel();
        updatePowerUpPanel();
    });

    public void setZombiePanel(TypingAwareZombiePanel zombiePanel) {
        this.zombiePanel = zombiePanel;
    }

    public PlayerScreenHeaderLabel(JLabel title, GameEngine gameEngine) {
        this.gameEngine = gameEngine;
        timeRemaining = gameEngine.getTimeRemaining();
        
        // Merged logic to initialize player data
        Player player = gameEngine.getActivePlayer();
        if (player != null) {
            highScore = player.getStatistics().getPlayerMaxHighScore();
            powerUpsLeft = player.getProgress().getPowerUps();
        }

        this.setBackground(Color.BLUE);
        this.setLayout(new BorderLayout());

        // Row 1
        title.setHorizontalAlignment(JLabel.CENTER);
        title.setForeground(Color.WHITE);
        this.add(title, BorderLayout.NORTH);
        
        // Start timer for live updates
        timer.start();

        // Grid that will arrange the stats (6 columns)
        JPanel statsPanel = new JPanel(new GridLayout(2, 6));
        statsPanel.setBackground(Color.blue);

        // Row 2 (titles)
        statsPanel.add(createLabel("SCORE"));
        statsPanel.add(createLabel("TIME REMAINING"));
        statsPanel.add(createLabel("LIVES"));
        statsPanel.add(createLabel("POWER-UPS"));
        statsPanel.add(createLabel("WPM"));
        statsPanel.add(createLabel("HIGH SCORE"));

        // Initialize labels
        scoreLabel = getScore();
        timeRemainingLabel = getTimeRemaining();
        wpmLabel = getWPM();
        maxHighestScoreLabel = getMaxHighestScore();
        this.livesCell = getLivesLeft();
        this.powerUpsCell = getPowerUps();
        this.highScoreLabel = getHighScore();

        // Add to panel
        statsPanel.add(scoreLabel);
        statsPanel.add(timeRemainingLabel);
        statsPanel.add(livesCell);
        statsPanel.add(powerUpsCell);
        statsPanel.add(wpmLabel);
        statsPanel.add(highScoreLabel);

        this.add(statsPanel, BorderLayout.CENTER);
        timer.start();
    }

    public JLabel createLabel(String text) {
        JLabel label = new JLabel(text, JLabel.CENTER);
        label.setForeground(Color.RED);
        label.setFont(STATS_FONT);
        return label;
    }

    public JLabel getTimeRemaining() {
        JLabel label = new JLabel(String.valueOf(timeRemaining), JLabel.CENTER);
        label.setForeground(Color.WHITE);
        label.setFont(STATS_FONT);
        return label;
    }

    public JLabel getScore() {
        JLabel label = new JLabel(String.valueOf(score), JLabel.CENTER);
        label.setForeground(Color.WHITE);
        label.setFont(STATS_FONT);
        return label;
    }

    public JLabel getWPM() {
        JLabel label = new JLabel(String.valueOf(wpm), JLabel.CENTER);
        label.setForeground(Color.WHITE);
        label.setFont(STATS_FONT);
        return label;
    }

    public JLabel getMaxHighestScore() {
        JLabel label = new JLabel(String.valueOf(maxHighestScore), JLabel.CENTER);
        label.setForeground(Color.WHITE);
        label.setFont(STATS_FONT);
        return label;
    }

    public JPanel getLivesLeft() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.CENTER, 5, 0));
        panel.setBackground(Color.BLUE);
        for (int i = 0; i < livesLeft; i++) {
            JLabel label = new JLabel(LIFE_ICON);
            panel.add(label);
        }
        return panel;
    }

    public JPanel getPowerUps() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 0));
        panel.setBackground(Color.BLUE);
        for (int i = 0; i < 3; i++) {
            int index = i;
            powerUpLabels[i] = new JLabel();
            panel.add(powerUpLabels[i]);
            powerUpLabels[i].addMouseListener(new java.awt.event.MouseAdapter() {
                public void mouseClicked(java.awt.event.MouseEvent e) {
                    if (powerUpLabels[index].getIcon() != null) {
                        if(index == 0) gameEngine.applyPowerUp(new RestoreHealthPowerUp("name", 0, 1, gameEngine));
                        else if(index == 1) gameEngine.applyPowerUp(new ReduceTimePowerUp("name", 0, 10, gameEngine));
                        else {
                            gameEngine.applyPowerUp(new ClearZombiePowerUp("name", 0, gameEngine));
                            if (zombiePanel != null) zombiePanel.clearAllZombies();
                        }
                    }
                }
            });
        }
        return panel;
    }

    private void updateLivesPannel() {
        livesCell.removeAll();
        for (int i = 0; i < livesLeft; i++) {
            JLabel label = new JLabel(LIFE_ICON);
            livesCell.add(label);
        }
        livesCell.revalidate();
        livesCell.repaint();
    }

    public void updatePowerUpPanel() {
        for (int i = 0; i < 3; i++) {
            if (powerUpsLeft[i]) powerUpLabels[i].setIcon(POWER_UP_ICONS[i]);
            else powerUpLabels[i].setIcon(null);
        }
    }

    public JLabel getHighScore() {
        JLabel label = new JLabel(String.valueOf(highScore), JLabel.CENTER);
        label.setForeground(Color.WHITE);
        label.setFont(STATS_FONT);
        return label;
    }
}