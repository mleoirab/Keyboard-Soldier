package screens;

import javax.swing.*;

import controller.ScreenManager;
import controller.SoundManager;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import models.*;

public class ChoseLevelFrame2Light extends JFrame {
    private JPanel topPanel;
    private JPanel middlePanel;
    private JPanel bottomPanel;
    private int[] levelUnlocked = {1,1,1,1,1};
    private ScreenManager app;
    private Player player;


    public ChoseLevelFrame2Light (ScreenManager app, Player player) {
        this.app = app;
        this.player = player;

        //Frame defaults
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setResizable(true);
        this.setSize(1000, 800);
        this.getContentPane().setBackground(new Color(204, 229, 255)); // Light blue background
        this.setLayout(new BorderLayout());

        topPanel = getTopPanel();
        this.add(topPanel, BorderLayout.NORTH);
        middlePanel = getMiddlePanel();
        this.add(middlePanel, BorderLayout.CENTER);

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
        JPanel middlePanel = new JPanel();
        middlePanel.setBackground(new Color(204, 229, 255));
        middlePanel.setLayout(new GridBagLayout());

        JPanel buttonWrapper = new JPanel();
        buttonWrapper.setLayout(new BoxLayout(buttonWrapper, BoxLayout.Y_AXIS));
        buttonWrapper.setOpaque(false);

        JPanel buttonContainer1 = new JPanel(new FlowLayout(FlowLayout.CENTER, 50, 0));
        buttonContainer1.setOpaque(false);

        JPanel buttonContainer2 = new JPanel(new FlowLayout(FlowLayout.CENTER, 50, 0));
        buttonContainer2.setOpaque(false);


        //Level 1 Button (Always Unlocked)
        RoundedButton level1Button = new RoundedButton(0, 250, 250);
        level1Button.setPreferredSize(new Dimension(150, 100));
        level1Button.setText("LEVEL 1");
        level1Button.setFont(new Font("Courier New", Font.BOLD, 20));
        level1Button.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                SoundManager.playSound("clickButton.wav");
                PlayThisLevelFrameLight playThisLevelFrame = new PlayThisLevelFrameLight(1, app, player);
                ChoseLevelFrame2Light.this.dispose();
            }
        });
        level1Button.setEnabled(true);
        buttonContainer1.add(level1Button);

        //Level 2 Button
        RoundedButton level2Button = new RoundedButton(0, 250, 250);
        level2Button.setPreferredSize(new Dimension(150, 100));
        level2Button.setText("LEVEL 2");
        level2Button.setFont(new Font("Courier New", Font.BOLD, 20));
        level2Button.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                SoundManager.playSound("clickButton.wav");
                PlayThisLevelFrameLight playThisLevelFrame = new PlayThisLevelFrameLight(2, app, player);
                ChoseLevelFrame2Light.this.dispose();
            }
        });
        level2Button.setEnabled(true);
        buttonContainer1.add(level2Button);

        //Level 3 Button
        RoundedButton level3Button = new RoundedButton(0, 250, 250);
        level3Button.setPreferredSize(new Dimension(150, 100));
        level3Button.setText("LEVEL 3");
        level3Button.setFont(new Font("Courier New", Font.BOLD, 20));
        level3Button.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                SoundManager.playSound("clickButton.wav");
                PlayThisLevelFrameLight playThisLevelFrame = new PlayThisLevelFrameLight(3, app, player);
                ChoseLevelFrame2Light.this.dispose();
            }
        });
        level3Button.setEnabled(true);
        buttonContainer1.add(level3Button);
        buttonWrapper.add(Box.createVerticalStrut(0));
        buttonWrapper.add(buttonContainer1);

        //Level 4 Button
        RoundedButton level4Button = new RoundedButton(0, 250, 250);
        level4Button.setPreferredSize(new Dimension(150, 100));
        level4Button.setText("LEVEL 4");
        level4Button.setFont(new Font("Courier New", Font.BOLD, 20));
        level4Button.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                SoundManager.playSound("clickButton.wav");
                PlayThisLevelFrameLight playThisLevelFrame = new PlayThisLevelFrameLight(4, app, player);
                ChoseLevelFrame2Light.this.dispose();
            }
        });
        level4Button.setEnabled(true);
        buttonContainer2.add(level4Button);

        //Level 5 Button
        RoundedButton level5Button = new RoundedButton(0, 250, 250);
        level5Button.setPreferredSize(new Dimension(150, 100));
        level5Button.setText("LEVEL 5");
        level5Button.setFont(new Font("Courier New", Font.BOLD, 20));
        level5Button.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                SoundManager.playSound("clickButton.wav");
                PlayThisLevelFrameLight playThisLevelFrame = new PlayThisLevelFrameLight(5, app, player);
                ChoseLevelFrame2Light.this.dispose();
            }
        });
        level5Button.setEnabled(true);
        buttonContainer2.add(level5Button);
        buttonWrapper.add(Box.createVerticalStrut(30));
        buttonWrapper.add(buttonContainer2);

        //back button
        JButton exit = new JButton("Exit");
        exit.setBounds(10,300,100,25);
        add(exit);
        exit.addActionListener(e -> {
            SoundManager.playSound("clickButton.wav");
            app.showScreen(app.PLAYER_SCREEN_MENU, player);
            ChoseLevelFrame2Light.this.dispose();
        });
        


        // Add wrapper to middlePanel using GridBagConstraints to center
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.anchor = GridBagConstraints.CENTER; // centers both horizontally & vertically
        middlePanel.add(buttonWrapper, gbc);

        return middlePanel;
    }

    //Method to unlock levels
    public void unlockLevel(int level) {
        if (level > 5) {
            return;
        }
        levelUnlocked[level] = 1;
    }

    //Method to get last level
    public int lastLevel() {
        int lastLevelUnlocked = 0;
        for (int i = 0; i < 5; i++) {
            if (levelUnlocked[i] == 1) {
                lastLevelUnlocked = i;
            }
        }
        return lastLevelUnlocked;
    }

}
