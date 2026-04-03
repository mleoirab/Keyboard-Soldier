package screens;

import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.JButton;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import controller.ScreenManager;
import controller.SoundManager;


public class Menu extends JPanel implements ActionListener{
    private ScreenManager app;
    private static JLabel title;
    private static JLabel creditspt1;
    private static JLabel creditspt2;
    private static JButton login;
    private static JButton tutorial;
    private static JButton controls;
    private static JButton exit;
    private static JButton highScores;

    public Menu(ScreenManager app) { 
        this.app=app;

        setLayout(null);

        title = new JLabel("Keyboard Soldier");
        title.setBounds(10,20,300,25);
        add(title);

        creditspt1 = new JLabel("Created in 2026 winter semester for CS 2212");
        creditspt1.setBounds(10,40,300,25);
        add(creditspt1);

        creditspt2 = new JLabel("Created by : names");
        creditspt2.setBounds(10,60,300,25);
        add(creditspt2);

        login = new JButton("Login");
        login.setBounds(10,100,200,25);
        login.addActionListener(this);
        add(login);
        
        highScores = new JButton("View High Scores");
        highScores.setBounds(10,130,200,25);
        highScores.addActionListener(this);
        add(highScores);

        tutorial = new JButton("Tutorial");
        tutorial.setBounds(10,160,200,25);
        tutorial.addActionListener(this);
        add(tutorial);

        controls = new JButton("Parental/Teacher Controls");
        controls.setBounds(10,190,200,25);
        controls.addActionListener(this);
        add(controls);

        exit = new JButton("Exit");
        exit.setBounds(10,220,200,25);
        exit.addActionListener(this);
        add(exit);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent e){
        SoundManager.playSound("clickButton.wav");
        //uncomment as screens get added for realzies
        
        if(e.getSource() == login){
           app.showScreen(ScreenManager.LOGIN);
        }
        else if(e.getSource() == highScores){
            app.showScreen(ScreenManager.LEADERBOARD);
        }
        else if(e.getSource() == tutorial){
            //app.showScreen(ScreenManager.TUTORIAL);
        }
        else if(e.getSource() == controls){
            app.showScreen(ScreenManager.PARENTAL);
        }
        else if(e.getSource() == exit){
            System.exit(0);
        }
        
    }

    //Constructor that will be used in Miracle's Screens
    public Menu() {
        setLayout(null);

        title = new JLabel("Keyboard Soldier");
        title.setBounds(10,20,300,25);
        add(title);

        creditspt1 = new JLabel("Created in 2026 winter semester for CS 2212");
        creditspt1.setBounds(10,40,300,25);
        add(creditspt1);

        creditspt2 = new JLabel("Created by : names");
        creditspt2.setBounds(10,60,300,25);
        add(creditspt2);

        login = new JButton("Login");
        login.setBounds(10,100,200,25);
        login.addActionListener(this);
        add(login);

        highScores = new JButton("View High Scores");
        highScores.setBounds(10,130,200,25);
        highScores.addActionListener(this);
        add(highScores);

        tutorial = new JButton("Tutorial");
        tutorial.setBounds(10,160,200,25);
        tutorial.addActionListener(this);
        add(tutorial);

        controls = new JButton("Parental/Teacher Controls");
        controls.setBounds(10,190,200,25);
        controls.addActionListener(this);
        add(controls);

        exit = new JButton("Exit");
        exit.setBounds(10,220,200,25);
        exit.addActionListener(this);
        add(exit);

        setVisible(true);
    }
}