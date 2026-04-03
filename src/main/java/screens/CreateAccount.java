package screens;

import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.ButtonGroup;
import javax.swing.JButton;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JRadioButton;
import controller.ScreenManager;
import models.Player;
import models.ScreenPlayerDatabase;

import java.util.Random;


public class CreateAccount extends JPanel implements ActionListener{
    private JLabel userLabel;
    private JLabel passwordLabel;
    private JTextField userText;
    private JTextField passwordText;
    private JLabel enterInfo;
    private JRadioButton studentBtn;
    private JRadioButton parentBtn;
    private JLabel selectAccount;
    private JLabel enterCodeLabel;
    private JTextField enterCodeText;
    private JButton createAccount;
    private ScreenManager app;
    private JTextField enterValidationText;
    private JLabel enterValidationLabel;
    private JLabel codeText;
    private String code;
    private JLabel accountExistsText;
    private JLabel invalidCodeText;
    private JLabel emptyPasswordText;
    private String username;
    private String password;
    private String recoveryQ;
    private String recoveryA;
    private JButton exit;
   
    
    public CreateAccount(ScreenManager app){
        this.app=app;

        setLayout(null);

        enterInfo = new JLabel("Enter a Username and Password");
        enterInfo.setBounds(10,0,80,25);
        add(enterInfo);

        userLabel = new JLabel("Username:");
        userLabel.setBounds(10,20,80,25);
        add(userLabel);
        
        userText = new JTextField();
        userText.setBounds(100,20,165, 25);
        add(userText);

        passwordLabel = new JLabel("Password:");
        passwordLabel.setBounds(10,50,80,25);
        add(passwordLabel);

        passwordText = new JTextField();
        passwordText.setBounds(100,50,165,25);
        add(passwordText);

        selectAccount = new JLabel("Are You a Student or a Parent/Teacher?");
        selectAccount.setBounds(10,70,300,25);
        add(selectAccount);

        studentBtn = new JRadioButton("Student");
        parentBtn = new JRadioButton("Parent");

        ButtonGroup group = new ButtonGroup();
        group.add(studentBtn);
        group.add(parentBtn);

        studentBtn.setBounds(10,90,100,25);
        parentBtn.setBounds(10,120,100,25);

        add(studentBtn);
        add(parentBtn);

        //set visible in the if statement
        enterCodeLabel = new JLabel("Enter your parent's account code to link the accounts");
        enterCodeLabel.setBounds(10,140,350,25);
        enterCodeLabel.setVisible(false);
        add(enterCodeLabel);

        enterCodeText = new JTextField();
        enterCodeText.setBounds(10,160,165,25);
        enterCodeText.setVisible(false);
        add(enterCodeText);

        enterValidationLabel = new JLabel("Security Question: What's your mother's maden name?");
        enterValidationLabel.setBounds(10,140,500,25);
        enterValidationLabel.setVisible(false);
        add(enterValidationLabel);

        enterValidationText = new JTextField();
        enterValidationText.setBounds(10,160,500,25);
        enterValidationText.setVisible(false);
        add(enterValidationText);

        //generate a code
        code = generateCode();

        codeText = new JLabel(code);
        codeText.setBounds(10,180,500,25);
        codeText.setVisible(false);
        add(codeText);

        accountExistsText = new JLabel("Username Already Exists! Choose a new username");
        accountExistsText.setBounds(10,320,300,25);
        accountExistsText.setVisible(false);
        add(accountExistsText);

        invalidCodeText = new JLabel("Invalid parent code. Please enter a valid code.");
        invalidCodeText.setBounds(10,320,330,25);
        invalidCodeText.setVisible(false);
        add(invalidCodeText);

        emptyPasswordText = new JLabel("Password cannot be empty.");
        emptyPasswordText.setBounds(10,320,300,25);
        emptyPasswordText.setVisible(false);
        add(emptyPasswordText);

        createAccount = new JButton("Create Account");
        createAccount.setBounds(10, 300,200,25);
        add(createAccount);

        exit = new JButton("Exit");
        exit.setBounds(10,350,100,25);
        add(exit);

        exit.addActionListener(e ->{
            app.showScreen(ScreenManager.MENU);
        });

        studentBtn.addActionListener(e -> {
            enterCodeLabel.setVisible(true);
            enterCodeText.setVisible(true);
            enterValidationLabel.setVisible(false);
            enterValidationText.setVisible(false);
            codeText.setVisible(false);
            revalidate();
            repaint();
        });

        parentBtn.addActionListener(e -> {
            enterCodeLabel.setVisible(false);
            enterCodeText.setVisible(false);
            enterValidationLabel.setVisible(true);
            enterValidationText.setVisible(true);
            codeText.setVisible(true);
            revalidate();
            repaint();
        });

        createAccount.addActionListener(e -> {
            //if everything works then return to login screen
            //right now it will just send you back to the login screen regardless
            //accountExistsText.setVisible(true);

            //create an account with these paramaters for user and password
            username = userText.getText();
            password = passwordText.getText();

            //check if player username exists (priority 1)
            if(ScreenPlayerDatabase.findPlayer(username) !=null){
                accountExistsText.setVisible(true);
                emptyPasswordText.setVisible(false);
                invalidCodeText.setVisible(false);
                revalidate();
                repaint();
                return;
            }
            accountExistsText.setVisible(false);

            if(password.isEmpty()){
                emptyPasswordText.setVisible(true);
                invalidCodeText.setVisible(false);
                revalidate();
                repaint();
                return;
            }
            emptyPasswordText.setVisible(false);

            String ID;
            Player player;

            if(studentBtn.isSelected()){
                ID = enterCodeText.getText();
                String codeOwner = ScreenPlayerDatabase.getUsernameByCode(ID);
                Player codeOwnerPlayer = codeOwner != null ? ScreenPlayerDatabase.findPlayer(codeOwner) : null;
                if (codeOwnerPlayer == null || codeOwnerPlayer.getRole() != Player.Role.PARENT) {
                    invalidCodeText.setVisible(true);
                    revalidate();
                    repaint();
                    return;
                }
                invalidCodeText.setVisible(false);
                player = new Player(username,password,ID);
            }
            else{
                //add a parent to the database with those paramaters
                ID = code;
                recoveryQ = "What's your mother's maden name?";
                recoveryA = enterValidationText.getText();
                player = new Player(username,password,ID,recoveryA);
            }
            if (ScreenPlayerDatabase.addPlayer(player)) {
                app.showScreen(ScreenManager.LOGIN);
            }
            //***Note:Fatima added**** if the account was not created successfully for other reasons, show an error message
            else {
                accountExistsText.setText("Error creating account. Please try again.");
                accountExistsText.setVisible(true); 
                revalidate();
                repaint();
            }
        });


        setVisible(true);
    }

    public String generateCode(){
            String characters = "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
            Random random = new Random();
            String code = "";

            for (int i = 0; i < 4; i++) {
                int index = random.nextInt(characters.length());
                code += characters.charAt(index);
            }       

            return code;
        }

    @Override
    public void actionPerformed(ActionEvent e) {
        // Fill this function, the class cannot implement actionlistener without it.
    }
}