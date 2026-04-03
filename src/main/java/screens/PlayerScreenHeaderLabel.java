package screens;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

import controller.GameEngine;

public class PlayerScreenHeaderLabel extends JPanel {
    private int score = 0;
    private GameEngine gameEngine = new GameEngine();
    private int timeRemaining = gameEngine.getTimeRemaining();
    private float wpm = 0;
    private JPanel livesCell;
    private int livesLeft = 5;
    private JPanel powerUpsCell;
    private int[] powerUpsLeft = {1,1,1,1,1};
    private JLabel scoreLabel;
    private JLabel timeRemainingLabel;
    private JLabel wpmLabel;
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
    });

    public PlayerScreenHeaderLabel(JLabel title) {
        timer.start();
        this.setBackground(Color.BLUE);
        this.setLayout(new BorderLayout());


        //Row 1
        title.setHorizontalAlignment(JLabel.CENTER);
        title.setForeground(Color.WHITE);
        this.add(title,   BorderLayout.NORTH);

        //Grid that will arrange the stats
        JPanel statsPanel = new JPanel(new GridLayout(2, 5));
        statsPanel.setBackground(Color.blue);

        // Row 2 (titles)
        statsPanel.add(createLabel("SCORE"));
        statsPanel.add(createLabel("TIME REMAINING"));
        statsPanel.add(createLabel("LIVES"));
        statsPanel.add(createLabel("POWER-UPS"));
        statsPanel.add(createLabel("WPM"));

        // Row 3 (dashes)
        //Get the labels that will be displayed and add them
        scoreLabel = getScore();
        timeRemainingLabel = getTimeRemaining();
        wpmLabel = getWPM();
        this.livesCell = getLivesLeft();
        this.powerUpsCell = getPowerUps();

        statsPanel.add(scoreLabel);
        statsPanel.add(timeRemainingLabel);
        statsPanel.add(livesCell);
        statsPanel.add(powerUpsCell);
        statsPanel.add(wpmLabel);

        this.add(statsPanel, BorderLayout.CENTER);
    }

    //Method to add the level header label to the panel
    public JLabel addTitleLabel(JLabel label) {
        return label;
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

    //Method that will display the lives left
    public JPanel getLivesLeft() {
        //Arrange lives left in the header panel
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


    //Method that will display the power ups available
    public  JPanel getPowerUps() {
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

    //PowerUps left calculator method
    public int powerUpsLeft() {
        int sum = 0;
        for (int i = 0; i < 5; i++) {
            sum += powerUpsLeft[i];
        }
        return sum;
    }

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
    
}


