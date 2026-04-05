package screens;

import javax.swing.*;

import controller.GameEngine;
import controller.SoundManager;

import java.awt.*;

import models.Player;

public class PlayerScreenLevel3Frame {
    public PlayerScreenLevel3Frame() {
        this(null);
    }

    public PlayerScreenLevel3Frame(Player activePlayer) {
        //play music
        SoundManager.playLoopingSound("level music.wav");

        //Title of the level
        JLabel levelTitle = new JLabel();
        levelTitle.setText("LEVEL 3");
        levelTitle.setFont(new Font("Courier New", Font.BOLD, 25));
        levelTitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Set current level (static method called on class)
        GameEngine.setCurrentLevel(2); // Level 3 is index 2
        GameEngine gameEngine = new GameEngine();
        if (activePlayer != null) {
            gameEngine.setActivePlayer(activePlayer);
        }
        ZombiePanelLevel3 zombiePanelLevel3 = new ZombiePanelLevel3(gameEngine);
        PlayerScreenFrame playerLevel3ScreenFrame = new PlayerScreenFrame(levelTitle, zombiePanelLevel3, 3, gameEngine);

        playerLevel3ScreenFrame.setVisible(true);

    }

    
}
