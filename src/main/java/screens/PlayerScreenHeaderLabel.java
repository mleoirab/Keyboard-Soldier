package screens;

import javax.swing.*;
import java.awt.*;
import controller.GameEngine;
import models.*;


public class PlayerScreenHeaderLabel extends JPanel {
<<<<<<< HEAD
=======
    private int score = 0;
    private GameEngine gameEngine = new GameEngine();
    private int timeRemaining = gameEngine.getTimeRemaining();
    private float wpm = 0;
    private JPanel livesCell;
    private int livesLeft = 5;
    private JPanel powerUpsCell;
    private Boolean[] powerUpsLeft = {true, false, true};
    private JLabel scoreLabel;
    private JLabel timeRemainingLabel;
    private JLabel wpmLabel;
    private JLabel[] powerUpLabels = new JLabel[3];
    
    private final Font STATS_FONT = new Font("Courier New", Font.BOLD, 20);
    Timer timer = new Timer(1000, e -> {
        timeRemaining = gameEngine.getTimeRemaining();
        score = gameEngine.getScore();
        wpm = gameEngine.calculateCurrentWPM();
        livesLeft = gameEngine.getHp();
        scoreLabel.setText(String.valueOf(score));
        timeRemainingLabel.setText(String.valueOf(timeRemaining));
        wpmLabel.setText(String.valueOf(wpm));
        updateLivesPannel();
        updatePowerUpPanel();
    });
>>>>>>> a040c39fca27be16b37884a5c6e32399a4f6e9a5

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

<<<<<<< HEAD
        // Row 1: Title
=======
        PlayerDatabase data = new PlayerDatabase("src/main/resources/data/players.json");
        data.loadPlayerData("src/main/resources/data/players.json");
        Player p1 = data.getPlayerByUsername("test");
        powerUpsLeft = p1.getProgress().getPowerUps();

        //Row 1
>>>>>>> a040c39fca27be16b37884a5c6e32399a4f6e9a5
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

<<<<<<< HEAD
    private JPanel getPowerUps() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.CENTER, 5, 0));
        panel.setBackground(Color.BLUE);
        PlayerScreenPowerUpsLabel powerUpIcon = new PlayerScreenPowerUpsLabel();
        for (int i = 0; i < 5; i++) {
            panel.add(new JLabel(powerUpIcon.getPowerUpIcon(i + 1)));
=======

    //Method that will display the power ups available
    public  JPanel getPowerUps() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 0));
        panel.setBackground(Color.BLUE);

        PlayerScreenPowerUpsLabel icons = new PlayerScreenPowerUpsLabel();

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
>>>>>>> a040c39fca27be16b37884a5c6e32399a4f6e9a5
        }
        return panel;
    }
<<<<<<< HEAD
}
=======

    private void updateLivesPannel(){
        livesCell.removeAll();

        for (int i = 0; i < livesLeft; i++) {
            PlayerScreenLivesLabel playerScreenLivesLabel = new PlayerScreenLivesLabel();
            JLabel label = new JLabel(playerScreenLivesLabel.getLivesIcon());
            label.setVerticalAlignment(JLabel.CENTER);
            label.setHorizontalAlignment(JLabel.CENTER);    
            livesCell.add(label);
        }
        livesCell.revalidate(); // refresh layout
        livesCell.repaint(); 
    }
    
    public void updatePowerUpPanel() {
        PlayerScreenPowerUpsLabel icons = new PlayerScreenPowerUpsLabel();

        for (int i = 0; i < 3; i++) {
            if (powerUpsLeft[i] == true) {
                powerUpLabels[i].setIcon(icons.getPowerUpIcon(i + 1));
            } else {
                powerUpLabels[i].setIcon(null); // empty slot
            }
        }
    }
}


>>>>>>> a040c39fca27be16b37884a5c6e32399a4f6e9a5
