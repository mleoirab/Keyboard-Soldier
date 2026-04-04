package screens;

/**
 * Displays the leaderboard of the top 10 players in the game
 * @author Matthew Horack
 * @version 1.0
 */

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Comparator;
import java.util.List;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import controller.ScreenManager;
import controller.SoundManager;
import models.Player;
import models.ScreenPlayerDatabase;

public class Leaderboard extends JPanel implements ActionListener {
    private ScreenManager app;
    private JLabel leaderboardText;
    private JButton back;

    /**
     * Displays the leaderboard of the top 10 players in the game
     * @param app A ScreenManager that lets all the screens interact with each other
     */
    public Leaderboard(ScreenManager app){
        this.app = app;
        setLayout(null);

        leaderboardText = new JLabel("High scores");
        leaderboardText.setBounds(10,10,300,25);
        add(leaderboardText);

        back = new JButton("Back");
        back.setBounds(10,400,100,25);
        back.addActionListener(this);
        add(back);

        List<Player> players = ScreenPlayerDatabase.loadPlayers();
        players.sort(Comparator.comparingInt(
            (Player p) -> p.getStatistics().getPlayerMaxHighScore()
        ).reversed());

        int limit = Math.min(10, players.size());
        for (int i = 0; i < limit; i++) {
            Player p = players.get(i);
            int score = p.getStatistics().getPlayerMaxHighScore();
            JLabel scoreLabel = new JLabel((i + 1) + ". " + p.getUsername() + " - " + score);
            scoreLabel.setBounds(10, 40 + (i * 30), 300, 25);
            add(scoreLabel);
        }
    }

    public void actionPerformed(ActionEvent e){
        if(e.getSource()== back){
            SoundManager.playSound("clickButton.wav");
            app.showScreen(ScreenManager.MENU);
        }
    }
}
