package main.java.screens;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import main.java.controller.ScreenManager;

public class Leaderboard extends JPanel implements ActionListener {
    private ScreenManager app;
    private JLabel leaderboard;
    private JLabel player1;
    private JLabel player2;
    private JLabel player3;
    private JButton back;

    public Leaderboard(ScreenManager app){
        this.app = app;
        setLayout(null);

        leaderboard = new JLabel("High scores");
        leaderboard.setBounds(10,10,300,25);
        add(leaderboard);

        //the text in player 1 through 10 labels will be the username and score of the player, it's top 3 right now for time
        //if there's no data it will say that, but I don't yet know how to use the JSON files, so I don't know how to do that

        back = new JButton("Back");
        back.setBounds(10,30,100,25);
        back.addActionListener(this);
        add(back);
    }

    public void actionPerformed(ActionEvent e){
        if(e.getSource()== back){
            app.showScreen(ScreenManager.MENU);
        }
    }
}


