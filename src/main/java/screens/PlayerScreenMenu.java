package screens;

import javax.swing.*;
import java.awt.*;

import controller.ScreenManager;
import controller.SoundManager;
import models.Player;
import models.ScreenPlayerDatabase;
import controller.GameEngine;
import controller.SoundManager;

/** The main menu screen that the player sees after logging in. From here they can select a level to play, view their stats, or go to the shop. 
 * @author Fatima Bala
 * @version 1.0
*/
public class PlayerScreenMenu extends JPanel  {
    /** The screen manager for handling screen transitions. */
    private ScreenManager app;
    /** The currently logged in player. */
    private Player currentPlayer;
    /** Button to go to the level select screen. */
    private RoundedButton selectLevelButton;
    /** Button to go to the stats screen. */
    private RoundedButton statsButton;
    /** Button to go to the shop screen. */
    private RoundedButton shopButton;
    /** Button to log out. */
    private RoundedButton logoutButton;
    /** Toggle button for sound settings. */
    private JToggleButton soundToggle;
    /** Toggle button for dark mode settings. */
    private JToggleButton darkModeToggle;
    public boolean isDarkMode = true;

    private GameEngine gameEngine;

    /** Constructor for the player screen menu.
     * @param app The screen manager for handling screen transitions.
     * @param currentPlayer The currently logged in player whose data will be displayed and modified in
     */
    public PlayerScreenMenu(ScreenManager app) {
        this.app = app;
        this.currentPlayer = app.getActivePlayer();
        this.setUI();
    }

    /**
     * Sets the current player and updates the toggle button states to reflect the player's settings.
     * @param currentPlayer The player whose settings will be reflected in the UI.
     */
    public void setCurrentPlayer(Player currentPlayer, boolean isDarkMode) {
        this.currentPlayer = app.getActivePlayer();
        this.isDarkMode = isDarkMode;
        syncToggleState();
    }

    /** Sets up the UI components for the player screen menu. */
    public void setUI() {
        SoundManager.stopLoopingSound();
        this.setLayout(new BorderLayout());
        this.setBackground(Color.BLUE);

        // Set up title
        this.add(getTopPanel(), BorderLayout.NORTH);

        //Set up middle panel with buttons
        this.add(getMiddlePanel(), BorderLayout.CENTER);

        //Set up bottom panel for sound and dark mode toggles
        this.add(getCornerPanel(), BorderLayout.SOUTH);
    }

    /** Synchronizes the state of the toggle buttons with the current player's settings. */
    private void syncToggleState() {
        if (soundToggle != null) {
            boolean soundOn = currentPlayer == null || currentPlayer.getSettings().isOnSoundMode();
            soundToggle.setSelected(soundOn);
            soundToggle.setText(soundOn ? "SOUND: ON" : "SOUND: OFF");
        }

        if (darkModeToggle != null) {
            boolean darkModeOn = currentPlayer != null && currentPlayer.getSettings().isDarkMode();
            darkModeToggle.setSelected(darkModeOn);
            darkModeToggle.setText(darkModeOn ? "DARK MODE: ON" : "DARK MODE: OFF");
        }
    }

        
    public JPanel getTopPanel() {
        JPanel topPanel = new JPanel();
        topPanel.setBackground(Color.BLUE);
        topPanel.setLayout(new BorderLayout());

        JLabel title = new JLabel("KEYBOARD SOLDIER");
        title.setFont(new Font("Courier New", Font.BOLD, 40));
        title.setForeground(Color.YELLOW);
        title.setHorizontalAlignment(JLabel.CENTER);

        topPanel.add(title, BorderLayout.CENTER);
        topPanel.setBorder(BorderFactory.createEmptyBorder(30, 0, 20, 0));

        return topPanel;
    }

    /**Middle panel that will hold the buttons*/
    public JPanel getMiddlePanel () {
        JPanel panel = new JPanel();
        panel.setBackground(Color.BLUE);
        panel.setLayout(new BorderLayout());

        //Button container
        JPanel buttonContainer = new JPanel(new GridLayout(2, 2, 20, 20));
        buttonContainer.setBackground(Color.BLUE);
        buttonContainer.setBorder(BorderFactory.createEmptyBorder(30, 100, 30, 100));

        selectLevelButton = new RoundedButton(160, 120, 200);
        selectLevelButton.setPreferredSize(new Dimension(250, 60));
        selectLevelButton.setText("PLAY");
        selectLevelButton.setFont(new Font("Courier New", Font.BOLD, 20));
        selectLevelButton.addActionListener(e -> {
            SoundManager.playSound("clickButton.wav");
            if (isDarkMode) {
                new ChoseLevelFrame1(app, currentPlayer);
            } else {
                new ChoseLevelFrame1Light(app, currentPlayer);
            }
        });

        statsButton = new RoundedButton(160, 120, 200);
        statsButton.setPreferredSize(new Dimension(250, 60));
        statsButton.setText("STATS");
        statsButton.setFont(new Font("Courier New", Font.BOLD, 20));
        statsButton.addActionListener(e -> {
                    SoundManager.playSound("clickButton.wav");
                    StatisticsFrame statsFrame = new StatisticsFrame(app, this.currentPlayer, isDarkMode);
                });


        shopButton = new RoundedButton(160, 120, 200);
        shopButton.setPreferredSize(new Dimension(250, 60));
        shopButton.setText("SHOP");
        shopButton.setFont(new Font("Courier New", Font.BOLD, 20));
        shopButton.addActionListener(e -> {
            SoundManager.playSound("clickButton.wav");
            app.showScreen(ScreenManager.SHOP);
        });
        
        logoutButton = new RoundedButton(160, 120, 200);
        logoutButton.setPreferredSize(new Dimension(250, 60));
        logoutButton.setText("GO BACK");
        logoutButton.setFont(new Font("Courier New", Font.BOLD, 20));
        logoutButton.addActionListener(e -> {
            SoundManager.playSound("clickButton.wav");
            app.onLogout();
        });

        // Add buttons to container
        buttonContainer.add(selectLevelButton);
        buttonContainer.add(statsButton);
        buttonContainer.add(shopButton);
        buttonContainer.add(logoutButton);

        return buttonContainer;
    }

    /** Panel to contain sound and dark mode toggles */
    public JPanel getCornerPanel() {
        JPanel panel = new JPanel();
        panel.setBackground(Color.BLUE);
        panel.setLayout(new FlowLayout(FlowLayout.RIGHT, 20, 10));
        panel.setOpaque(false);

        soundToggle = new JToggleButton("SOUND: ON");
        soundToggle.setOpaque(false);
        soundToggle.setFont(new Font("Courier New", Font.BOLD, 14));
        soundToggle.addActionListener(e -> {
            boolean isOn = soundToggle.isSelected();

            if (currentPlayer == null) {
                return;
            }

            SoundManager.setSoundEnabled(isOn);
            currentPlayer.getSettings().setOnSoundMode(isOn);
            ScreenPlayerDatabase.updatePlayer(currentPlayer);

            // Play click sound only if sound is being turned ON, or just update state if turning OFF
            if (isOn) {
                SoundManager.playSound("clickButton.wav");
            } else {
                SoundManager.stopLoopingSound();
            }

            soundToggle.setText(isOn ? "Sound: ON" : "Sound: OFF");
        });

        darkModeToggle = new JToggleButton("DARK MODE: OFF");
        darkModeToggle.setOpaque(false);
        darkModeToggle.setFont(new Font("Courier New", Font.BOLD, 14));
        darkModeToggle.addActionListener(e -> {
            SoundManager.playSound("clickButton.wav");
            boolean isOn = darkModeToggle.isSelected();

            if (currentPlayer == null) {
                return;
            }

            currentPlayer.getSettings().setDarkMode(isOn);
            
            ScreenPlayerDatabase.updatePlayer(currentPlayer);

            darkModeToggle.setText(isOn ? "DARK MODE: ON" : "DARK MODE: OFF");
            isDarkMode = isOn;
            app.isDarkMode = isOn;
            
            this.setBackground(isOn ? Color.BLUE : new Color(204, 229, 255)); 
            updateAllBackgrounds(this, getBackground());
            // Recreate screens that depend on dark mode
            if (app.shop != null) {
                 app.screenContainer.remove(app.shop);
                app.shop = new Shop(app, isOn);
                app.screenContainer.add(app.shop, ScreenManager.SHOP);
    }
            
        });
        panel.add(soundToggle);
        panel.add(darkModeToggle);

        syncToggleState();

        return panel;
    }

    private void updateAllBackgrounds(Component comp, Color bg) {
    comp.setBackground(bg);
    if (comp instanceof Container) {
        for (Component child : ((Container) comp).getComponents()) {
            updateAllBackgrounds(child, bg);
        }
    }
}


    public static void main(String[] args) {
        ScreenManager app = new ScreenManager();
    }
}
