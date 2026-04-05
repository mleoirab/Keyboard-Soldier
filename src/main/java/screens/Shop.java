package screens;

/**
 * Shop screen for the player to buy powerups, handles the visible parts as well as purchacing and adding to account functions
 * @author Matthew Horack
 * @version 1.0
 */

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.Color;

import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JButton;
import controller.ScreenManager;
import controller.SoundManager;
import models.Player;
import models.ScreenPlayerDatabase;

public class Shop extends JPanel implements ActionListener {
    private ScreenManager app;
    private JLabel label;
    private JLabel coinsLabel;
    private int numCoins;
    private JLabel powerup1;
    private JLabel powerup2;
    private JLabel powerup3;
    private JLabel purchace;
    private JButton buy1;
    private JButton buy2;
    private JButton buy3;
    private JButton exit;
    private Player activePlayer;
    private int price1;
    private int price2;
    private int price3;
    private JLabel confirmed;
    private JLabel notEnoughCoins;
    private JLabel numPowerups1;
    private JLabel numPowerups2;
    private JLabel numPowerups3;

    /**
     * Called by ScreenManager to make the screen visible
     * @param app the ScreenManager class that is passed between all screens and makes all screens callable from one place
     */
    public Shop(ScreenManager app,  boolean isDarkMode) {

        this.app = app;
        setLayout(null);

        // Set background depending on dark mode
        if (isDarkMode) {
            setBackground(Color.BLUE); // dark mode color
        } else {
            setBackground(new Color(204, 229, 255)); // light mode color
        }

        price1 = 10;
        price2 = 20;
        price3 = 30;

        activePlayer = app.getActivePlayer();

        label = new JLabel("Purchace Powerups to Get Through The Next Level!");
        label.setBounds(10,10,500,25);
        add(label);

        numCoins = activePlayer.getProgress().getCoins();
        
        coinsLabel = new JLabel("Coins: "+ numCoins);
        coinsLabel.setBounds(600,10,100,25);
        add(coinsLabel);

        confirmed = new JLabel("");
        confirmed.setBounds(10,400,500,25);
        add(confirmed);
        confirmed.setVisible(false);

        notEnoughCoins = new JLabel("Not enough coins to buy powerup!");
        notEnoughCoins.setBounds(10,400,500,25);
        add(notEnoughCoins);
        notEnoughCoins.setVisible(false);

        

        //extra life powerup
        powerup1 = new JLabel("Extra life");
        powerup1.setBounds(10,40,100,25);
        add(powerup1);

        purchace = new JLabel("Purchace for " + price1 + " coins?");
        purchace.setBounds(10,70,300,25);
        add(purchace);

        buy1 = new JButton("Buy");
        buy1.setBounds(10,100,100,25);
        add(buy1);

        buy1.addActionListener(e -> {
            SoundManager.playSound("clickButton.wav");
            confirmPurchace("Extra Life", price1);
        });

        //Reduce time powerup
        powerup2 = new JLabel("Reduce Time");
        powerup2.setBounds(200,40,100,25);
        add(powerup2);

        purchace = new JLabel("Purchace for " + price2 + " coins?");
        purchace.setBounds(200,70,300,25);
        add(purchace);

        buy2 = new JButton("Buy");
        buy2.setBounds(200,100,100,25);
        add(buy2);

        buy2.addActionListener(e -> {
            SoundManager.playSound("clickButton.wav");
            confirmPurchace("Reduce Time", price2);
        });

        //killZombie power up
        powerup3 = new JLabel("Kill Zombie");
        powerup3.setBounds(400,40,100,25);
        add(powerup3);

        purchace = new JLabel("Purchace for " + price3 + " coins?");
        purchace.setBounds(400,70,300,25);
        add(purchace);

        buy3 = new JButton("Buy");
        buy3.setBounds(400,100,100,25);
        add(buy3);

        numPowerups1 = new JLabel("You have a extra life powerup!");
        numPowerups1.setBounds(10, 300, 400, 25);
        add(numPowerups1);
        if(activePlayer.getProgress().getPowerUps()[0] == false){
            numPowerups1.setVisible(false);
        }

        numPowerups2 = new JLabel("You have a time powerup!");
        numPowerups2.setBounds(10, 330, 400, 25);
        add(numPowerups2);
        if(activePlayer.getProgress().getPowerUps()[1] == false){
            numPowerups2.setVisible(false);
        }

        numPowerups3 = new JLabel("You have a clear zombie powerup!");
        numPowerups3.setBounds(10, 360, 460, 25);
        add(numPowerups3);
        if(activePlayer.getProgress().getPowerUps()[2] == false){
            numPowerups3.setVisible(false);
        }


        buy3.addActionListener(e -> {
            SoundManager.playSound("clickButton.wav");
            confirmPurchace("Kill Zombie", price3);
        });

        exit = new JButton("exit");
        exit.setBounds(10,200,100,25);
        add(exit);

        exit.addActionListener(e -> {
                SoundManager.playSound("clickButton.wav");
                app.showScreen(app.PLAYER_SCREEN_MENU, activePlayer);
            });
    }
    
    /**
     * Handles purchacing a powerup by deducting the proper number of coins from their account as well as adding the powerup to their account
     * @param powerup the name of the powerup the user is purchasing
     * @param coinsSpent the number of coins the powerup costs
     */
    public void confirmPurchace(String powerup, int coinsSpent){
        confirmed.setVisible(false);
        notEnoughCoins.setVisible(false);
        revalidate();
        repaint();
        
        int currentCoins = activePlayer.getProgress().getCoins();
        if(currentCoins-coinsSpent < 0){
            notEnoughCoins.setVisible(true);
            revalidate();
            repaint();
        }
        else{
            activePlayer.getProgress().setCoins(currentCoins-coinsSpent);
            ScreenPlayerDatabase.updatePlayer(activePlayer);
            confirmed.setText("Bought "+ powerup + "powerup for " + coinsSpent + " coins");
            confirmed.setVisible(true);
            coinsLabel.setText("Coins: " + activePlayer.getProgress().getCoins());

            //add powerups to account
            if(powerup.equals("Extra Life")){
                Boolean[] currentPowerups = activePlayer.getProgress().getPowerUps();
                currentPowerups[0] = true;
                numPowerups1.setVisible(true);
                activePlayer.getProgress().setPowerUps(currentPowerups);
                revalidate();
                repaint();
            }
            else if(powerup.equals("Reduce Time")){
                Boolean[] currentPowerups = activePlayer.getProgress().getPowerUps();
                currentPowerups[1] = true;
                numPowerups2.setVisible(true);
                activePlayer.getProgress().setPowerUps(currentPowerups);
                revalidate();
                repaint();
            }
            else if(powerup.equals("Kill Zombie")){
                Boolean[] currentPowerups = activePlayer.getProgress().getPowerUps();
                currentPowerups[2] = true;
                numPowerups3.setVisible(true);
                activePlayer.getProgress().setPowerUps(currentPowerups);
                revalidate();
                repaint();
            }

            revalidate();
            repaint();
        }
    }


    @Override
    public void actionPerformed(ActionEvent e) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'actionPerformed'");
    }
    
}
