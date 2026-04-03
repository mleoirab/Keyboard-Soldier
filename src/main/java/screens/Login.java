package screens;

import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.JButton;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import controller.ScreenManager;
import models.Player;
import models.ScreenPlayerDatabase;


public class Login extends JPanel implements ActionListener{
    private ScreenManager app;
    private static JLabel userLabel;
    private static JLabel passwordLabel;
    private static JTextField userText;
    private static JPasswordField passwordText;
    private static JButton loginButton;
    private static JButton createAccountButton;
    private static JLabel sucsessful;
    private static JButton exit;

    public Login(ScreenManager app) { 
        this.app=app;

        setLayout(null);

        userLabel = new JLabel("Username:");
        userLabel.setBounds(10,20,80,25);
        add(userLabel);
        
        userText = new JTextField();
        userText.setBounds(100,20,165, 25);
        add(userText);

        passwordLabel = new JLabel("Password:");
        passwordLabel.setBounds(10,50,80,25);
        add(passwordLabel);

        passwordText = new JPasswordField();
        passwordText.setBounds(100,50,165,25);
        add(passwordText);

        loginButton = new JButton("Login");
        loginButton.setBounds(10,80,100,25);
        loginButton.addActionListener(this);
        add(loginButton);

        createAccountButton = new JButton("Create Account");
        createAccountButton.setBounds(10, 120, 150,25);
        //the buttons will have to have different commands - figure out how to do that
        createAccountButton.addActionListener(this);
        add(createAccountButton);

        sucsessful = new JLabel("");
        sucsessful.setBounds(10,110,300,25);
        add(sucsessful);

        exit = new JButton("Exit");
        exit.setBounds(10,200,100,25);
        add(exit);

        exit.addActionListener(e ->{
            app.showScreen(ScreenManager.MENU);
        });
    }

    public void actionPerformed(ActionEvent e){
        String username;
        String password;
        Player player;
        if(e.getSource() == loginButton){
            username = userText.getText();
            password = passwordText.getText();

            player = ScreenPlayerDatabase.findPlayer(username);

            if(player.login(username, password)){
                app.setActivePlayer(player);
                //takes you to the player screen (the menu one)
                ChoseLevelFrame1 choseLevelFrame1 = new ChoseLevelFrame1();
            }
        }
        else if(e.getSource() == createAccountButton){
            app.showScreen(ScreenManager.CREATE_ACCOUNT);
        }
        
        
    }
}