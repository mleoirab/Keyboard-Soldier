package screens;

import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.JButton;

import java.awt.Button;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

import controller.ScreenManager;
import models.Player;
import models.HighScoreDatabase;
import models.ScreenPlayerDatabase;

public class ParentalControls extends JPanel implements ActionListener {
    private ScreenManager app;
    private JLabel passwordLabel;
    private JTextField passwordText;
    private JButton confirm;
    private JLabel unsucsessful;

    private JButton resetPasswordButton;
    private JButton resetStatisticsButton;
    private JButton resetGlobalButton;

    private JLabel studentUserLabel;
    private JTextField studentUserText;
    private JButton acceptChange;
    private JLabel newPasswordLabel;
    private JTextField newPasswordText;
    
    private JLabel actionSucsess;
    private JLabel actionFailure;
    private JButton exit;

    private String username;
    private Player player;
    private String newPassword;

    //0, nothing has happened, 1, in reset password, 2 in reset statistics
    private int flag;


    public ParentalControls(ScreenManager app){
        this.app=app;
        flag = 0;
        setLayout(null);

        passwordLabel = new JLabel("Enter Your Code:");
        passwordLabel.setBounds(10,20,300,25);
        add(passwordLabel);

        passwordText = new JTextField();
        passwordText.setBounds(10,60,100,25);
        add(passwordText);

        confirm = new JButton("Sign In");
        confirm.setBounds(10,100,100,25);
        confirm.addActionListener(this);
        add(confirm);

        unsucsessful = new JLabel("Code Incorrect, try again");
        unsucsessful.setBounds(10,140,100,25);
        add(unsucsessful);
        unsucsessful.setVisible(false);

        resetGlobalButton = new JButton("Reset High Score Table?");
        resetGlobalButton.setBounds(10,180,300,25);
        add(resetGlobalButton);
        resetGlobalButton.setVisible(false);

        resetGlobalButton.addActionListener(e -> {
            //reset the global high scores
            actionFailure.setVisible(false);
            actionSucsess.setVisible(false);
            revalidate();
            repaint();
            HighScoreDatabase.resetAllScores();
            actionSucsess.setVisible(true);
        });

        resetPasswordButton = new JButton("Reset a Student's Password?");
        resetPasswordButton.setBounds(10,220,300,25);
        add(resetPasswordButton);
        resetPasswordButton.setVisible(false);

        studentUserLabel = new JLabel("Enter the Username of the Student:");
        studentUserLabel.setBounds(10,260,300,25);
        add(studentUserLabel);
        studentUserLabel.setVisible(false);

        studentUserText = new JTextField();
        studentUserText.setBounds(10,300,300,25);
        add(studentUserText);
        studentUserText.setVisible(false);

        acceptChange = new JButton("Confirm?");
        acceptChange.setBounds(10,480,100,25);
        add(acceptChange);
        acceptChange.setVisible(false);

        newPasswordLabel = new JLabel("Enter the new password for the student:");
        newPasswordLabel.setBounds(10,340,300,25);
        add(newPasswordLabel);
        newPasswordLabel.setVisible(false);

        newPasswordText = new JTextField();
        newPasswordText.setBounds(10,380,300,25);
        add(newPasswordText);
        newPasswordText.setVisible(false);

        actionSucsess = new JLabel("Action Sucsess, you may exit or select a new opperation");
        actionSucsess.setBounds(10,420,500,25);
        add(actionSucsess);
        actionSucsess.setVisible(false);

        actionFailure = new JLabel("Action failed, try again or exit");
        actionFailure.setBounds(10,420,300,25);
        add(actionFailure);
        actionFailure.setVisible(false);

        exit = new JButton("Exit");
        exit.setBounds(10,520,100,25);
        add(exit);

        exit.addActionListener(e -> {
            app.showScreen(ScreenManager.MENU);
        });

        resetPasswordButton.addActionListener(e -> {
            actionSucsess.setVisible(false);
            actionFailure.setVisible(false);
            revalidate();
            repaint();
            
            studentUserLabel.setVisible(true);
            studentUserText.setVisible(true);
            acceptChange.setVisible(true);
            newPasswordLabel.setVisible(true);
            newPasswordText.setVisible(true);
            flag = 1;
        });

        resetStatisticsButton = new JButton("Reset a Student's Statistics?");
        resetStatisticsButton.setBounds(10,140,300,25);
        add(resetStatisticsButton);
        resetStatisticsButton.setVisible(false);

        resetStatisticsButton.addActionListener(e -> {
            actionSucsess.setVisible(false);
            actionFailure.setVisible(false);
            revalidate();
            repaint();

            studentUserLabel.setVisible(true);
            studentUserText.setVisible(true);
            acceptChange.setVisible(true);
            flag = 2;
        });

        acceptChange.addActionListener(e -> {
            actionSucsess.setVisible(false);
            actionFailure.setVisible(false);
            revalidate();
            repaint();

            username = studentUserText.getText();

            if(flag == 1){
                //reset student's password
                if(ScreenPlayerDatabase.findPlayer(username)!=null){
                    player = ScreenPlayerDatabase.findPlayer(username);
                    String user = ScreenPlayerDatabase.getUsernameByCode(passwordText.getText());
                    newPassword = newPasswordText.getText();
                    Player parent = ScreenPlayerDatabase.findPlayer(user);
                    
                    
                    player.changePassword(parent, player, newPassword);
                    ScreenPlayerDatabase.updatePlayer(player);
                    actionSucsess.setVisible(true);
                }
                else{
                    actionFailure.setVisible(true);
                }  
            }
            else if(flag == 2){
                //reset student's statistics
                newPasswordLabel.setVisible(false);
                newPasswordText.setVisible(false);
                revalidate();
                repaint();

                if(ScreenPlayerDatabase.findPlayer(username)!=null){
                    HighScoreDatabase.resetScore(username);
                    actionSucsess.setVisible(true);
                }
                else{
                    actionFailure.setVisible(true);
                }
            }
        });
    }
    
    public void actionPerformed(ActionEvent e) {
        //this is to sign in
        if(e.getSource() == confirm){
            String code = passwordText.getText();

            List<Player> players = ScreenPlayerDatabase.loadPlayers();
            boolean foundCode = false;
            for(Player i:players){
                if(i.getParentalID().equals(code)&& i.getRole() == Player.Role.PARENT){
                   foundCode = true;
                   break; 
                }
            }
            if(foundCode){
                resetGlobalButton.setVisible(true);
                resetPasswordButton.setVisible(true);
                resetStatisticsButton.setVisible(true);
                unsucsessful.setVisible(false);
                revalidate();
                repaint();

            }
            else{
                unsucsessful.setVisible(true);
                revalidate();
                repaint();
            }
        }  
    } 
}
