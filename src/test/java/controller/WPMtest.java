package tests.java.controller;

import javax.swing.*;

import main.java.controller.GameEngine;

import java.awt.*;
import java.awt.event.*;

public class WPMtest {
    static GameEngine gameEngine = new GameEngine();
    static int timerValue = 0;
    private static String targetText = "The quick brown fox jumps over the lazy dog";
    public static void main(String[] args) {
        JFrame frame = new JFrame("WPM test");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 250);
        frame.setLayout(new FlowLayout());
        
        JTextField inputField = new JTextField(20);
        JLabel liveLabel = new JLabel("CurrentWPM: 0");
        JLabel typeThis = new JLabel("Please type: " + targetText);
        JLabel accuracy = new JLabel("Accuracy: 0.0%");

        JLabel timerLabel = new JLabel("0");
        timerLabel.setFont(new Font("Arial", Font.BOLD, 48));

        Timer timer = new Timer(1000, e -> {
            timerValue += 1;
            timerLabel.setText(String.valueOf(timerValue));
        });

        gameEngine.startGame(timer);
        
        inputField.addKeyListener(new KeyAdapter() {
            public void keyReleased(KeyEvent e) {
                String text = inputField.getText();
                float gameAccuracy = gameEngine.calcualteAccuracy(targetText.toCharArray(), text.toCharArray());
                liveLabel.setText("CurrentWPM: " + gameEngine.calculateCurrentWPM(timerValue, text));
                accuracy.setText("Accuracy: " + String.format("%.1f", gameAccuracy) + "%");
            }
        });
        
        frame.add(new JLabel("Type here:"));
        frame.add(inputField);
        frame.add(liveLabel);
        frame.add(typeThis);
        frame.add(accuracy);
        frame.add(timerLabel);
        frame.setVisible(true);
    }
}
