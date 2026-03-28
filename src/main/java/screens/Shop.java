package main.java.screens;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JButton;
import main.java.controller.ScreenManager;

public class Shop extends JPanel implements ActionListener {
    private ScreenManager app;
    private JLabel powerupName;
    private JLabel purchace;
    private JButton buy;
    private JButton exit;

    public Shop(ScreenManager app){
        this.app = app;
        setLayout(null);

        powerupName = new JLabel("Extra life");
        powerupName.setBounds(10,20,100,25);
        add(powerupName);

        purchace = new JLabel("Purchace for 10 coins?");
        purchace.setBounds(10,40,100,25);
        add(purchace);

        buy = new JButton("Buy?");
        buy.setBounds(10,60,100,25);
        add(buy);

        exit = new JButton("return to game");
        exit.setBounds(10,80,100,25);
        add(exit);
    }
    
    public void actionPerformed(ActionEvent e) {
        if(e.getSource()==buy){
            //remove the coins from the account and add the powerup to their account
        }
        if(e.getSource()==exit){
            //goes back to gameplay/game over screen, will be implemented when it gets adde
            //app.showScreen(ScreenManager.MENU);
        }
    }
    
}
