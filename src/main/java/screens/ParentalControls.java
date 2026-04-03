// package screens;

// import javax.swing.JLabel;
// import javax.swing.JPanel;
// import javax.swing.JTextField;
// import javax.swing.JButton;

// import java.awt.Button;
// import java.awt.event.ActionEvent;
// import java.awt.event.ActionListener;
// import java.util.List;

// import controller.ScreenManager;
// import models.Player;
// import models.ParentalControl;
// import models.HighScoreDatabase;
// import models.ScreenPlayerDatabase;

// public class ParentalControls extends JPanel implements ActionListener {
//     private ScreenManager app;
//     private JLabel passwordLabel;
//     private JTextField passwordText;
//     private JButton confirm;
//     private JLabel unsucsessful;

//     private JButton resetPasswordButton;
//     private JButton resetStatisticsButton;
//     private JButton resetGlobalButton;

//     private JLabel studentUserLabel;
//     private JTextField studentUserText;
//     private JButton acceptChange;
//     private JLabel newPasswordLabel;
//     private JTextField newPasswordText;
    
//     private JLabel actionSucsess;
//     private JLabel actionFailure;
//     private JButton exit;

//     private String username;
//     private Player player;
//     private String newPassword;
//     private String userPassword;

//     private JLabel promptSecurityLabel;
//     private JLabel promptSecurityQLabel;
//     private JTextField promptSecurityQText;
//     private JButton regainPasswordButton;
//     private JLabel usersPasswordLabel;
//     private JLabel userUsernameLabel;
//     private JTextField userUsernameText;
//     private JLabel usersPasswordIncorrectLabel;

//     //keeps track of the number of incorrect passwords the user has entered
//     private int failureCount;

//     //0, nothing has happened, 1, in reset password, 2 in reset statistics
//     private int flag;


//     public ParentalControls(ScreenManager app){
//         this.app=app;
//         flag = 0;
//         setLayout(null);

//         passwordLabel = new JLabel("Enter Your Password:");
//         passwordLabel.setBounds(10,20,300,25);
//         add(passwordLabel);

//         passwordText = new JTextField();
//         passwordText.setBounds(10,60,100,25);
//         add(passwordText);

//         confirm = new JButton("Sign In");
//         confirm.setBounds(10,100,100,25);
//         confirm.addActionListener(this);
//         add(confirm);

//         unsucsessful = new JLabel("Password Incorrect, try again");
//         unsucsessful.setBounds(10,140,300,25);
//         add(unsucsessful);
//         unsucsessful.setVisible(false);

//         promptSecurityLabel = new JLabel("Failed login more than 4 times, answer the following security question and input your username:");
//         promptSecurityLabel.setBounds(10,170,300,25);
//         add(promptSecurityLabel);
//         promptSecurityLabel.setVisible(false);

//         promptSecurityQLabel = new JLabel("What's your mother's maden name?");
//         promptSecurityQLabel.setBounds(10,200,300,25);
//         add(promptSecurityQLabel);
//         promptSecurityQLabel.setVisible(false);

//         promptSecurityQText = new JTextField();
//         promptSecurityQText.setBounds(10,230,200,25);
//         add(promptSecurityQText);
//         promptSecurityQText.setVisible(false);

//         userUsernameLabel = new JLabel("Enter your username:");
//         userUsernameLabel.setBounds(10,260,300,25);
//         add(userUsernameLabel);
//         userUsernameLabel.setVisible(false);

//         userUsernameText = new JTextField();
//         userUsernameText.setBounds(10,290,200,25);
//         add(userUsernameText);
//         userUsernameText.setVisible(false);

//         regainPasswordButton = new JButton("Reclaim Password");
//         regainPasswordButton.setBounds(10,400,200,25);
//         add(regainPasswordButton);
//         regainPasswordButton.setVisible(false);

//         usersPasswordLabel = new JLabel();
//         usersPasswordLabel.setBounds(10,320,300,25);
//         add(usersPasswordLabel);
//         usersPasswordLabel.setVisible(false);

//         usersPasswordIncorrectLabel = new JLabel("Username and Security question do not match, try again or exit");
//         usersPasswordIncorrectLabel.setBounds(10,320,300,25);
//         add(usersPasswordIncorrectLabel);
//         usersPasswordIncorrectLabel.setVisible(false);

//         regainPasswordButton.addActionListener((e ->{
//             if(ScreenPlayerDatabase.recoverPassword(userUsernameText.getText(), promptSecurityQText.getText())!=null){
//                 //correctly answered security question for that account:
//                 userPassword = ScreenPlayerDatabase.recoverPassword(userUsernameText.getText(), promptSecurityQText.getText());
//                 usersPasswordLabel.setText("Your password is "+ userPassword);
//                 usersPasswordLabel.setVisible(true);
//                 revalidate();
//                 repaint();
//             }
//             else{
//                 usersPasswordIncorrectLabel.setVisible(true);
//                 revalidate();
//                 repaint();
//             }


//         }));
//         //View a student's statistics, reset a student's statistics, reset a student's password, reset global high scores
//         viewStudentStatsButton = new JButton("View a Student's Statistics?");
//         viewStudentStatsButton.setBounds(10,100,300,25);
//         add(viewStudentStatsButton);
//         viewStudentStatsButton.setVisible(false);

//         studentUserLabel = new JLabel("Enter the Username of the Student:");
//         studentUserLabel.setBounds(10,260,300,25);
//         add(studentUserLabel);
//         studentUserLabel.setVisible(false);

//         studentUserText = new JTextField();
//         studentUserText.setBounds(10,300,300,25);
//         add(studentUserText);
//         studentUserText.setVisible(false);

//         viewStudentStatsButton.addActionListener(e -> {
//             actionSucsess.setVisible(false);
//             actionFailure.setVisible(false);
//             revalidate();
//             repaint();
            
//             studentUserLabel.setVisible(true);
//             studentUserText.setVisible(true);
//             acceptChange.setVisible(true);
//             flag = 3;
//         });

//         resetGlobalButton = new JButton("Reset High Score Table?");
//         resetGlobalButton.setBounds(10,180,300,25);
//         add(resetGlobalButton);
//         resetGlobalButton.setVisible(false);

//         resetGlobalButton.addActionListener(e -> {
//             //reset the global high scores
//             actionFailure.setVisible(false);
//             actionSucsess.setVisible(false);
//             revalidate();
//             repaint();
            
//             actionSucsess.setVisible(true);
//         });

//         resetPasswordButton = new JButton("Reset a Student's Password?");
//         resetPasswordButton.setBounds(10,220,300,25);
//         add(resetPasswordButton);
//         resetPasswordButton.setVisible(false);

//         studentUserLabel = new JLabel("Enter the Username of the Student:");
//         studentUserLabel.setBounds(10,260,300,25);
//         add(studentUserLabel);
//         studentUserLabel.setVisible(false);

//         studentUserText = new JTextField();
//         studentUserText.setBounds(10,300,300,25);
//         add(studentUserText);
//         studentUserText.setVisible(false);

//         acceptChange = new JButton("Confirm?");
//         acceptChange.setBounds(10,480,100,25);
//         add(acceptChange);
//         acceptChange.setVisible(false);

//         newPasswordLabel = new JLabel("Enter the new password for the student:");
//         newPasswordLabel.setBounds(10,340,300,25);
//         add(newPasswordLabel);
//         newPasswordLabel.setVisible(false);

//         newPasswordText = new JTextField();
//         newPasswordText.setBounds(10,380,300,25);
//         add(newPasswordText);
//         newPasswordText.setVisible(false);

//         actionSucsess = new JLabel("Action Sucsess, you may exit or select a new opperation");
//         actionSucsess.setBounds(10,420,500,25);
//         add(actionSucsess);
//         actionSucsess.setVisible(false);

//         actionFailure = new JLabel("Action failed, try again or exit");
//         actionFailure.setBounds(10,420,300,25);
//         add(actionFailure);
//         actionFailure.setVisible(false);

//         exit = new JButton("Exit");
//         exit.setBounds(10,520,100,25);
//         add(exit);

//         exit.addActionListener(e -> {
//             app.showScreen(ScreenManager.MENU);
//         });

//         resetPasswordButton.addActionListener(e -> {
//             actionSucsess.setVisible(false);
//             actionFailure.setVisible(false);
//             revalidate();
//             repaint();
            
//             studentUserLabel.setVisible(true);
//             studentUserText.setVisible(true);
//             acceptChange.setVisible(true);
//             newPasswordLabel.setVisible(true);
//             newPasswordText.setVisible(true);
//             flag = 1;
//         });

//         resetStatisticsButton = new JButton("Reset a Student's Statistics?");
//         resetStatisticsButton.setBounds(10,140,300,25);
//         add(resetStatisticsButton);
//         resetStatisticsButton.setVisible(false);

//         resetStatisticsButton.addActionListener(e -> {
//             actionSucsess.setVisible(false);
//             actionFailure.setVisible(false);
//             revalidate();
//             repaint();

//             studentUserLabel.setVisible(true);
//             studentUserText.setVisible(true);
//             acceptChange.setVisible(true);
//             flag = 2;
//         });

//         acceptChange.addActionListener(e -> {
//             actionSucsess.setVisible(false);
//             actionFailure.setVisible(false);
//             revalidate();
//             repaint();

//             username = studentUserText.getText();

//             if(flag == 1){
//                 //reset student's password
//                 if(ScreenPlayerDatabase.findPlayer(username)!=null){
//                     player = ScreenPlayerDatabase.findPlayer(username);
//                     String user = ScreenPlayerDatabase.getUsernameByCode(passwordText.getText());
//                     newPassword = newPasswordText.getText();
//                     Player parent = ScreenPlayerDatabase.findPlayer(user);
                    
                    
//                     player.changePassword(parent, player, newPassword);
//                     ScreenPlayerDatabase.updatePlayer(player);
//                     actionSucsess.setVisible(true);
//                 }
//                 else{
//                     actionFailure.setVisible(true);
//                 }  
//             }
//             else if(flag == 2){
//                 //reset student's statistics
//                 newPasswordLabel.setVisible(false);
//                 newPasswordText.setVisible(false);
//                 revalidate();
//                 repaint();

//                 if(ScreenPlayerDatabase.findPlayer(username)!=null){
//                     HighScoreDatabase.resetScore(username);
//                     actionSucsess.setVisible(true);
//                 }
//                 else{
//                     actionFailure.setVisible(true);
//                 }
//             }
//         });
//     }
    
//     public void actionPerformed(ActionEvent e) {
//         //this is to sign in
//         if(e.getSource() == confirm){
//             promptSecurityLabel.setVisible(false);
//             promptSecurityQLabel.setVisible(false);
//             promptSecurityQText.setVisible(false);
//             regainPasswordButton.setVisible(false);
//             usersPasswordLabel.setVisible(false);
//             userUsernameLabel.setVisible(false);
//             userUsernameText.setVisible(false);
//             usersPasswordIncorrectLabel.setVisible(false);
//             revalidate();
//             repaint();

//             String code = passwordText.getText();

//             List<Player> players = ScreenPlayerDatabase.loadPlayers();
//             boolean foundCode = false;
//             for(Player i:players){
//                 if(i.getPassword().equals(code)&& i.getRole() == Player.Role.PARENT){
//                    foundCode = true;
//                    break; 
//                 }
//             }
//             if(foundCode){
//                 resetGlobalButton.setVisible(true);
//                 resetPasswordButton.setVisible(true);
//                 resetStatisticsButton.setVisible(true);
//                 unsucsessful.setVisible(false);
//                 revalidate();
//                 repaint();

//             }
//             else{
//                 if(failureCount >=5){
//                     promptSecurityLabel.setVisible(true);
//                     promptSecurityQLabel.setVisible(true);
//                     promptSecurityQText.setVisible(true);
//                     regainPasswordButton.setVisible(true);
//                     usersPasswordLabel.setVisible(true);
//                     userUsernameLabel.setVisible(true);
//                     userUsernameText.setVisible(true);
//                 }
//                 failureCount++;
//                 unsucsessful.setVisible(true);
//                 revalidate();
//                 repaint();
//             }
//         }  
//     } 
// }

package screens;

import javax.swing.*;
import java.awt.*;
import java.util.List;
import controller.ScreenManager;
import controller.SoundManager;
import models.Player;
import models.ParentalControlDatabase;
import models.ScreenPlayerDatabase;

/**
 * ParentalControls screen allows parent players to manage child accounts,
 * reset passwords, reset statistics, and reset the global high score table
 * @author
 * @version 1.0
 */
public class ParentalControls extends JPanel {
    private ScreenManager app;
    private CardLayout middleCardLayout;
    private JPanel middleCardPanel;

    // Auth section
    private JTextField parentUsernameText;
    private JTextField passwordText;
    private JLabel authStatusLabel;
    private Player authenticatedParent;
    private ParentalControlDatabase parentalControlDatabase;

    // Recovery section
    private JPanel recoveryPanel;
    private JTextField recoveryUsernameText;
    private JTextField recoveryAnswerText;
    private JLabel recoveryStatusLabel;

    // Controls section
    private JPanel controlsPanel;
    private JPanel controlsViewPanel;

    // Reset password sub-panel
    private JPanel resetPasswordPanel;
    private JTextField targetUsernameText;
    private JTextField newPasswordText;
    private JLabel resetPasswordStatusLabel;

    // Reset statistics sub-panel
    private JPanel resetStatsPanel;
    private JTextField statsUsernameText;
    private JLabel resetStatsStatusLabel;

    // Reset high scores status
    private JLabel resetHighScoresStatusLabel;

    // View statistics sub-panel
    private JPanel viewStatsPanel;
    private JTextField viewStatsUsernameText;
    private JLabel viewStatsLabel;

    // Failure tracking
    private int failureCount;

    /**
     * Constructor for the ParentalControls screen.
     * @param app The screen manager for handling screen transitions.
     */
    public ParentalControls(ScreenManager app) {
        this.app          = app;
        this.setUI();
        this.failureCount = 0;
        this.parentalControlDatabase = new ParentalControlDatabase("src/main/resources/data/parentalControl.json");
    }

    public void setUI() {
        this.setLayout(new BorderLayout());
        this.setBackground(Color.BLUE);

        this.add(getTopPanel(),    BorderLayout.NORTH);
        this.add(getMiddlePanel(), BorderLayout.CENTER);
    }

    /** Panel to contain game title */
    public JPanel getTopPanel() {
        JPanel topPanel = new JPanel();
        topPanel.setBackground(Color.BLUE);
        topPanel.setLayout(new BorderLayout());

        JLabel title = new JLabel("KEYBOARD SOLDIER");
        title.setFont(new Font("Courier New", Font.BOLD, 40));
        title.setForeground(Color.YELLOW);
        title.setHorizontalAlignment(JLabel.CENTER);

        topPanel.add(title, BorderLayout.CENTER);
        topPanel.setBorder(BorderFactory.createEmptyBorder(30, 0, 15, 0));

        return topPanel;
    }

    /** Middle panel */
    public JPanel getMiddlePanel() {
        JPanel panel = new JPanel();
        panel.setBackground(Color.BLUE);
        panel.setLayout(new GridBagLayout());
        

        middleCardLayout = new CardLayout();
        middleCardPanel = new JPanel(middleCardLayout);
        middleCardPanel.setBackground(Color.BLUE);

        middleCardPanel.add(getAuthView(), "AUTH");
        middleCardPanel.add(getControlsView(), "CONTROLS");

        panel.add(middleCardPanel);
        middleCardLayout.show(middleCardPanel, "AUTH");
        return panel;
    }

    private JPanel getAuthView() {
        JPanel authView = new JPanel();
        authView.setBackground(Color.BLUE);
        authView.setLayout(new BoxLayout(authView, BoxLayout.Y_AXIS));

        authView.add(getAuthCard());
        authView.add(Box.createVerticalStrut(15));
        authView.add(getRecoveryPanel());

        return authView;
    }

    private JPanel getControlsView() {
        controlsViewPanel = new JPanel(new GridLayout(2, 2, 20, 20));
        controlsViewPanel.setBackground(Color.BLUE);
        controlsViewPanel.setBorder(BorderFactory.createEmptyBorder(20, 40, 20, 40));
        controlsViewPanel.setLayout(new BoxLayout(controlsViewPanel, BoxLayout.Y_AXIS));
        controlsViewPanel.add(getControlsPanel());
        
        controlsViewPanel.add(Box.createVerticalStrut(20));
        controlsViewPanel.add(getBackButtonRow());
        return controlsViewPanel;
    }

    // -------------------------------------------------------------------------
    // Auth card
    // -------------------------------------------------------------------------

    /** Section containing the parental password sign-in form */
    private JPanel getAuthCard() {
        JPanel card = new JPanel();
        card.setBackground(Color.BLUE);
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBorder(BorderFactory.createEmptyBorder(20, 40, 20, 40));

        JLabel sectionTitle = new JLabel("PARENTAL CONTROLS");
        sectionTitle.setFont(new Font("Courier New", Font.BOLD, 22));
        sectionTitle.setForeground(new Color(0, 250, 250));
        sectionTitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Parent username row
        JPanel usernameRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        usernameRow.setOpaque(false);
        usernameRow.setMaximumSize(new Dimension(450, 40));

        JLabel usernameLabel = new JLabel("USERNAME:");
        usernameLabel.setFont(new Font("Courier New", Font.BOLD, 15));
        usernameLabel.setForeground(Color.WHITE);
        usernameLabel.setPreferredSize(new Dimension(170, 35));

        parentUsernameText = new JTextField();
        parentUsernameText.setFont(new Font("Courier New", Font.PLAIN, 15));
        parentUsernameText.setPreferredSize(new Dimension(220, 35));
        parentUsernameText.setBackground(new Color(230, 230, 255));
        parentUsernameText.setForeground(Color.BLACK);
        parentUsernameText.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(Color.YELLOW, 1),
            BorderFactory.createEmptyBorder(2, 6, 2, 6)
        ));

        usernameRow.add(usernameLabel);
        usernameRow.add(parentUsernameText);

        // Password row
        JPanel passwordRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        passwordRow.setOpaque(false);
        passwordRow.setMaximumSize(new Dimension(450, 40));

        JLabel passwordLabel = new JLabel("PARENTAL PASSWORD:");
        passwordLabel.setFont(new Font("Courier New", Font.BOLD, 15));
        passwordLabel.setForeground(Color.WHITE);
        passwordLabel.setPreferredSize(new Dimension(170, 35));
        

        passwordText = new JPasswordField();
        passwordText.setFont(new Font("Courier New", Font.PLAIN, 15));
        passwordText.setPreferredSize(new Dimension(220, 35));
        passwordText.setBackground(new Color(230, 230, 255));
        passwordText.setForeground(Color.BLACK);
        passwordText.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(Color.YELLOW, 1),
            BorderFactory.createEmptyBorder(2, 6, 2, 6)
        ));
        passwordText.addActionListener(e -> handleSignIn());

        passwordRow.add(passwordLabel);
        passwordRow.add(passwordText);

        // Status label
        authStatusLabel = new JLabel(" ");
        authStatusLabel.setFont(new Font("Courier New", Font.BOLD, 13));
        authStatusLabel.setForeground(Color.WHITE);
        authStatusLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        authStatusLabel.setMaximumSize(new Dimension(450, 20));

        // Sign in button
        RoundedButton signInButton = new RoundedButton(160, 120, 200);
        signInButton.setPreferredSize(new Dimension(280, 48));
        signInButton.setMaximumSize(new Dimension(280, 48));
        signInButton.setText("SIGN IN");
        signInButton.setFont(new Font("Courier New", Font.BOLD, 20));
        signInButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        signInButton.addActionListener(e -> {
            SoundManager.playSound("clickButton.wav");
            handleSignIn();
        });

        card.add(sectionTitle);
        card.add(Box.createVerticalStrut(15));
        card.add(usernameRow);
        card.add(Box.createVerticalStrut(8));
        card.add(passwordRow);
        card.add(Box.createVerticalStrut(8));
        card.add(authStatusLabel);
        card.add(Box.createVerticalStrut(10));
        card.add(Box.createVerticalStrut(15));
        card.add(signInButton);

        return card;
    }


    /** Recovery panel — shown after 5 failed attempts */
    private JPanel getRecoveryPanel() {
        recoveryPanel = new JPanel();
        recoveryPanel.setBackground(Color.BLUE);
        recoveryPanel.setLayout(new BoxLayout(recoveryPanel, BoxLayout.Y_AXIS));
        recoveryPanel.setBorder(BorderFactory.createEmptyBorder(20, 40, 20, 40));
        recoveryPanel.setVisible(false);

        JLabel recoveryTitle = new JLabel("ACCOUNT RECOVERY");
        recoveryTitle.setFont(new Font("Courier New", Font.BOLD, 18));
        recoveryTitle.setForeground(new Color(0, 250, 250));
        recoveryTitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel prompt = new JLabel(
            "Too many failed attempts. Enter your username and recovery answer."
        );
        prompt.setFont(new Font("Courier New", Font.PLAIN, 12));
        prompt.setForeground(Color.WHITE);
        prompt.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Username row
        JPanel usernameRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        usernameRow.setOpaque(false);
        usernameRow.setMaximumSize(new Dimension(450, 40));
        JLabel usernameLabel = new JLabel("USERNAME:");
        usernameLabel.setFont(new Font("Courier New", Font.BOLD, 14));
        usernameLabel.setForeground(Color.WHITE);
        usernameLabel.setPreferredSize(new Dimension(160, 35));
        recoveryUsernameText = new JTextField();
        recoveryUsernameText.setFont(new Font("Courier New", Font.PLAIN, 14));
        recoveryUsernameText.setPreferredSize(new Dimension(200, 35));
        recoveryUsernameText.setBackground(new Color(230, 230, 255));
        recoveryUsernameText.setForeground(Color.BLACK);
        recoveryUsernameText.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(Color.YELLOW, 1),
            BorderFactory.createEmptyBorder(2, 6, 2, 6)
        ));
        usernameRow.add(usernameLabel);
        usernameRow.add(recoveryUsernameText);

        // Recovery answer row
        JPanel answerRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        answerRow.setOpaque(false);
        answerRow.setMaximumSize(new Dimension(450, 40));
        JLabel answerLabel = new JLabel("RECOVERY ANSWER:");
        answerLabel.setFont(new Font("Courier New", Font.BOLD, 14));
        answerLabel.setForeground(Color.WHITE);
        answerLabel.setPreferredSize(new Dimension(160, 35));
        recoveryAnswerText = new JTextField();
        recoveryAnswerText.setFont(new Font("Courier New", Font.PLAIN, 14));
        recoveryAnswerText.setPreferredSize(new Dimension(200, 35));
        recoveryAnswerText.setBackground(new Color(230, 230, 255));
        recoveryAnswerText.setForeground(Color.BLACK);
        recoveryAnswerText.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(Color.YELLOW, 1),
            BorderFactory.createEmptyBorder(2, 6, 2, 6)
        ));
        answerRow.add(answerLabel);
        answerRow.add(recoveryAnswerText);

        recoveryStatusLabel = new JLabel(" ");
        recoveryStatusLabel.setFont(new Font("Courier New", Font.BOLD, 13));
        recoveryStatusLabel.setForeground(Color.RED);
        recoveryStatusLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        recoveryStatusLabel.setMaximumSize(new Dimension(450, 20));

        RoundedButton recoverButton = new RoundedButton(160, 120, 200);
        recoverButton.setPreferredSize(new Dimension(280, 48));
        recoverButton.setMaximumSize(new Dimension(280, 48));
        recoverButton.setText("RECOVER ACCESS");
        recoverButton.setFont(new Font("Courier New", Font.BOLD, 16));
        recoverButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        recoverButton.addActionListener(e -> {
            SoundManager.playSound("clickButton.wav");
            handleRecovery();
        });

        recoveryPanel.add(recoveryTitle);
        recoveryPanel.add(Box.createVerticalStrut(5));
        recoveryPanel.add(prompt);
        recoveryPanel.add(Box.createVerticalStrut(15));
        recoveryPanel.add(usernameRow);
        recoveryPanel.add(Box.createVerticalStrut(10));
        recoveryPanel.add(answerRow);
        recoveryPanel.add(Box.createVerticalStrut(8));
        recoveryPanel.add(recoveryStatusLabel);
        recoveryPanel.add(Box.createVerticalStrut(10));
        recoveryPanel.add(recoverButton);

        return recoveryPanel;
    }

    /** Controls panel — hidden until authenticated */
    private JPanel getControlsPanel() {
        controlsPanel = new JPanel();
        controlsPanel.setBackground(Color.BLUE);
        controlsPanel.setLayout(new BoxLayout(controlsPanel, BoxLayout.Y_AXIS));
        controlsPanel.setBorder(BorderFactory.createEmptyBorder(20, 40, 20, 40));
        controlsPanel.setVisible(true);

        JLabel controlsTitle = new JLabel("MANAGE STUDENTS");
        controlsTitle.setFont(new Font("Courier New", Font.BOLD, 20));
        controlsTitle.setForeground(new Color(0, 250, 250));
        controlsTitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Action buttons row
        JPanel actionRow = new JPanel(new GridLayout(2, 2, 20, 20));
        actionRow.setOpaque(false);
        actionRow.setMaximumSize(new Dimension(700, 60));

        RoundedButton viewStatsBtn = makeControlButton("VIEW STATS");
        viewStatsBtn.addActionListener(e -> {
            SoundManager.playSound("clickButton.wav");
            showSubPanel(viewStatsPanel);
        });

        RoundedButton resetPasswordBtn = makeControlButton("RESET PASSWORD");
        resetPasswordBtn.addActionListener(e -> {
            SoundManager.playSound("clickButton.wav");
            showSubPanel(resetPasswordPanel);
        });

        RoundedButton resetStatsBtn = makeControlButton("RESET STATS");
        resetStatsBtn.addActionListener(e -> {
            SoundManager.playSound("clickButton.wav");
            showSubPanel(resetStatsPanel);
        });

        RoundedButton resetHighScoresBtn = makeControlButton("RESET HIGH SCORES");
        resetHighScoresBtn.addActionListener(e -> {
            SoundManager.playSound("clickButton.wav");
            handleResetHighScores();
        });

        actionRow.add(viewStatsBtn);
        actionRow.add(resetPasswordBtn);
        actionRow.add(resetStatsBtn);
        actionRow.add(resetHighScoresBtn);

        resetHighScoresStatusLabel = new JLabel(" ");
        resetHighScoresStatusLabel.setFont(new Font("Courier New", Font.BOLD, 13));
        resetHighScoresStatusLabel.setForeground(new Color(50, 205, 50));
        resetHighScoresStatusLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        resetHighScoresStatusLabel.setMaximumSize(new Dimension(600, 20));


        controlsPanel.add(controlsTitle);
        controlsPanel.add(Box.createVerticalStrut(15));
        controlsPanel.add(actionRow);
        controlsPanel.add(Box.createVerticalStrut(5));
        controlsPanel.add(resetHighScoresStatusLabel);
        controlsPanel.add(Box.createVerticalStrut(10));
        controlsPanel.add(Box.createVerticalStrut(15));
        controlsPanel.add(getViewStatsSubPanel());
        controlsPanel.add(getResetPasswordSubPanel());
        controlsPanel.add(getResetStatsSubPanel());

        return controlsPanel;
    }

    /** View statistics sub-panel */
    private JPanel getViewStatsSubPanel() {
        viewStatsPanel = new JPanel();
        viewStatsPanel.setOpaque(false);
        viewStatsPanel.setLayout(new BoxLayout(viewStatsPanel, BoxLayout.Y_AXIS));
        viewStatsPanel.setVisible(false);

        JLabel subTitle = new JLabel("VIEW STUDENT STATISTICS");
        subTitle.setFont(new Font("Courier New", Font.BOLD, 16));
        subTitle.setForeground(Color.YELLOW);
        subTitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        JPanel inputRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        inputRow.setOpaque(false);
        inputRow.setMaximumSize(new Dimension(500, 40));
        JLabel label = new JLabel("USERNAME:");
        label.setFont(new Font("Courier New", Font.BOLD, 14));
        label.setForeground(Color.WHITE);
        label.setPreferredSize(new Dimension(120, 35));
        viewStatsUsernameText = new JTextField();
        viewStatsUsernameText.setFont(new Font("Courier New", Font.PLAIN, 14));
        viewStatsUsernameText.setPreferredSize(new Dimension(200, 35));
        viewStatsUsernameText.setBackground(new Color(230, 230, 255));
        viewStatsUsernameText.setForeground(Color.BLACK);
        viewStatsUsernameText.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(Color.YELLOW, 1),
            BorderFactory.createEmptyBorder(2, 6, 2, 6)
        ));
        inputRow.add(label);
        inputRow.add(viewStatsUsernameText);

        viewStatsLabel = new JLabel(" ");
        viewStatsLabel.setFont(new Font("Courier New", Font.PLAIN, 13));
        viewStatsLabel.setForeground(Color.WHITE);
        viewStatsLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        viewStatsLabel.setHorizontalAlignment(SwingConstants.LEFT);
        viewStatsLabel.setVerticalAlignment(SwingConstants.TOP);
        viewStatsLabel.setMaximumSize(new Dimension(600, 160));

        RoundedButton confirmBtn = makeConfirmButton();
        confirmBtn.addActionListener(e -> {
            SoundManager.playSound("clickButton.wav");
            handleViewStats();
        });

        viewStatsPanel.add(subTitle);
        viewStatsPanel.add(Box.createVerticalStrut(10));
        viewStatsPanel.add(inputRow);
        viewStatsPanel.add(Box.createVerticalStrut(8));
        viewStatsPanel.add(viewStatsLabel);
        viewStatsPanel.add(Box.createVerticalStrut(10));
        viewStatsPanel.add(confirmBtn);

        return viewStatsPanel;
    }

    /** Reset password sub-panel */
    private JPanel getResetPasswordSubPanel() {
        resetPasswordPanel = new JPanel();
        resetPasswordPanel.setOpaque(false);
        resetPasswordPanel.setLayout(new BoxLayout(resetPasswordPanel, BoxLayout.Y_AXIS));
        resetPasswordPanel.setVisible(false);

        JLabel subTitle = new JLabel("RESET STUDENT PASSWORD");
        subTitle.setFont(new Font("Courier New", Font.BOLD, 16));
        subTitle.setForeground(Color.YELLOW);
        subTitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        JPanel usernameRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        usernameRow.setOpaque(false);
        usernameRow.setMaximumSize(new Dimension(500, 40));
        JLabel usernameLabel = new JLabel("USERNAME:");
        usernameLabel.setFont(new Font("Courier New", Font.BOLD, 14));
        usernameLabel.setForeground(Color.WHITE);
        usernameLabel.setPreferredSize(new Dimension(160, 35));
        targetUsernameText = new JTextField();
        targetUsernameText.setFont(new Font("Courier New", Font.PLAIN, 14));
        targetUsernameText.setPreferredSize(new Dimension(200, 35));
        targetUsernameText.setBackground(new Color(230, 230, 255));
        targetUsernameText.setForeground(Color.BLACK);
        targetUsernameText.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(Color.YELLOW, 1),
            BorderFactory.createEmptyBorder(2, 6, 2, 6)
        ));
        usernameRow.add(usernameLabel);
        usernameRow.add(targetUsernameText);

        JPanel newPassRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        newPassRow.setOpaque(false);
        newPassRow.setMaximumSize(new Dimension(500, 40));
        JLabel newPassLabel = new JLabel("NEW PASSWORD:");
        newPassLabel.setFont(new Font("Courier New", Font.BOLD, 14));
        newPassLabel.setForeground(Color.WHITE);
        newPassLabel.setPreferredSize(new Dimension(160, 35));
        newPasswordText = new JTextField();
        newPasswordText.setFont(new Font("Courier New", Font.PLAIN, 14));
        newPasswordText.setPreferredSize(new Dimension(200, 35));
        newPasswordText.setBackground(new Color(230, 230, 255));
        newPasswordText.setForeground(Color.BLACK);
        newPasswordText.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(Color.YELLOW, 1),
            BorderFactory.createEmptyBorder(2, 6, 2, 6)
        ));
        newPassRow.add(newPassLabel);
        newPassRow.add(newPasswordText);

        resetPasswordStatusLabel = new JLabel(" ");
        resetPasswordStatusLabel.setFont(new Font("Courier New", Font.BOLD, 13));
        resetPasswordStatusLabel.setForeground(new Color(50, 205, 50));
        resetPasswordStatusLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        resetPasswordStatusLabel.setMaximumSize(new Dimension(500, 20));

        RoundedButton confirmBtn = makeConfirmButton();
        confirmBtn.addActionListener(e -> {
            SoundManager.playSound("clickButton.wav");
            handleResetPassword();
        });

        resetPasswordPanel.add(subTitle);
        resetPasswordPanel.add(Box.createVerticalStrut(10));
        resetPasswordPanel.add(usernameRow);
        resetPasswordPanel.add(Box.createVerticalStrut(8));
        resetPasswordPanel.add(newPassRow);
        resetPasswordPanel.add(Box.createVerticalStrut(8));
        resetPasswordPanel.add(resetPasswordStatusLabel);
        resetPasswordPanel.add(Box.createVerticalStrut(10));
        resetPasswordPanel.add(confirmBtn);

        return resetPasswordPanel;
    }

    /** Reset statistics sub-panel */
    private JPanel getResetStatsSubPanel() {
        resetStatsPanel = new JPanel();
        resetStatsPanel.setOpaque(false);
        resetStatsPanel.setLayout(new BoxLayout(resetStatsPanel, BoxLayout.Y_AXIS));
        resetStatsPanel.setVisible(false);

        JLabel subTitle = new JLabel("RESET STUDENT STATISTICS");
        subTitle.setFont(new Font("Courier New", Font.BOLD, 16));
        subTitle.setForeground(Color.YELLOW);
        subTitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        JPanel inputRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        inputRow.setOpaque(false);
        inputRow.setMaximumSize(new Dimension(500, 40));
        JLabel label = new JLabel("USERNAME:");
        label.setFont(new Font("Courier New", Font.BOLD, 14));
        label.setForeground(Color.WHITE);
        label.setPreferredSize(new Dimension(120, 35));
        statsUsernameText = new JTextField();
        statsUsernameText.setFont(new Font("Courier New", Font.PLAIN, 14));
        statsUsernameText.setPreferredSize(new Dimension(200, 35));
        statsUsernameText.setBackground(new Color(230, 230, 255));
        statsUsernameText.setForeground(Color.BLACK);
        statsUsernameText.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(Color.YELLOW, 1),
            BorderFactory.createEmptyBorder(2, 6, 2, 6)
        ));
        inputRow.add(label);
        inputRow.add(statsUsernameText);

        resetStatsStatusLabel = new JLabel(" ");
        resetStatsStatusLabel.setFont(new Font("Courier New", Font.BOLD, 13));
        resetStatsStatusLabel.setForeground(new Color(50, 205, 50));
        resetStatsStatusLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        resetStatsStatusLabel.setMaximumSize(new Dimension(500, 20));

        RoundedButton confirmBtn = makeConfirmButton();
        confirmBtn.addActionListener(e -> {
            SoundManager.playSound("clickButton.wav");
            handleResetStatistics();
        });

        resetStatsPanel.add(subTitle);
        resetStatsPanel.add(Box.createVerticalStrut(10));
        resetStatsPanel.add(inputRow);
        resetStatsPanel.add(Box.createVerticalStrut(8));
        resetStatsPanel.add(resetStatsStatusLabel);
        resetStatsPanel.add(Box.createVerticalStrut(10));
        resetStatsPanel.add(confirmBtn);

        return resetStatsPanel;
    }

    /** Back button row */
    private JPanel getBackButtonRow() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        panel.setOpaque(false);

        RoundedButton backButton = new RoundedButton(160, 120, 200);
        backButton.setPreferredSize(new Dimension(280, 48));
        backButton.setText("GO BACK");
        backButton.setFont(new Font("Courier New", Font.BOLD, 18));
        backButton.addActionListener(e -> {
            SoundManager.playSound("clickButton.wav");
            app.showScreen(ScreenManager.MENU);
        });

        panel.add(backButton);
        return panel;
    }

    /** Creates a standard control action button */
    private RoundedButton makeControlButton(String text) {
        RoundedButton btn = new RoundedButton(160, 120, 200);
        btn.setPreferredSize(new Dimension(180, 45));
        btn.setText(text);
        btn.setFont(new Font("Courier New", Font.BOLD, 13));
        return btn;
    }

    /** Creates a standard confirm button for sub-panels */
    private RoundedButton makeConfirmButton() {
        RoundedButton btn = new RoundedButton(160, 120, 200);
        btn.setPreferredSize(new Dimension(280, 48));
        btn.setMaximumSize(new Dimension(280, 48));
        btn.setText("CONFIRM");
        btn.setFont(new Font("Courier New", Font.BOLD, 16));
        btn.setAlignmentX(Component.CENTER_ALIGNMENT);
        return btn;
    }

    /** Shows only the given sub-panel and hides the others */
    private void showSubPanel(JPanel target) {
        viewStatsPanel.setVisible(false);
        resetPasswordPanel.setVisible(false);
        resetStatsPanel.setVisible(false);
        target.setVisible(true);
        revalidate();
        repaint();
    }

    /** Returns true only when the target is a child under the authenticated parent. */
    private boolean canManageChild(Player target) {
        return authenticatedParent != null
            && target != null
            && target.getRole() == Player.Role.CHILD
            && authenticatedParent.getParentalID() != null
            && authenticatedParent.getParentalID().equals(target.getParentalID());
    }

    /** Handles the sign in attempt */
    private void handleSignIn() {
        String parentUsername = parentUsernameText.getText().trim();
        String parentPassword = passwordText.getText().trim();

        if (parentUsername.isEmpty() || parentPassword.isEmpty()) {
            authStatusLabel.setForeground(Color.RED);
            authStatusLabel.setText("Please enter parent username and parental password.");
            return;
        }

        Player parent = ScreenPlayerDatabase.findPlayer(parentUsername);
        boolean authenticated = parent != null
            && parent.getRole() == Player.Role.PARENT
            && parentalControlDatabase.authenticate(parentUsername, parentPassword);

        if (authenticated) {
            authenticatedParent = parent;
            parentUsernameText.setText("");
            passwordText.setText("");
            authStatusLabel.setForeground(Color.WHITE);
            authStatusLabel.setText("Access granted.");
            authStatusLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
            authStatusLabel.setHorizontalAlignment(JLabel.CENTER);
            if (middleCardLayout != null && middleCardPanel != null) {
                middleCardLayout.show(middleCardPanel, "CONTROLS");
            }
            revalidate();
            repaint();
        } else {
            authenticatedParent = null;
            failureCount++;
            authStatusLabel.setForeground(Color.WHITE);
            authStatusLabel.setText("Incorrect parent credentials. Attempt " + failureCount + " of 5.");

            if (failureCount >= 5) {
                recoveryPanel.setVisible(true);
                revalidate();
                repaint();
            }
        }
    }

    /** Handles account recovery via recovery answer */
    private void handleRecovery() {
        String username = recoveryUsernameText.getText().trim();
        String answer   = recoveryAnswerText.getText().trim();

        if (username.isEmpty() || answer.isEmpty()) {
            recoveryStatusLabel.setText("Please fill in all fields.");
            recoveryStatusLabel.setForeground(Color.WHITE);
            return;
        }

        String result = ScreenPlayerDatabase.recoverPassword(username, answer);

        if (result != null) {
            recoveryStatusLabel.setForeground(Color.WHITE);
            recoveryStatusLabel.setText("Your password is: " + result);

        } else {
            recoveryStatusLabel.setForeground(Color.WHITE);
            recoveryStatusLabel.setText("Username and recovery answer do not match.");
        }

        revalidate();
        repaint();
    }

    /** Handles viewing a student's statistics */
    private void handleViewStats() {
        String username = viewStatsUsernameText.getText().trim();

        if (authenticatedParent == null) {
            viewStatsLabel.setForeground(Color.WHITE);
            viewStatsLabel.setText("Please sign in as parent first.");
            return;
        }

        if (username.isEmpty()) {
            viewStatsLabel.setForeground(Color.WHITE);
            viewStatsLabel.setText("Please enter a username.");
            return;
        }

        Player target = ScreenPlayerDatabase.findPlayer(username);

        if (target == null) {
            viewStatsLabel.setForeground(Color.WHITE);
            viewStatsLabel.setText("Student not found.");
            return;
        }

        if (!canManageChild(target)) {
            viewStatsLabel.setForeground(Color.WHITE);
            viewStatsLabel.setText("Access denied. You can only view your own child accounts.");
            return;
        }

        Player.Statistics stats    = target.getStatistics();
        Player.Progress   progress = target.getProgress();

        viewStatsLabel.setForeground(Color.WHITE);
        viewStatsLabel.setText(String.format(
            "<html><div style='width:560px; text-align:left;'>" +
            "<b>Student:</b> %s<br/>" +
            "<b>Average WPM:</b> %.1f<br/>" +
            "<b>Peak WPM:</b> %.1f<br/>" +
            "<b>Accuracy:</b> %.1f%%<br/>" +
            "<b>Total Errors:</b> %d<br/>" +
            "<b>High Score:</b> %d<br/>" +
            "<b>Max Level Unlocked:</b> %d" +
            "</div></html>",
            username,
            stats.getPlayerAverageWpm(),
            stats.getPlayerPeakWpm(),
            stats.getPlayerAccuracy(),
            stats.getPlayerTotalErrorCount(),
            stats.getPlayerMaxHighScore(),
            progress.getMaxLevelUnlocked()
        ));

        revalidate();
        repaint();
    }

    /** Handles resetting a student's password */
    private void handleResetPassword() {
        String targetUsername = targetUsernameText.getText().trim();
        String newPassword    = newPasswordText.getText().trim();

        if (targetUsername.isEmpty() || newPassword.isEmpty()) {
            resetPasswordStatusLabel.setForeground(Color.WHITE);
            resetPasswordStatusLabel.setText("Please fill in all fields.");
            return;
        }

        Player target = ScreenPlayerDatabase.findPlayer(targetUsername);

        if (target == null) {
            resetPasswordStatusLabel.setForeground(Color.WHITE);
            resetPasswordStatusLabel.setText("Student not found.");
            return;
        }

        if (authenticatedParent == null) {
            resetPasswordStatusLabel.setForeground(Color.WHITE);
            resetPasswordStatusLabel.setText("Please sign in as parent first.");
            return;
        }

        if (!canManageChild(target)) {
            resetPasswordStatusLabel.setForeground(Color.WHITE);
            resetPasswordStatusLabel.setText("Access denied. You can only modify your own child accounts.");
            return;
        }

        target.changePassword(authenticatedParent, target, newPassword);
        ScreenPlayerDatabase.updatePlayer(target);

        resetPasswordStatusLabel.setForeground(Color.YELLOW);
        resetPasswordStatusLabel.setText("Password reset successfully.");
        targetUsernameText.setText("");
        newPasswordText.setText("");

        revalidate();
        repaint();
    }

    /** Handles resetting a student's statistics */
    private void handleResetStatistics() {
        String targetUsername = statsUsernameText.getText().trim();

        if (authenticatedParent == null) {
            resetStatsStatusLabel.setForeground(Color.WHITE);
            resetStatsStatusLabel.setText("Please sign in as parent first.");
            return;
        }

        if (targetUsername.isEmpty()) {
            resetStatsStatusLabel.setForeground(Color.WHITE);
            resetStatsStatusLabel.setText("Please enter a username.");
            return;
        }

        Player target = ScreenPlayerDatabase.findPlayer(targetUsername);

        if (target == null) {
            resetStatsStatusLabel.setForeground(Color.WHITE);
            resetStatsStatusLabel.setText("Student not found.");
            return;
        }

        if (!canManageChild(target)) {
            resetStatsStatusLabel.setForeground(Color.WHITE);
            resetStatsStatusLabel.setText("Access denied. You can only modify your own child accounts.");
            return;
        }

        target.getStatistics().reset();
        ScreenPlayerDatabase.updatePlayer(target);

        resetStatsStatusLabel.setForeground(Color.YELLOW);
        resetStatsStatusLabel.setText("Statistics reset successfully.");
        statsUsernameText.setText("");

        revalidate();
        repaint();
    }

    /** Handles resetting all global high scores */
    private void handleResetHighScores() {
        if (authenticatedParent == null) {
            resetHighScoresStatusLabel.setText("Please sign in as parent first.");
            resetHighScoresStatusLabel.setForeground(Color.WHITE);
            return;
        }

        List<Player> allPlayers = ScreenPlayerDatabase.loadPlayers();
        int resetCount = 0;

        for (Player player : allPlayers) {
            if (player.getRole() == Player.Role.CHILD
                && authenticatedParent.getParentalID() != null
                && authenticatedParent.getParentalID().equals(player.getParentalID())) {
                player.getStatistics().setPlayerMaxHighScore(0);
                resetCount++;
            }
        }

        ScreenPlayerDatabase.savePlayers(allPlayers);

        if (resetCount == 0) {
            resetHighScoresStatusLabel.setText("No child accounts found under your parental ID.");
            resetHighScoresStatusLabel.setForeground(Color.WHITE);
            return;
        }

        resetHighScoresStatusLabel.setText("High scores reset for " + resetCount + " child account(s).");
        resetHighScoresStatusLabel.setForeground(Color.YELLOW);
        revalidate();
        repaint();
    }
}