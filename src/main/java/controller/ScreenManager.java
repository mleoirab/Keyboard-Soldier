package controller;

import javax.swing.JFrame;
import javax.swing.JPanel;
import java.awt.CardLayout;
import screens.*;
import models.Player;

//class layout taken from this AI conversation: https://claude.ai/share/7d7e69b6-1746-42e0-8abe-be60baf1f664
public class ScreenManager extends JFrame{
    private CardLayout cardLayout;
    private JPanel screenContainer;
    private Player activePlayer;


    public static final String MENU = "MENU";
    public static final String LOGIN = "LOGIN";
    public static final String PLAYER = "PLAYER";
    public static final String PARENTAL = "PARENTAL";
    public static final String GAME = "GAME";
    public static final String LEADERBOARD = "LEADERBOARD";
    public static final String SHOP = "SHOP";
    public static final String CREATE_ACCOUNT = "CREATE_ACCOUNT";

    public ScreenManager(){
        cardLayout = new CardLayout();
        screenContainer = new JPanel(cardLayout);

        //adds all the screens we have
        screenContainer.add(new Menu(this), MENU);
        screenContainer.add(new Login(this), LOGIN);
        screenContainer.add(new CreateAccount(this), CREATE_ACCOUNT);
        screenContainer.add(new Leaderboard(this), LEADERBOARD);
        screenContainer.add(new ParentalControls(this), PARENTAL);
        screenContainer.add(new Shop(this), SHOP);

        add(screenContainer);
        setSize(800,600);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setVisible(true);

        //screen that opens when you boot up the game
        showScreen(MENU);
    }

    public void showScreen(String screenName){
        cardLayout.show(screenContainer, screenName);
    }

    public void setActivePlayer(Player player){
        activePlayer = player;
    }

    public Player getActivePlayer(){
        return activePlayer;
    }

}