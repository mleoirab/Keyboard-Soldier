package controller;

import java.awt.CardLayout;
import javax.swing.JFrame;
import javax.swing.JPanel;
import models.Player;
import screens.CreateAccount;
import screens.Leaderboard;
import screens.Login;
import screens.Menu;
import screens.ParentalControlScreen;
import screens.PlayerScreenMenu;
import screens.Shop;

//class layout taken from this AI conversation: https://claude.ai/share/7d7e69b6-1746-42e0-8abe-be60baf1f664
public class ScreenManager extends JFrame {
    private CardLayout cardLayout;
    private JPanel screenContainer;
    private Player activePlayer;
    private PlayerScreenMenu playerScreenMenu;
    private Shop shop;
    private JFrame frame;

    public static final String MENU = "MENU";
    public static final String LOGIN = "LOGIN";
    public static final String PLAYER = "PLAYER";
    public static final String PARENTAL = "PARENTAL";
    public static final String GAME = "GAME";
    public static final String LEADERBOARD = "LEADERBOARD";
    public static final String SHOP = "SHOP";
    public static final String CREATE_ACCOUNT = "CREATE_ACCOUNT";
    public static final String PLAYER_SCREEN_MENU = "PLAYER_SCREEN_MENU";
    public static final String PLAY_THIS_LEVEL = "PLAY_THIS_LEVEL";
    public static final String TUTORIAL = "TUTORIAL";

    public ScreenManager() {
        cardLayout = new CardLayout();
        screenContainer = new JPanel(cardLayout);
        frame = new JFrame("Keyboard Soldier");

        // adds all the screens we have
        screenContainer.add(new Menu(this), MENU);
        screenContainer.add(new Login(this), LOGIN);
        screenContainer.add(new CreateAccount(this), CREATE_ACCOUNT);
        screenContainer.add(new Leaderboard(this), LEADERBOARD);
        screenContainer.add(new ParentalControlScreen(this), PARENTAL);

        shop = new Shop(this);
        screenContainer.add(shop, SHOP);

        playerScreenMenu = new PlayerScreenMenu(this, activePlayer);
        screenContainer.add(playerScreenMenu, PLAYER_SCREEN_MENU);

        //screenContainer.add(new Tutorial(this), TUTORIAL);
        //screenContainer.add(new PlayThisLevelFrame(this), PLAY_THIS_LEVEL);
        frame.add(screenContainer);
        frame.setSize(800, 600);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);

        // screen that opens when you boot up the game
        showScreen(MENU);
    }

    public void showScreen(String screenName) {
        cardLayout.show(screenContainer, screenName);
    }

    public void showScreen(String screenName, Player player) {
        if (player != null) {
            setActivePlayer(player);
            playerScreenMenu.setCurrentPlayer(player);
            shop.setCurrentPlayer(player);
        }
        cardLayout.show(screenContainer, screenName);
    }

    public void onLoginSuccess(Player player) {
        SoundManager.setSoundEnabled(player.getSettings().isOnSoundMode());
        showScreen(PLAYER_SCREEN_MENU, player);
    }

    public void onLogout() {
        setActivePlayer(null);
        playerScreenMenu.setCurrentPlayer(null);
        shop.setCurrentPlayer(null);
        SoundManager.setSoundEnabled(true);
        showScreen(MENU);
    }

    public void setActivePlayer(Player player) {
        activePlayer = player;
    }

    public Player getActivePlayer() {
        return activePlayer;
    }

    // public void darkModeToggle(boolean isDarkModeOn) {
    //     if (isDarkModeOn) {
    //         frame.getContentPane().setBackground(Color.DARK_GRAY);
    //     } else {
    //         frame.getContentPane().setBackground(Color.BLUE);
    //     }
    // }
}
