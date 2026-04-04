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
        }
        scoreLabel.setText(String.valueOf(score));
        timeRemainingLabel.setText(String.valueOf(timeRemaining));
        wpmLabel.setText(String.valueOf(wpm));
        maxHighestScoreLabel.setText(String.valueOf(maxHighestScore));
        updateLivesPannel();
        updatePowerUpPanel();
    });

    public PlayerScreenHeaderLabel(JLabel title, GameEngine gameEngine) {
        this.gameEngine = gameEngine;
        this.setBackground(Color.BLUE);
        this.setLayout(new BorderLayout());


        //Row 1
        title.setHorizontalAlignment(JLabel.CENTER);
        title.setForeground(Color.WHITE);
        this.add(title,   BorderLayout.NORTH);

        //Grid that will arrange the stats
        JPanel statsPanel = new JPanel(new GridLayout(2, 6));
        statsPanel.setBackground(Color.blue);

        // Row 2 (titles)
        statsPanel.add(createLabel("SCORE"));
        statsPanel.add(createLabel("TIME REMAINING"));
        statsPanel.add(createLabel("LIVES"));
        statsPanel.add(createLabel("POWER-UPS"));
        statsPanel.add(createLabel("WPM"));
        statsPanel.add(createLabel("HIGHEST SCORE"));

        // Row 3 (dashes)
        //Get the labels that will be displayed and add them
        scoreLabel = getScore();
        timeRemainingLabel = getTimeRemaining();
        wpmLabel = getWPM();
        maxHighestScoreLabel = getMaxHighestScore();
        this.livesCell = getLivesLeft();
        this.powerUpsCell = getPowerUps();

        statsPanel.add(scoreLabel);
        statsPanel.add(timeRemainingLabel);
        statsPanel.add(livesCell);
        statsPanel.add(powerUpsCell);
        statsPanel.add(wpmLabel);
        statsPanel.add(maxHighestScoreLabel);

        Player player = gameEngine.getActivePlayer();
        powerUpsLeft = player.getProgress().getPowerUps();

        this.add(statsPanel, BorderLayout.CENTER);
        timer.start();
    }

    public JLabel createLabel(String text) {
        JLabel label = new JLabel(text, JLabel.CENTER);
        label.setForeground(Color.RED);
        label.setFont(STATS_FONT);
        return label;
    }

    //Method that will display the time remaining
    public  JLabel getTimeRemaining() {
        JLabel label = new JLabel(String.valueOf(timeRemaining), JLabel.CENTER);
        label.setForeground(Color.WHITE);
        label.setFont(STATS_FONT);
        return label;
    }

    //Method that will display the score
    public JLabel getScore() {
        JLabel label = new JLabel(String.valueOf(score), JLabel.CENTER);
        label.setForeground(Color.WHITE);
        label.setFont(STATS_FONT);
        return label;
    }

    //Method that will display the wpm
    public JLabel getWPM()  {
        JLabel label = new JLabel(String.valueOf(wpm), JLabel.CENTER);
        label.setForeground(Color.WHITE);
        label.setFont(STATS_FONT);
        return label;
    }

    //Method that will display the max highest score
    public JLabel getMaxHighestScore() {
        JLabel label = new JLabel(String.valueOf(maxHighestScore), JLabel.CENTER);
        label.setForeground(Color.WHITE);
        label.setFont(STATS_FONT);
        return label;
    }

    //Method that will display the lives left
    public JPanel getLivesLeft() {
        //Arrange lives left in the header panel
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.CENTER, 5, 0));
        panel.setBackground(Color.BLUE);

        for (int i = 0; i < livesLeft; i++) {
            JLabel label = new JLabel(LIFE_ICON);
            label.setVerticalAlignment(JLabel.CENTER);
            label.setHorizontalAlignment(JLabel.CENTER);
            panel.add(label);
        }
        return panel;
    }


    //Method that will display the power ups available
    public  JPanel getPowerUps() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 0));
        panel.setBackground(Color.BLUE);

        for (int i = 0; i < 3; i++) {
            int index = i;
            powerUpLabels[i] = new JLabel(); // empty slot
            panel.add(powerUpLabels[i]);
            powerUpLabels[i].addMouseListener(new java.awt.event.MouseAdapter() {
                public void mouseClicked(java.awt.event.MouseEvent e) {
                    if (powerUpLabels[index].getIcon() != null) {
                        if(index == 0){
                            gameEngine.applyPowerUp(new RestoreHealthPowerUp("name", 0, 1, gameEngine));
                        } else if(index == 1){
                            gameEngine.applyPowerUp(new ReduceTimePowerUp("name", 0, 10, gameEngine));
                        } else {
                            gameEngine.applyPowerUp(new ClearZombiePowerUp("name", 0, gameEngine));
                        }
                    }
                }
            });
        }

        return panel;
    }

    private void updateLivesPannel(){
        livesCell.removeAll();

        for (int i = 0; i < livesLeft; i++) {
            JLabel label = new JLabel(LIFE_ICON);
            label.setVerticalAlignment(JLabel.CENTER);
            label.setHorizontalAlignment(JLabel.CENTER);    
            livesCell.add(label);
        }
        livesCell.revalidate(); // refresh layout
        livesCell.repaint(); 
    }
    
    public void updatePowerUpPanel() {
        //PlayerScreenPowerUpsLabel icons = new PlayerScreenPowerUpsLabel();
        for (int i = 0; i < 3; i++) {
            if (powerUpsLeft[i] == true) {
                powerUpLabels[i].setIcon(POWER_UP_ICONS[i]);
            } else {
                powerUpLabels[i].setIcon(null); // empty slot
            }
        }
    }
}


