package main.java.screens;

import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.JButton;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import main.java.controller.ScreenManager;


public class Login extends JPanel implements ActionListener{
    private ScreenManager app;
    private static JLabel userLabel;
    private static JLabel passwordLabel;
    private static JTextField userText;
    private static JPasswordField passwordText;
    private static JButton loginButton;
    private static JButton createAccountButton;
    private static JLabel sucsessful;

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

        setVisible(true);
    }

    public void actionPerformed(ActionEvent e){
        if(e.getSource() == loginButton){
            String user = userText.getText();
            String password = passwordText.getText();
            System.out.println(user + password);
        }
        else if(e.getSource() == createAccountButton){
            System.out.println("go to create acc screen");
            app.showScreen(ScreenManager.CREATE_ACCOUNT);
        }
        

        //In here search the array for a username and password and see if they are both correct and if they are call the GUI for the main menu scree
        //if user and password don't match then display message saying user and password don't match with the next box already there and the user can change what they typed in
        
    }
}