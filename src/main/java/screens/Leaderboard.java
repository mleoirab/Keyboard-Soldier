package screens;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import controller.ScreenManager;
import models.HighScoreDatabase;

public class Leaderboard extends JPanel implements ActionListener {
    private ScreenManager app;
    private JLabel leaderboardText;
    private JButton back;

    public Leaderboard(ScreenManager app){
        this.app = app;
        setLayout(null);      

        leaderboardText = new JLabel("High scores");
        leaderboardText.setBounds(10,10,300,25);
        add(leaderboardText);

        //the text in player 1 through 10 labels will be the username and score of the player, it's top 3 right now for time
        //if there's no data it will say that, but I don't yet know how to use the JSON files, so I don't know how to do that

        back = new JButton("Back");
        back.setBounds(10,300,100,25);
        back.addActionListener(this);
        add(back);

        //method taken from this AI conversation https://claude.ai/share/39cecd06-c9f9-4a72-a034-bc2f3a554376
        List<HighScoreDatabase.HighScore> leaderboard = HighScoreDatabase.getTopTen();
        
        for(int i = 0; i < leaderboard.size(); i++){
            HighScoreDatabase.HighScore entry = leaderboard.get(i);
            JLabel scoreLabel = new JLabel((i+1) + ". " + entry.username + " - " + entry.highestScore);
            scoreLabel.setBounds(10, 40 + (i * 30), 300, 25);
            add(scoreLabel);
        }
    }

    public void actionPerformed(ActionEvent e){
        if(e.getSource()== back){
            app.showScreen(ScreenManager.MENU);
        }
    }
}


