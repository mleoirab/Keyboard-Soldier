package screens;

import javax.swing.*;

import controller.GameEngine;
import controller.SoundManager;
import models.Player;

import java.awt.*;

public class PlayerScreenLevel5Frame {
    public PlayerScreenLevel5Frame() {
        this(null);
    }

    public PlayerScreenLevel5Frame(Player activePlayer) {
        //play music
        SoundManager.playLoopingSound("level music.wav");

        //Title of the level
        JLabel levelTitle = new JLabel();
        levelTitle.setText("LEVEL 5");
        levelTitle.setFont(new Font("Courier New", Font.BOLD, 25));
        levelTitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        //Add the player screen style
        // Set current level using static method
        GameEngine.setCurrentLevel(4); // Level 5 is index 4
        GameEngine gameEngine = new GameEngine();
        if (activePlayer != null) {
            gameEngine.setActivePlayer(activePlayer);
        }
        ZombiePanelLevel5 zombiePanelLevel5 = new ZombiePanelLevel5(gameEngine);
        PlayerScreenFrame playerLevel5ScreenFrame = new PlayerScreenFrame(levelTitle, zombiePanelLevel5, 5, gameEngine);

        playerLevel5ScreenFrame.setVisible(true);

    }

        public static void main(String[] args) {
            new PlayerScreenLevel5Frame();
        }
}