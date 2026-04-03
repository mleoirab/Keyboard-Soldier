package screens;

import javax.swing.*;
import java.awt.*;
import controller.GameEngine;

public class PlayerScreenHeaderLabel extends JPanel {

    private final GameEngine gameEngine; // Reference to actual game engine
    private final JLabel scoreLabel;
    private final JLabel timeRemainingLabel;
    private final JLabel wpmLabel;
    private final JPanel livesCell;
    private final JPanel powerUpsCell;

    private final Font STATS_FONT = new Font("Courier New", Font.BOLD, 20);

    public PlayerScreenHeaderLabel(JLabel title, GameEngine gameEngine) {
        this.gameEngine = gameEngine; // use the same instance

        this.setBackground(Color.BLUE);
        this.setLayout(new BorderLayout());

        // Row 1: Title
        title.setHorizontalAlignment(JLabel.CENTER);
        title.setForeground(Color.WHITE);
        this.add(title, BorderLayout.NORTH);

        // Stats grid
        JPanel statsPanel = new JPanel(new GridLayout(2, 5));
        statsPanel.setBackground(Color.BLUE);

        // Row 2: Titles
        statsPanel.add(createLabel("SCORE"));
        statsPanel.add(createLabel("TIME REMAINING"));
        statsPanel.add(createLabel("LIVES"));
        statsPanel.add(createLabel("POWER-UPS"));
        statsPanel.add(createLabel("WPM"));

        // Row 3: Actual values
        scoreLabel = new JLabel("0", JLabel.CENTER);
        scoreLabel.setForeground(Color.WHITE);
        scoreLabel.setFont(STATS_FONT);

        timeRemainingLabel = new JLabel(String.valueOf(gameEngine.getTimeRemaining()), JLabel.CENTER);
        timeRemainingLabel.setForeground(Color.WHITE);
        timeRemainingLabel.setFont(STATS_FONT);

        wpmLabel = new JLabel("0", JLabel.CENTER);
        wpmLabel.setForeground(Color.WHITE);
        wpmLabel.setFont(STATS_FONT);

        livesCell = getLivesLeft();
        powerUpsCell = getPowerUps();

        statsPanel.add(scoreLabel);
        statsPanel.add(timeRemainingLabel);
        statsPanel.add(livesCell);
        statsPanel.add(powerUpsCell);
        statsPanel.add(wpmLabel);

        this.add(statsPanel, BorderLayout.CENTER);

        // Timer to update labels every second
        Timer timer = new Timer(1000, e -> updateStats());
        timer.start();
    }

    private void updateStats() {
        scoreLabel.setText(String.valueOf(gameEngine.getScore()));
        timeRemainingLabel.setText(String.valueOf(gameEngine.getTimeRemaining()));
        wpmLabel.setText(String.format("%.2f", gameEngine.calculateCurrentWPM()));
        
        //DEBUG 
        int score = gameEngine.getScore();
        int time = gameEngine.getTimeRemaining();
        double wpm = gameEngine.calculateCurrentWPM();
        System.out.println("DEBUG: score=" + score + ", time=" + time + ", wpm=" + wpm);
    
        scoreLabel.setText(String.valueOf(score));
        timeRemainingLabel.setText(String.valueOf(time));
        wpmLabel.setText(String.format("%.2f", wpm));
    }

    private JLabel createLabel(String text) {
        JLabel label = new JLabel(text, JLabel.CENTER);
        label.setForeground(Color.RED);
        label.setFont(STATS_FONT);
        return label;
    }

    private JPanel getLivesLeft() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.CENTER, 5, 0));
        panel.setBackground(Color.BLUE);
        for (int i = 0; i < 5; i++) {
            PlayerScreenLivesLabel livesIcon = new PlayerScreenLivesLabel();
            panel.add(new JLabel(livesIcon.getLivesIcon()));
        }
        return panel;
    }

    private JPanel getPowerUps() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.CENTER, 5, 0));
        panel.setBackground(Color.BLUE);
        PlayerScreenPowerUpsLabel powerUpIcon = new PlayerScreenPowerUpsLabel();
        for (int i = 0; i < 5; i++) {
            panel.add(new JLabel(powerUpIcon.getPowerUpIcon(i + 1)));
        }
        return panel;
    }
}