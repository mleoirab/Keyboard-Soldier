package screens;

import javax.swing.*;

import controller.GameEngine;
import controller.SoundManager;

import java.awt.*;

import models.Player;

public class PlayerScreenLevel4Frame {
    public PlayerScreenLevel4Frame() {
        this(null);
    }

    public PlayerScreenLevel4Frame(Player activePlayer) {
        //play music
        SoundManager.playLoopingSound("level music.wav");

        //Title of the level
        JLabel levelTitle = new JLabel();
        levelTitle.setText("LEVEL 4");
        levelTitle.setFont(new Font("Courier New", Font.BOLD, 25));
        levelTitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        //Add the player screen style
        // Set current level using static method
        GameEngine.setCurrentLevel(3); // Level 4 is index 3
        GameEngine gameEngine = new GameEngine();
        if (activePlayer != null) {
            gameEngine.setActivePlayer(activePlayer);
        }
        ZombiePanelLevel4 zombiePanelLevel4 = new ZombiePanelLevel4(gameEngine);
        PlayerScreenFrame playerLevel4ScreenFrame = new PlayerScreenFrame(levelTitle, zombiePanelLevel4, 4, gameEngine);


        playerLevel4ScreenFrame.setVisible(true);

    }

        public static void main(String[] args) {
            new PlayerScreenLevel4Frame();
        }
}
