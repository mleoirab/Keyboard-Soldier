package screens;

import javax.swing.*;
import java.awt.event.*;
import controller.ScreenManager;

public class Menu extends JPanel implements ActionListener {

    private ScreenManager app;

    private JLabel title, creditspt1, creditspt2;
    private JButton login, highScores, tutorial, controls, exit;

    private JFrame frame; // needed for standalone mode

    // Constructor WITH ScreenManager
    public Menu(ScreenManager app) {
        this.app = app;
        setupUI();
    }

    // Constructor WITHOUT ScreenManager
    public Menu() {
        frame = new JFrame("Keyboard Soldier");

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setResizable(true);
        frame.setSize(1000, 800);
        frame.setLayout(null);
        
        setupUI();

        this.setBounds(0, 0, 1000, 800);


        frame.add(this);
        frame.setVisible(true);
    }

    //Button Helper
    private void setupUI() {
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
    }

    // How the buttons work
    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == login) {
            handleNavigation(ScreenManager.LOGIN);
        }

        else if (e.getSource() == highScores) {
            handleNavigation(ScreenManager.LEADERBOARD);
        }

        else if (e.getSource() == controls) {
            handleNavigation(ScreenManager.PARENTAL);
        }

        else if (e.getSource() == tutorial) {
            // you said tutorial uses custom frame already
            new PlayerTutorialScreen1Frame();
            closeMenuIfStandalone();
        }

        else if (e.getSource() == exit) {
            System.exit(0);
        }
    }

    
    private void handleNavigation(String screen) {
        if (app != null) {
            // using ScreenManager
            app.showScreen(screen);
        } else {
            // standalone → launch ScreenManager and switch
            ScreenManager manager = new ScreenManager();
            manager.showScreen(screen);
            closeMenuIfStandalone();
        }
    }

    
    private void closeMenuIfStandalone() {
        if (frame != null) {
            frame.dispose();
        }
    }
}