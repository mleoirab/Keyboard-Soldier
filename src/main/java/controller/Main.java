package controller;

import javax.swing.SwingUtilities;

import models.Player;
import models.ScreenPlayerDatabase;

// import screens.PlayThisLevelFrame;
// import screens.PlayerScreenFrame;
import screens.PlayerScreenLevel1Frame;
import screens.PlayerScreenLevel2Frame;
import screens.PlayerScreenLevel3Frame;
import screens.PlayerScreenLevel4Frame;
import screens.PlayerScreenLevel5Frame;
import screens.ChoseLevelFrame1;
import screens.GameOverScreen;
import screens.ChoseLevelFrame2;



public class Main {
    
    public static void main(String[] args) {
        // GameEngine gameEngine = new GameEngine();
        // Player accessPlayer = new Player("TestUser", "TestPassword", "GHNEW");
        // ScreenPlayerDatabase.addPlayer(accessPlayer); 
<<<<<<< HEAD
        SwingUtilities.invokeLater(() -> new ScreenManager());
=======

        //this starts the menu
        SwingUtilities.invokeLater(() -> new ScreenManager());


>>>>>>> adc541299627f66881c1684c7046afb704a3ff7b
        //JLabel label = new JLabel("Keyboard Warrior");
        //SwingUtilities.invokeLater(() -> new PlayerScreenLevel2Frame());
        //SwingUtilities.invokeLater(() -> new PlayerScreenLevel1Frame());
        //SwingUtilities.invokeLater(() -> new PlayerScreenLevel3Frame());
        //SwingUtilities.invokeLater(() -> new PlayerScreenLevel4Frame());
        //SwingUtilities.invokeLater(() -> new PlayerScreenLevel5Frame());
        //SwingUtilities.invokeLater(() -> new ChoseLevelFrame1());
        //SwingUtilities.invokeLater(() -> new ChoseLevelFrame2());
        //SwingUtilities.invokeLater(() -> new GameOverScreen(gameEngine, accessPlayer, 1, 0));
    }
    
}