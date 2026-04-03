package screens;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

import controller.GameEngine;

public class PlayerTutorialScreen1Frame  extends JPanel {
    private int score = 0;
    private GameEngine gameEngine; // FIX: injected instead of new GameEngine()
    private int timeRemaining;
    private float wpm = 0;
    private JPanel livesCell;
    private int livesLeft;
    private JPanel powerUpsCell;
    private int[] powerUpsLeft = {1, 1, 1, 1, 1};
    private JLabel scoreLabel;
    private JLabel timeRemainingLabel;
    private JLabel wpmLabel;
    private JLabel tutorialMessageLabel;
    private final Font STATS_FONT = new Font("Courier New", Font.BOLD, 20);
    private final Font TUTORIAL_FONT = new Font("Courier New", Font.ITALIC, 16);

    // FIX: stored as field so stopTimer() can stop it later
    private final Timer timer;

    // FIX: accepts shared GameEngine so we read from the real game instance
    public TutorialScreenHeaderLabel(JLabel title, GameEngine gameEngine) {
        this.gameEngine = gameEngine;
        this.timeRemaining = gameEngine.getTimeRemaining();
        this.livesLeft = gameEngine.getLivesLeft();

        // FIX: timer does NOT auto-start — player reads rules first
        timer = new Timer(1000, e -> {
            timeRemaining = gameEngine.getTimeRemaining();
            score = gameEngine.getScore();
            wpm = gameEngine.calculateCurrentWPM();
            livesLeft = gameEngine.getLivesLeft();       // FIX: sync lives
            powerUpsLeft = gameEngine.getPowerUpsLeft(); // FIX: sync power-ups
            scoreLabel.setText(String.valueOf(score));
            timeRemainingLabel.setText(String.valueOf(timeRemaining));
            wpmLabel.setText(String.valueOf(wpm));
            refreshLivesPanel();
            refreshPowerUpsPanel();
        });

        this.setBackground(Color.BLUE);
        this.setLayout(new BorderLayout());

        // Row 1
        title.setHorizontalAlignment(JLabel.CENTER);
        title.setForeground(Color.WHITE);
        this.add(title, BorderLayout.NORTH);

        // Grid that will arrange the stats
        JPanel statsPanel = new JPanel(new GridLayout(2, 5));
        statsPanel.setBackground(Color.BLUE);

        // Row 2 (titles) — with tooltips for the tutorial
        statsPanel.add(createLabel("SCORE",         "Points earned by typing words correctly."));
        statsPanel.add(createLabel("TIME REMAINING","Seconds left in this level."));
        statsPanel.add(createLabel("LIVES",         "Don't let the words reach the edge!"));
        statsPanel.add(createLabel("POWER-UPS",     "Special abilities to help you clear the screen."));
        statsPanel.add(createLabel("WPM",           "Words Per Minute - your typing speed."));

        // Row 3 (values)
        scoreLabel         = getScore();
        timeRemainingLabel = getTimeRemaining();
        wpmLabel           = getWPM();
        this.livesCell     = getLivesLeft();
        this.powerUpsCell  = getPowerUps();

        statsPanel.add(scoreLabel);
        statsPanel.add(timeRemainingLabel);
        statsPanel.add(livesCell);
        statsPanel.add(powerUpsCell);
        statsPanel.add(wpmLabel);

        this.add(statsPanel, BorderLayout.CENTER);

        // Row 4: Tutorial message banner (tutorial-only addition)
        tutorialMessageLabel = new JLabel(
            "Welcome to the tutorial! Hover over the stats above to learn what they do.",
            JLabel.CENTER
        );
        tutorialMessageLabel.setForeground(Color.YELLOW);
        tutorialMessageLabel.setFont(TUTORIAL_FONT);
        tutorialMessageLabel.setBorder(new EmptyBorder(10, 0, 5, 0));
        this.add(tutorialMessageLabel, BorderLayout.SOUTH);
    }

    // Call this to change the instruction text as the player progresses
    public void updateTutorialMessage(String message) {
        if (tutorialMessageLabel != null) {
            tutorialMessageLabel.setText(message);
        }
    }

    // Call this to start the game clock once the player is ready
    public void startTimer() {
        if (!timer.isRunning()) {
            timer.start();
        }
    }

    // Call this when leaving the screen to prevent a timer memory leak
    public void stopTimer() {
        if (timer.isRunning()) {
            timer.stop();
        }
    }

    // Rebuilds lives icons to reflect current state
    private void refreshLivesPanel() {
        livesCell.removeAll();
        PlayerScreenLivesLabel playerScreenLivesLabel = new PlayerScreenLivesLabel();
        for (int i = 0; i < livesLeft; i++) {
            JLabel label = new JLabel(playerScreenLivesLabel.getLivesIcon());
            label.setVerticalAlignment(JLabel.CENTER);
            label.setHorizontalAlignment(JLabel.CENTER);
            livesCell.add(label);
        }
        livesCell.revalidate();
        livesCell.repaint();
    }

    // Rebuilds power-up icons to reflect current state
    private void refreshPowerUpsPanel() {
        powerUpsCell.removeAll();
        PlayerScreenPowerUpsLabel playerScreenPowerUpsLabel = new PlayerScreenPowerUpsLabel();
        for (int i = 0; i < 5; i++) {
            if (powerUpsLeft[i] == 1) {
                JLabel label = new JLabel(playerScreenPowerUpsLabel.getPowerUpIcon(i + 1));
                label.setVerticalAlignment(JLabel.CENTER);
                label.setHorizontalAlignment(JLabel.CENTER);
                powerUpsCell.add(label);
            }
        }
        powerUpsCell.revalidate();
        powerUpsCell.repaint();
    }

    // Overloaded createLabel — plain version matches co-worker's PlayerScreenHeaderLabel
    public JLabel createLabel(String text) {
        JLabel label = new JLabel(text, JLabel.CENTER);
        label.setForeground(Color.RED);
        label.setFont(STATS_FONT);
        return label;
    }

    // Overloaded createLabel — tutorial version adds a tooltip
    public JLabel createLabel(String text, String tooltipText) {
        JLabel label = createLabel(text);
        label.setToolTipText(tooltipText);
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

    public JPanel getLivesLeft() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.CENTER, 5, 0));
        panel.setBackground(Color.BLUE);
        for (int i = 0; i < livesLeft; i++) {
            PlayerScreenLivesLabel playerScreenLivesLabel = new PlayerScreenLivesLabel();
            JLabel label = new JLabel(playerScreenLivesLabel.getLivesIcon());
            label.setVerticalAlignment(JLabel.CENTER);
            label.setHorizontalAlignment(JLabel.CENTER);
            panel.add(label);
        }
        return panel;
    }

    public JPanel getPowerUps() {
        int powerUpsRemaining = powerUpsLeft();
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.CENTER, powerUpsRemaining, 0));
        panel.setBackground(Color.BLUE);
        PlayerScreenPowerUpsLabel playerScreenPowerUpsLabel = new PlayerScreenPowerUpsLabel();
        for (int i = 0; i < 5; i++) {
            if (powerUpsLeft[i] == 1) {
                JLabel label = new JLabel(playerScreenPowerUpsLabel.getPowerUpIcon(i + 1));
                label.setVerticalAlignment(JLabel.CENTER);
                label.setHorizontalAlignment(JLabel.CENTER);
                panel.add(label);
            }
        }
        return panel;
    }

    public int powerUpsLeft() {
        int sum = 0;
        for (int i = 0; i < 5; i++) {
            sum += powerUpsLeft[i];
        }
        return sum;
    }
}
