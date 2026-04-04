package controller;

import javax.swing.JLabel;
import javax.swing.SwingUtilities;

import screens.PlayThisLevelFrame;
import screens.PlayerScreenFrame;

public class Main {
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new ScreenManager());
        GameEngine gameEngine = new GameEngine();
        //JLabel label = new JLabel("Keyboard Warrior");
        //SwingUtilities.invokeLater(() -> new PlayThisLevelFrame(1));
    }
}