package screens;

import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.JButton;

import java.awt.Button;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import controller.ScreenManager;
import models.Player;
import models.PlayerDatabase;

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
        passwordLabel.setBounds(10,10,100,25);
        add(passwordLabel);

        passwordText = new JTextField();
        passwordText.setBounds(10,40,100,25);
        add(passwordText);

        confirm = new JButton("Sign In");
        confirm.setBounds(10,60,100,25);
        confirm.addActionListener(this);
        add(confirm);

        unsucsessful = new JLabel("Code Incorrect, try again");
        unsucsessful.setBounds(10,80,100,25);
        add(unsucsessful);
        unsucsessful.setVisible(false);

        resetGlobalButton = new JButton("Reset High Score Table?");
        resetGlobalButton.setBounds(10,100,300,25);
        add(resetGlobalButton);
        resetGlobalButton.setVisible(false);

        resetGlobalButton.addActionListener(e -> {
            //reset the global high scores
        });

        resetPasswordButton = new JButton("Reset a Student's Password?");
        resetPasswordButton.setBounds(10,120,300,25);
        add(resetPasswordButton);
        resetPasswordButton.setVisible(false);

        studentUserLabel = new JLabel("Enter the Username of the Student:");
        studentUserLabel.setBounds(10,160,300,25);
        add(studentUserLabel);
        studentUserLabel.setVisible(false);

        studentUserText = new JTextField();
        studentUserText.setBounds(10,180,300,25);
        add(studentUserText);
        studentUserText.setVisible(false);

        acceptChange = new JButton("Confirm?");
        acceptChange.setBounds(10,200,100,25);
        add(acceptChange);
        acceptChange.setVisible(false);

        resetPasswordButton.addActionListener(e -> {
            studentUserLabel.setVisible(true);
            studentUserText.setVisible(true);
            acceptChange.setVisible(true);
            flag = 1;
        });

        resetStatisticsButton = new JButton("Reset a Student's Statistics?");
        resetStatisticsButton.setBounds(10,140,300,25);
        add(resetStatisticsButton);
        resetStatisticsButton.setVisible(false);

        resetStatisticsButton.addActionListener(e -> {
            studentUserLabel.setVisible(true);
            studentUserText.setVisible(true);
            acceptChange.setVisible(true);
            flag = 2;
        });

        acceptChange.addActionListener(e -> {
            if(flag == 1){
                //reset student's password
                player = PlayerDatabase.findPlayer(username);
                newPassword = studentUserText.getText();
                player.changePassword(newPassword);
            }
            else if(flag == 2){
                //reset student's statistics
            }
        });
    }
    
    public void actionPerformed(ActionEvent e) {
        if(e.getSource() == confirm){
            String code = passwordText.getText();
        //checks if code matches this account, if it does then it makes the other stuff visible, it will be visible by default right now,
        //if code == code{
            resetGlobalButton.setVisible(true);
            resetPasswordButton.setVisible(true);
            resetStatisticsButton.setVisible(true);
            revalidate();
            repaint();
        //}
        //else{
            //unsucsessful.setVisible(true);
            //revalidate();
            //repaint();
        //}
        }
        
    }
    
}
