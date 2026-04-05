package screens;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import controller.ScreenManager;
import controller.SoundManager;
import models.ParentalControlDatabase;
import models.ParentalControl;
import models.Player;
import models.ScreenPlayerDatabase;
import java.util.Random;


public class CreateAccount extends JPanel implements ActionListener {
    private JLabel userLabel;
    private JLabel passwordLabel;
    private JTextField userText;
    private JPasswordField passwordText;
    private JRadioButton studentBtn;
    private JRadioButton parentBtn;
    private JLabel selectAccount;
    private JLabel enterCodeLabel;
    private JTextField enterCodeText;
    private RoundedButton createAccountButton;
    private RoundedButton exitButton;
    private ScreenManager app;
    private JTextField enterValidationText;
    private JLabel enterValidationLabel;
    private JLabel codeText;
    private String code;
    private JLabel statusLabel;
    private JLabel invalidCodeText;
    private JLabel emptyPasswordText;
    private String username;
    private String password;
    private String recoveryQ;
    private String recoveryA;
    private JLabel parentalControlPasswordLabel;
    private JPasswordField parentalControlPasswordText;
    private JLabel emptyParentalPasswordText;
    private JPanel conditionalFieldsPanel;
   

    public CreateAccount(ScreenManager app) {
        this.app = app;
        this.setUI();
    }

    public void setUI() {
        this.setLayout(new BorderLayout());
        this.setBackground(Color.BLUE);

        this.add(getTopPanel(), BorderLayout.NORTH);
        this.add(getMiddlePanel(), BorderLayout.CENTER);
    }

    public JPanel getTopPanel() {
        JPanel topPanel = new JPanel();
        topPanel.setBackground(Color.BLUE);
        topPanel.setLayout(new BorderLayout());

        JLabel title = new JLabel("CREATE ACCOUNT");
        title.setFont(new Font("Courier New", Font.BOLD, 40));
        title.setForeground(Color.YELLOW);
        title.setHorizontalAlignment(JLabel.CENTER);

        topPanel.add(title, BorderLayout.CENTER);
        topPanel.setBorder(BorderFactory.createEmptyBorder(30, 0, 15, 0));

        return topPanel;
    }

    public JPanel getMiddlePanel() {
        JPanel panel = new JPanel();
        panel.setBackground(Color.BLUE);
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));


        // Username row
        JPanel usernameRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        usernameRow.setBackground(Color.BLUE);
        usernameRow.setAlignmentX(Component.CENTER_ALIGNMENT);
        usernameRow.setMaximumSize(new Dimension(450, 40));

        userLabel = new JLabel("USERNAME:");
        userLabel.setFont(new Font("Courier New", Font.BOLD, 15));
        userLabel.setForeground(Color.WHITE);
        userLabel.setPreferredSize(new Dimension(110, 35));
        
        userText = new JTextField();
        userText.setFont(new Font("Courier New", Font.PLAIN, 15));
        userText.setPreferredSize(new Dimension(220, 35));
        userText.setBackground(new Color(230, 230, 255));
        userText.setForeground(Color.BLACK);
        userText.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(Color.YELLOW, 1),
            BorderFactory.createEmptyBorder(2, 6, 2, 6)
        ));

        usernameRow.add(userLabel);
        usernameRow.add(userText);

        // Password row
        JPanel passwordRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        passwordRow.setBackground(Color.BLUE);
        passwordRow.setAlignmentX(Component.CENTER_ALIGNMENT);
        passwordRow.setMaximumSize(new Dimension(450, 40));

        passwordLabel = new JLabel("PASSWORD:");
        passwordLabel.setFont(new Font("Courier New", Font.BOLD, 15));
        passwordLabel.setForeground(Color.WHITE);
        passwordLabel.setPreferredSize(new Dimension(110, 35));
        
        passwordText = new JPasswordField();
        passwordText.setFont(new Font("Courier New", Font.PLAIN, 15));
        passwordText.setPreferredSize(new Dimension(220, 35));
        passwordText.setBackground(new Color(230, 230, 255));
        passwordText.setForeground(Color.BLACK);
        passwordText.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(Color.YELLOW, 1),
            BorderFactory.createEmptyBorder(2, 6, 2, 6)
        ));

        passwordRow.add(passwordLabel);
        passwordRow.add(passwordText);


        // Account type selection
        selectAccount = new JLabel("Are You a Student or a Parent/Teacher?");
        selectAccount.setFont(new Font("Courier New", Font.BOLD, 13));
        selectAccount.setForeground(Color.WHITE);
        selectAccount.setAlignmentX(Component.CENTER_ALIGNMENT);
        selectAccount.setMaximumSize(new Dimension(450, 20));

        JPanel radioButtonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 40, 5));
        radioButtonPanel.setBackground(Color.BLUE);
        radioButtonPanel.setAlignmentX(Component.CENTER_ALIGNMENT);
        radioButtonPanel.setMaximumSize(new Dimension(450, 30));

        studentBtn = new JRadioButton("Student");
        parentBtn = new JRadioButton("Parent");
        
        studentBtn.setBackground(Color.BLUE);
        studentBtn.setForeground(Color.WHITE);
        studentBtn.setFont(new Font("Courier New", Font.PLAIN, 12));
        
        parentBtn.setBackground(Color.BLUE);
        parentBtn.setForeground(Color.WHITE);
        parentBtn.setFont(new Font("Courier New", Font.PLAIN, 12));

        ButtonGroup group = new ButtonGroup();
        group.add(studentBtn);
        group.add(parentBtn);

        radioButtonPanel.add(studentBtn);
        radioButtonPanel.add(parentBtn);

        studentBtn.addActionListener(e -> updateConditionalFields());
        parentBtn.addActionListener(e -> updateConditionalFields());

        // Conditional fields panel (for student code or parent validation)
        conditionalFieldsPanel = new JPanel();
        conditionalFieldsPanel.setBackground(Color.BLUE);
        conditionalFieldsPanel.setLayout(new BoxLayout(conditionalFieldsPanel, BoxLayout.Y_AXIS));
        conditionalFieldsPanel.setAlignmentX(Component.CENTER_ALIGNMENT);
        conditionalFieldsPanel.setMaximumSize(new Dimension(450, 150));


        // Student code fields (initially visible)
        enterCodeLabel = new JLabel("Enter your parent's account code to link the accounts");
        enterCodeLabel.setFont(new Font("Courier New", Font.PLAIN, 12));
        enterCodeLabel.setForeground(Color.WHITE);
        enterCodeLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        enterCodeLabel.setMaximumSize(new Dimension(450, 20));

        enterCodeText = new JTextField();
        enterCodeText.setFont(new Font("Courier New", Font.PLAIN, 15));
        enterCodeText.setPreferredSize(new Dimension(220, 35));
        enterCodeText.setMaximumSize(new Dimension(220, 35));
        enterCodeText.setAlignmentX(Component.CENTER_ALIGNMENT);
        enterCodeText.setBackground(new Color(230, 230, 255));
        enterCodeText.setForeground(Color.BLACK);
        enterCodeText.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(Color.YELLOW, 1),
            BorderFactory.createEmptyBorder(2, 6, 2, 6)
        ));

        // Parent validation fields
        enterValidationLabel = new JLabel("Security Question: What's your mother's maiden name?");
        enterValidationLabel.setFont(new Font("Courier New", Font.PLAIN, 12));
        enterValidationLabel.setForeground(Color.WHITE);
        enterValidationLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        enterValidationLabel.setMaximumSize(new Dimension(450, 20));
        enterValidationLabel.setVisible(false);

        enterValidationText = new JTextField();
        enterValidationText.setFont(new Font("Courier New", Font.PLAIN, 15));
        enterValidationText.setPreferredSize(new Dimension(350, 35));
        enterValidationText.setMaximumSize(new Dimension(350, 35));
        enterValidationText.setAlignmentX(Component.CENTER_ALIGNMENT);
        enterValidationText.setBackground(new Color(230, 230, 255));
        enterValidationText.setForeground(Color.BLACK);
        enterValidationText.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(Color.YELLOW, 1),
            BorderFactory.createEmptyBorder(2, 6, 2, 6)
        ));
        enterValidationText.setVisible(false);

        // Parental control password
        parentalControlPasswordLabel = new JLabel("Parental Control Password:");
        parentalControlPasswordLabel.setFont(new Font("Courier New", Font.PLAIN, 12));
        parentalControlPasswordLabel.setForeground(Color.WHITE);
        parentalControlPasswordLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        parentalControlPasswordLabel.setMaximumSize(new Dimension(450, 20));
        parentalControlPasswordLabel.setVisible(false);

        parentalControlPasswordText = new JPasswordField();
        parentalControlPasswordText.setFont(new Font("Courier New", Font.PLAIN, 15));
        parentalControlPasswordText.setPreferredSize(new Dimension(350, 35));
        parentalControlPasswordText.setMaximumSize(new Dimension(350, 35));
        parentalControlPasswordText.setAlignmentX(Component.CENTER_ALIGNMENT);
        parentalControlPasswordText.setBackground(new Color(230, 230, 255));
        parentalControlPasswordText.setForeground(Color.BLACK);
        parentalControlPasswordText.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(Color.YELLOW, 1),
            BorderFactory.createEmptyBorder(2, 6, 2, 6)
        ));
        parentalControlPasswordText.setVisible(false);

        // Parent code display
        code = generateCode();
        codeText = new JLabel("Your Parent Code: " + code);
        codeText.setFont(new Font("Courier New", Font.BOLD, 14));
        codeText.setForeground(Color.YELLOW);
        codeText.setAlignmentX(Component.CENTER_ALIGNMENT);
        codeText.setMaximumSize(new Dimension(450, 25));
        codeText.setVisible(false);

        conditionalFieldsPanel.add(Box.createVerticalStrut(5));
        conditionalFieldsPanel.add(enterCodeLabel);
        conditionalFieldsPanel.add(Box.createVerticalStrut(5));
        conditionalFieldsPanel.add(enterCodeText);
        conditionalFieldsPanel.add(Box.createVerticalStrut(10));
        conditionalFieldsPanel.add(enterValidationLabel);
        conditionalFieldsPanel.add(Box.createVerticalStrut(5));
        conditionalFieldsPanel.add(enterValidationText);
        conditionalFieldsPanel.add(Box.createVerticalStrut(5));
        conditionalFieldsPanel.add(parentalControlPasswordLabel);
        conditionalFieldsPanel.add(Box.createVerticalStrut(5));
        conditionalFieldsPanel.add(parentalControlPasswordText);
        conditionalFieldsPanel.add(Box.createVerticalStrut(5));
        conditionalFieldsPanel.add(codeText);

        // Status labels
        statusLabel = new JLabel(" ");
        statusLabel.setFont(new Font("Courier New", Font.BOLD, 12));
        statusLabel.setForeground(Color.WHITE);
        statusLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        statusLabel.setMaximumSize(new Dimension(450, 20));
        
        invalidCodeText = new JLabel("Invalid parent code. Please enter a valid code.");
        invalidCodeText.setFont(new Font("Courier New", Font.BOLD, 12));
        invalidCodeText.setForeground(Color.RED);
        invalidCodeText.setAlignmentX(Component.CENTER_ALIGNMENT);
        invalidCodeText.setMaximumSize(new Dimension(450, 20));
        invalidCodeText.setVisible(false);

        emptyPasswordText = new JLabel("Password cannot be empty.");
        emptyPasswordText.setFont(new Font("Courier New", Font.BOLD, 12));
        emptyPasswordText.setForeground(Color.RED);
        emptyPasswordText.setAlignmentX(Component.CENTER_ALIGNMENT);
        emptyPasswordText.setMaximumSize(new Dimension(450, 20));
        emptyPasswordText.setVisible(false);

        emptyParentalPasswordText = new JLabel("Parental Control Password cannot be empty.");
        emptyParentalPasswordText.setFont(new Font("Courier New", Font.BOLD, 12));
        emptyParentalPasswordText.setForeground(Color.RED);
        emptyParentalPasswordText.setAlignmentX(Component.CENTER_ALIGNMENT);
        emptyParentalPasswordText.setMaximumSize(new Dimension(450, 20));
        emptyParentalPasswordText.setVisible(false);

        // Buttons
        createAccountButton = new RoundedButton(160, 120, 200);
        createAccountButton.setPreferredSize(new Dimension(280, 48));
        createAccountButton.setMaximumSize(new Dimension(280, 48));
        createAccountButton.setText("CREATE ACCOUNT");
        createAccountButton.setFont(new Font("Courier New", Font.BOLD, 16));
        createAccountButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        createAccountButton.setForeground(Color.BLACK);
        createAccountButton.addActionListener(e -> {
            SoundManager.playSound("clickButton.wav");
            handleCreateAccount();
        });

        exitButton = new RoundedButton(160, 120, 200);
        exitButton.setPreferredSize(new Dimension(280, 48));
        exitButton.setMaximumSize(new Dimension(280, 48));
        exitButton.setText("BACK");
        exitButton.setFont(new Font("Courier New", Font.BOLD, 16));
        exitButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        exitButton.setForeground(Color.BLACK);
        exitButton.addActionListener(e -> {
            SoundManager.playSound("clickButton.wav");
            app.showScreen(ScreenManager.LOGIN);
        });

        // Add all components to panel
        panel.add(Box.createVerticalStrut(10));
        panel.add(usernameRow);
        panel.add(Box.createVerticalStrut(10));
        panel.add(passwordRow);
        panel.add(Box.createVerticalStrut(15));
        panel.add(selectAccount);
        panel.add(Box.createVerticalStrut(5));
        panel.add(radioButtonPanel);
        panel.add(Box.createVerticalStrut(10));
        panel.add(conditionalFieldsPanel);
        panel.add(Box.createVerticalStrut(10));
        panel.add(statusLabel);
        panel.add(invalidCodeText);
        panel.add(emptyPasswordText);
        panel.add(emptyParentalPasswordText);
        panel.add(Box.createVerticalStrut(15));
        panel.add(createAccountButton);
        panel.add(Box.createVerticalStrut(10));
        panel.add(exitButton);
        panel.add(Box.createVerticalGlue());

        JPanel wrapper = new JPanel();
        wrapper.setBackground(Color.BLUE);
        wrapper.add(panel);

        return wrapper;
    }

    private void updateConditionalFields() {
        if (studentBtn.isSelected()) {
            enterCodeLabel.setVisible(true);
            enterCodeText.setVisible(true);
            enterValidationLabel.setVisible(false);
            enterValidationText.setVisible(false);
            parentalControlPasswordLabel.setVisible(false);
            parentalControlPasswordText.setVisible(false);
            codeText.setVisible(false);
        } else {
            enterCodeLabel.setVisible(false);
            enterCodeText.setVisible(false);
            enterValidationLabel.setVisible(true);
            enterValidationText.setVisible(true);
            parentalControlPasswordLabel.setVisible(true);
            parentalControlPasswordText.setVisible(true);
            codeText.setVisible(true);
        }
    }

    private void handleCreateAccount() {
        username = userText.getText().trim();
        password = new String(passwordText.getPassword());

        // Check if username exists
        if (ScreenPlayerDatabase.findPlayer(username) != null) {
            statusLabel.setText("Username Already Exists! Choose a new username");
            statusLabel.setForeground(Color.RED);
            invalidCodeText.setVisible(false);
            emptyPasswordText.setVisible(false);
            emptyParentalPasswordText.setVisible(false);
            return;
        }
        statusLabel.setText(" ");

        // Check if password is empty
        if (password.isEmpty()) {
            emptyPasswordText.setVisible(true);
            invalidCodeText.setVisible(false);
            emptyParentalPasswordText.setVisible(false);
            return;
        }
        emptyPasswordText.setVisible(false);

        String ID;
        Player player;

        if (studentBtn.isSelected()) {
            ID = enterCodeText.getText().trim();
            String codeOwner = ScreenPlayerDatabase.getUsernameByCode(ID);
            Player codeOwnerPlayer = codeOwner != null ? ScreenPlayerDatabase.findPlayer(codeOwner) : null;
            
            if (codeOwnerPlayer == null || codeOwnerPlayer.getRole() != Player.Role.PARENT) {
                invalidCodeText.setVisible(true);
                emptyPasswordText.setVisible(false);
                emptyParentalPasswordText.setVisible(false);
                return;
            }
            invalidCodeText.setVisible(false);
            player = new Player(username, password, ID);
        } else {
            ID = code;
            recoveryQ = "What's your mother's maiden name?";
            recoveryA = enterValidationText.getText();
            String parentalControlPassword = new String(parentalControlPasswordText.getPassword());

            // Check if parental control password is empty
            if (parentalControlPassword.isEmpty()) {
                emptyParentalPasswordText.setVisible(true);
                invalidCodeText.setVisible(false);
                emptyPasswordText.setVisible(false);
                return;
            }
            emptyParentalPasswordText.setVisible(false);

            player = new Player(username, password, ID, recoveryA);

            // Store the parental control password in the database
            ParentalControlDatabase pcd = new ParentalControlDatabase("src/main/resources/data/parentalControl.json");
            if (!pcd.addParentalControlEntry(username, ID, parentalControlPassword)) {
                statusLabel.setText("Error saving parental control password. Please try again.");
                statusLabel.setForeground(Color.RED);
                return;
            }
        }

        if (ScreenPlayerDatabase.addPlayer(player)) {
            app.showScreen(ScreenManager.LOGIN);
        } else {
            statusLabel.setText("Error creating account. Please try again.");
            statusLabel.setForeground(Color.RED);
        }
    }

    private String generateCode() {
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
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'actionPerformed'");
    }

}