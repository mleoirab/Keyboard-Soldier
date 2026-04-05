package screens;

import javax.swing.*;

import controller.GameEngine;
import controller.SoundManager;
import models.Player;

import java.awt.*;

//Player screen frame for level 1
public class PlayerScreenLevel1Frame {

    public PlayerScreenLevel1Frame() {
        this(null);
    }

    public PlayerScreenLevel1Frame(Player activePlayer) {
        //play music
        SoundManager.playLoopingSound("level music.wav");

        //Title of the level
        JLabel levelTitle = new JLabel();
        levelTitle.setText("LEVEL 1");
        levelTitle.setFont(new Font("Courier New", Font.BOLD, 25));
        levelTitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Set current level (static method called on class)
        GameEngine.setCurrentLevel(0); // Level 1 is index 0
        GameEngine gameEngine = new GameEngine();
        if (activePlayer != null) {
            gameEngine.setActivePlayer(activePlayer);
        }
        ZombiePanelLevel1 zombiePanelLevel1 = new ZombiePanelLevel1(gameEngine);

        //Add the player screen style
        PlayerScreenFrame playerLevel1ScreenFrame = new PlayerScreenFrame(levelTitle, zombiePanelLevel1, 1, gameEngine);

        playerLevel1ScreenFrame.setVisible(true);
    }

    public static void main(String[] args) {
        
        new PlayerScreenLevel1Frame();
    }
}
