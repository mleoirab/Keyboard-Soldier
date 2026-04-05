package screens;

import javax.swing.*;
import java.awt.*;
import models.*;
import controller.*;

public class StatisticsFrame extends JFrame {
    private JPanel topPanel; //For game title
    private JPanel middlePanel; //For title of the stats panel
    private JPanel statsPanel;//For the stats
    private float averageWPM = 0;
    private float accuracy = 0;
    private float totalTimePlayed = 0;
    private float peakWPM = 0;
    private int highScore = 0;
    private int highestLevelReached = 0;
    private int numberOfWordsTyped = 0;
    private int errorCount = 0;
    private int haveGamesBeenPlayed = 0;
    private GameEngine gameEngine;
    private ScreenManager app;
    private Player currentPlayer;
    //stats


    public StatisticsFrame(ScreenManager app, Player currentPlayer, boolean isDarkMode) {
        this.app = app;
        this.gameEngine = gameEngine;
        this.currentPlayer = currentPlayer;

        //initialize statistics
        initializeStats();

        //Frame defaults
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setResizable(true);
        this.setSize(1000, 800);
        if (isDarkMode) {
            this.getContentPane().setBackground(Color.BLUE); // Dark mode background
        } else {
            this.getContentPane().setBackground(new Color(204, 229, 255)); // Light mode background
        }   
        this.setLayout(new BorderLayout());

        topPanel = getTopPanel();
        this.add(topPanel, BorderLayout.NORTH);

        statsPanel = getStatsPanel();
        this.add(getStatsPanel(), BorderLayout.CENTER);

        this.setVisible(true);
    }

    //Top panel that wil hold the game title
    public JPanel getTopPanel() {
        JPanel panel = new JPanel();
        panel = new JPanel();
        panel.setBackground(Color.BLUE);
        panel.setLayout(new BorderLayout());

        JPanel upPanel = new JPanel();
        upPanel.setLayout(new BorderLayout());
        upPanel.setBackground(Color.BLUE);

        JPanel downPanel = new JPanel();
        downPanel.setLayout(new BorderLayout());
        downPanel.setBackground(Color.BLUE);

        JLabel label1 = new JLabel();
        label1.setText("KEYBOARD");
        label1.setFont(new Font("Courier New", Font.BOLD, 40));
        label1.setForeground(Color.YELLOW);
        label1.setHorizontalAlignment(JLabel.CENTER);
        upPanel.add(label1, BorderLayout.CENTER);

        JLabel label2 = new JLabel();
        label2.setText("SOLDIER");
        label2.setFont(new Font("Courier New", Font.BOLD, 40));
        label2.setForeground(Color.YELLOW);
        label2.setHorizontalAlignment(JLabel.CENTER);
        downPanel.add(label2, BorderLayout.CENTER);

        panel.add(upPanel, BorderLayout.NORTH);
        panel.add(downPanel, BorderLayout.SOUTH);

        return panel;
    }

    public JPanel getMiddlePanel() {
        JLabel label = new JLabel();
        label.setText("STATISTICS SCREEN");
        label.setFont(new Font("Courier New", Font.BOLD, 30));
        label.setForeground(new Color(0, 250, 250));
        label.setHorizontalAlignment(JLabel.CENTER);

        middlePanel = new JPanel();
        middlePanel.setBackground(Color.BLUE);
        middlePanel.setLayout(new BorderLayout());
        middlePanel.add(label, BorderLayout.CENTER);

        return middlePanel;
    }

    public JPanel getStatsPanel() {
        statsPanel = new JPanel();
        statsPanel.setBackground(Color.BLUE);
        statsPanel.setLayout(new BoxLayout(statsPanel, BoxLayout.Y_AXIS));

        //The stats
        JLabel label1 = new JLabel();
        label1.setText("AVERAGE WPM:           " + averageWPM);
        label1.setForeground(Color.RED);
        label1.setFont(new Font("Courier New", Font.BOLD, 20));

        JLabel label2 = new JLabel();
        label2.setText("ACCURACY:              " + accuracy);
        label2.setForeground(Color.RED);
        label2.setFont(new Font("Courier New", Font.BOLD, 20));

        JLabel label3 = new JLabel();
        label3.setText("ERROR COUNT:           " + errorCount);
        label3.setForeground(Color.RED);
        label3.setFont(new Font("Courier New", Font.BOLD, 20));

        JLabel label4 = new JLabel();
        label4.setText("PEAK WPM:              " + peakWPM);
        label4.setForeground(Color.RED);
        label4.setFont(new Font("Courier New", Font.BOLD, 20));

        JLabel label5 = new JLabel();
        label5.setText("TOTAL TIME PLAYED:     " + totalTimePlayed);
        label5.setForeground(Color.RED);
        label5.setFont(new Font("Courier New", Font.BOLD, 20));

        JLabel label6 = new JLabel();
        label6.setText("HIGH SCORE:            " + highScore);
        label6.setForeground(Color.RED);
        label6.setFont(new Font("Courier New", Font.BOLD, 20));

        JLabel label7 = new JLabel();
        label7.setText("HIGHEST LEVEL REACHED: " + highestLevelReached);
        label7.setForeground(Color.RED);
        label7.setFont(new Font("Courier New", Font.BOLD, 20));

        JLabel label8 = new JLabel();
        label8.setText("NUMBER OF WORDS TYPED: " + numberOfWordsTyped);
        label8.setForeground(Color.RED);
        label8.setFont(new Font("Courier New", Font.BOLD, 20));

        JLabel label9 = new JLabel();
        label9.setText("PLAY THE GAME TO GENERATE STATS");
        label9.setForeground(Color.RED);
        label9.setFont(new Font("Courier New", Font.BOLD, 20));
        label9.setHorizontalAlignment(JLabel.CENTER);

        JButton exit = new JButton("Exit");
        statsPanel.add(exit);

        exit.addActionListener(e -> {
            SoundManager.playSound("clickButton.wav");
            PlayerScreenMenu playerScreenMenu = new PlayerScreenMenu(app);
            StatisticsFrame.this.dispose();
        });
        


        //Add the stats
        statsPanel.add(Box.createVerticalStrut(5));
        statsPanel.add(getMiddlePanel());
        statsPanel.add(Box.createVerticalStrut(5));
        statsPanel.add(label1);
        statsPanel.add(Box.createVerticalStrut(20));
        statsPanel.add(label2);
        statsPanel.add(Box.createVerticalStrut(20));
        statsPanel.add(label3);
        statsPanel.add(Box.createVerticalStrut(20));
        statsPanel.add(label4);
        statsPanel.add(Box.createVerticalStrut(20));
        statsPanel.add(label5);
        statsPanel.add(Box.createVerticalStrut(20));
        statsPanel.add(label6);
        statsPanel.add(Box.createVerticalStrut(20));
        statsPanel.add(label7);
        statsPanel.add(Box.createVerticalStrut(20));
        statsPanel.add(label8);
        statsPanel.add(Box.createVerticalStrut(20));
        if (totalTimePlayed == 0) {
            statsPanel.add(label9);
        }
        statsPanel.add(Box.createVerticalStrut(250));

        return statsPanel;
    }

    //Initialize the statistics
    public void initializeStats() {
        Player player = currentPlayer;
        averageWPM = player.getStatistics().getPlayerAverageWpm();
        accuracy = player.getStatistics().getPlayerAccuracy();
        totalTimePlayed = player.getStatistics().getPlayerTotalGameplayTime();
        peakWPM = player.getStatistics().getPlayerPeakWpm();
        highScore = player.getStatistics().getPlayerMaxHighScore();
        highestLevelReached = player.getProgress().getMaxLevelUnlocked();
        numberOfWordsTyped = player.getStatistics().getPlayerTotalWordsTypedCorrectly();
        errorCount = player.getStatistics().getPlayerTotalErrorCount();
    }
}
