package screens;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import controller.GameEngine;
import controller.ScreenManager;
import controller.SoundManager;
import models.*;

public class PlayThisLevelFrame extends JFrame {
    private JPanel topPanel; //For game title
    private JPanel middlePanel; //It holds the buttons
    private int playThisLevel;
    private GameEngine gameEngine = new GameEngine();
    private ScreenManager app;
    private Player player;

    public PlayThisLevelFrame(int level, ScreenManager app, Player player) {
        this.app = app;
        this.player = player;
        
        //play music
        SoundManager.playLoopingSound("level music.wav");

        //Frame defaults
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setResizable(true);
        this.setSize(1000, 800);
        this.getContentPane().setBackground(Color.BLUE);
        this.setLayout(new BorderLayout());

        topPanel = getTopPanel();
        this.add(topPanel, BorderLayout.NORTH);

        this.playThisLevel = level;

        middlePanel = getMiddlePanel();
        this.add(middlePanel, BorderLayout.CENTER);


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

    //Middle panel that will hold the buttons
    public JPanel getMiddlePanel () {
        JPanel panel = new JPanel();
        panel.setBackground(Color.BLUE);
        panel.setLayout(new BorderLayout());

        JPanel upPanel = new JPanel();
        upPanel.setBackground(Color.BLUE);
        upPanel.setPreferredSize(new Dimension(1000, 200));
        upPanel.setLayout(new GridBagLayout());

        JPanel buttonContainer = new JPanel(new FlowLayout(FlowLayout.CENTER, 50, 0));
        buttonContainer.setOpaque(false);

        //Button 1 (Level title button [inactive])
        RoundedButton button1 = new RoundedButton(0, 250, 250);
        button1.setPreferredSize(new Dimension(300, 150));
        button1.setText("LEVEL " +  playThisLevel);
        button1.setFont(new Font("Courier New", Font.BOLD, 20));
        upPanel.add(button1);

        //Button 2 (Play button)
        RoundedButton button2 = new RoundedButton(160, 120, 200);
        button2.setPreferredSize(new Dimension(250, 50));
        button2.setText("PLAY");
        button2.setFont(new Font("Courier New", Font.BOLD, 20));
        button2.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                switch (playThisLevel) {
                    SoundManager.playSound("clickButton.wav");
                    case 1: gameEngine.setCurrentLevel(1);
                            gameEngine.startGame();
                            PlayerScreenLevel1Frame playerScreenLevel1Frame = new PlayerScreenLevel1Frame();
                            SoundManager.stopLoopingSound();
                            PlayThisLevelFrame.this.dispose();
                            break;
                    case 2: gameEngine.setCurrentLevel(2);
                            gameEngine.startGame();
                            PlayerScreenLevel2Frame playerScreenLevel2Frame = new PlayerScreenLevel2Frame();
                            SoundManager.stopLoopingSound();
                            PlayThisLevelFrame.this.dispose();
                            break;
                    case 3: gameEngine.setCurrentLevel(3);
                            gameEngine.startGame();
                            PlayerScreenLevel3Frame playerScreenLevel3Frame = new PlayerScreenLevel3Frame();
                            SoundManager.stopLoopingSound();
                            PlayThisLevelFrame.this.dispose();
                            break;
                    case 4: gameEngine.setCurrentLevel(4);
                            gameEngine.startGame();
                            PlayerScreenLevel4Frame playerScreenLevel4Frame = new PlayerScreenLevel4Frame();
                            PlayThisLevelFrame.this.dispose();
                            SoundManager.stopLoopingSound();
                            break;
                    case 5: gameEngine.setCurrentLevel(5);
                            gameEngine.startGame();
                            PlayerScreenLevel5Frame playerScreenLevel5Frame = new PlayerScreenLevel5Frame();
                            PlayThisLevelFrame.this.dispose();
                            SoundManager.stopLoopingSound();
                            break;
                }
                SoundManager.stopLoopingSound();
                PlayThisLevelFrame.this.dispose();
            }
        });
        button2.setEnabled(true);

        //Button 3 (Go back button)
        JPanel centrePanel = new JPanel();
        centrePanel.setBackground(Color.BLUE);
        centrePanel.setPreferredSize(new Dimension(1000, 100));
        centrePanel.setLayout(new GridBagLayout());
        RoundedButton button3 = new RoundedButton(160, 120, 200);
        // button3.setBackground(new Color(150, 100, 200));
        button3.setPreferredSize(new Dimension(250, 50));
        button3.setText("GO BACK");
        button3.setFont(new Font("Courier New", Font.BOLD, 20));
        button3.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                SoundManager.playSound("clickButton.wav");
                new ChoseLevelFrame2(app, player);
                SoundManager.stopLoopingSound();
                PlayThisLevelFrame.this.dispose();
            }
        });
        buttonContainer.add(button2);
        buttonContainer.add(button3);
        centrePanel.add(buttonContainer);


        JPanel downPanel = new JPanel();
        downPanel.setBackground(Color.BLUE);

        panel.add(upPanel, BorderLayout.NORTH);
        panel.add(centrePanel, BorderLayout.CENTER);
        panel.add(downPanel, BorderLayout.SOUTH);

        return panel;
    }

}

