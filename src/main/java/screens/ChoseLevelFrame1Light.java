package screens;

import javax.swing.*;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.beans.PropertyChangeListener;
import models.Player;
import controller.*;


public class ChoseLevelFrame1Light extends JFrame {
    private JPanel topPanel;
    private JPanel middlePanel;
    private JPanel bottomPanel;
    private int lastLevel = 1;
    private ScreenManager app;
    private GameEngine gameEngine;
    private Player player;

    public ChoseLevelFrame1Light(ScreenManager app, Player player) {
        this.app = app;
        this.gameEngine = new GameEngine();
        this.player = player;

        //Frame defaults
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setResizable(true);
        this.setSize(1000, 800);
        this.getContentPane().setBackground(new Color(204, 229, 255));
        this.setLayout(new BorderLayout());

        topPanel = getTopPanel();
        this.add(topPanel, BorderLayout.NORTH);

        middlePanel = getMiddlePanel();
        this.add(middlePanel, BorderLayout.CENTER);

        bottomPanel = getBottomPanel();
        this.add(bottomPanel, BorderLayout.SOUTH);

        this.setVisible(true);

    }

    //Top panel that wil hold the game title
    public JPanel getTopPanel() {
        JPanel panel = new JPanel();
        panel = new JPanel();
        panel.setBackground(new Color(204, 229, 255));
        panel.setLayout(new BorderLayout());

        JPanel upPanel = new JPanel();
        upPanel.setLayout(new BorderLayout());
        upPanel.setBackground(new Color(204, 229, 255));

        JPanel downPanel = new JPanel();
        downPanel.setLayout(new BorderLayout());
        downPanel.setBackground(new Color(204, 229, 255));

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
        panel.setBackground(new Color(204, 229, 255));
        panel.setLayout(new BorderLayout());

        JPanel upPanel = new JPanel();
        upPanel.setBackground(new Color(204, 229, 255));
        upPanel.setPreferredSize(new Dimension(1000, 200));
        upPanel.setLayout(new GridBagLayout());

        JPanel buttonContainer = new JPanel(new FlowLayout(FlowLayout.CENTER, 50, 0));
        buttonContainer.setOpaque(false);

        //Button 1 (Resume button)
        RoundedButton button1 = new RoundedButton(150, 250, 80);
        button1.setPreferredSize(new Dimension(250, 100));
        button1.setText("RESUME");
        button1.setFont(new Font("Courier New", Font.BOLD, 20));
        //Go to play this level (the last level) screen
        button1.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                SoundManager.playSound("clickButton.wav");
                new PlayThisLevelForResumeFrameLight(lastLevel, app, player);
                ChoseLevelFrame1Light.this.dispose();
            }
        });
        button1.setEnabled(true);



        //Button 2 (start new game button)
        RoundedButton button2 = new RoundedButton(150, 250, 80);
        button2.setPreferredSize(new Dimension(250, 100));
        button2.setText("START NEW GAME");
        button2.setFont(new Font("Courier New", Font.BOLD, 20));
        button2.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                SoundManager.playSound("clickButton.wav");
                ChoseLevelFrame2Light goToChoseLevelFrame2 = new ChoseLevelFrame2Light(app, player);
                ChoseLevelFrame1Light.this.dispose();
            }
        });
        button2.setEnabled(true);

        buttonContainer.add(button1);
        buttonContainer.add(button2);
        upPanel.add(buttonContainer);

        //Button 3 (Main Menu button)
        JPanel centrePanel = new JPanel();
        centrePanel.setBackground(new Color(204, 229, 255));
        centrePanel.setPreferredSize(new Dimension(1000, 100));
        centrePanel.setLayout(new GridBagLayout());
        RoundedButton button3 = new RoundedButton(160, 120, 200);
        // button3.setBackground(new Color(150, 100, 200));
        button3.setPreferredSize(new Dimension(250, 50));
        button3.setText("MAIN MENU");
        button3.setFont(new Font("Courier New", Font.BOLD, 20));
        button3.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Player player = app.getActivePlayer();
                SoundManager.playSound("clickButton.wav");
                PlayerScreenMenuLight playerScreenMenu = new PlayerScreenMenuLight(app);
                ChoseLevelFrame1Light.this.dispose();
            }
        });
        centrePanel.add(button3);


        JPanel downPanel = new JPanel();
        downPanel.setBackground(new Color(204, 229, 255));

        panel.add(upPanel, BorderLayout.NORTH);
        panel.add(centrePanel, BorderLayout.CENTER);
        panel.add(downPanel, BorderLayout.SOUTH);

        return panel;
    }

    public JPanel getBottomPanel() {
        JPanel panel = new JPanel();
        panel.setBackground(new Color(204, 229, 255));
        panel.setPreferredSize(new Dimension(1000, 300));
        return panel;
    }


    public void getLastLevel() {
        //change to return int last level
    }

    

}
