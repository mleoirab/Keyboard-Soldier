package screens;

import javax.swing.*;
import java.awt.*;

public class PlayerScreenFrame extends JFrame {
    private JPanel topPanel; //Panel for the header and title
    private JPanel typingBox; //Panel for the typing box
    private JPanel warZone;


    public PlayerScreenFrame(JLabel titleLabel) {
        //Some default layouts of the player screens
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setResizable(true);
        this.setSize(1000, 800);

        //Logo of the window
        ImageIcon logo = new ImageIcon("Images/zombie1.png");
        this.setIconImage(logo.getImage());

        this.getContentPane().setBackground(Color.BLUE); //window colour

        this.setLayout(new BorderLayout()); //Set a layout
        PlayerScreenHeaderLabel playerScreenHeaderLabel = new PlayerScreenHeaderLabel(titleLabel);
        playerScreenHeaderLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        this.addToTopPanel(titleLabel);

        //Add the title and header panel
        this.add(topPanel, BorderLayout.NORTH);

        //Add the war zone panel
        JPanel warPanel = addWarZone();
        this.add(warPanel, BorderLayout.CENTER);

        //Add the typing box panel
        JPanel typingBoxPanel = addTypingBoxPanel();
        this.add(typingBoxPanel, BorderLayout.SOUTH);

        this.setVisible(true);
    }

    //Method to add a panel for level title and header
    public void addToTopPanel(JLabel titleLabel){
        topPanel = new PlayerScreenHeaderLabel(titleLabel);

    }

    //Method to add a panel that will be the container for the zombies and the shooter (war zone)
        public JPanel addWarZone() {
            JPanel warPanel = new JPanel();
            warPanel.setBackground(Color.BLUE);
            warPanel.setLayout(new BorderLayout());

            //Panel to Hold the zombies
            JPanel zombiePanel = new JPanel(new FlowLayout());
            zombiePanel.setBackground(Color.BLUE);
            this.warZone = zombiePanel;

            //Add Shooter image
            JLabel shooterLabel = new JLabel();
            PlayerScreenShooterLabel playerScreenShooterLabel = new PlayerScreenShooterLabel();
            shooterLabel.setIcon(playerScreenShooterLabel.getShooterIcon());
            shooterLabel.setHorizontalAlignment(JLabel.CENTER);
            shooterLabel.setVerticalAlignment(JLabel.BOTTOM);

            warPanel.add(zombiePanel, BorderLayout.NORTH);
            warPanel.add(shooterLabel, BorderLayout.SOUTH);

            return warPanel;
        }

        //Method to add to the war zone
    public void addToWarZone(JLabel label) {
        warZone.add(label);
    }

    //Panel that will have the typing box
    public JPanel addTypingBoxPanel() {
        //Panel that will position the typing box
        JPanel bottomPanel = new JPanel();
        bottomPanel.setBackground(Color.BLUE);
        bottomPanel.setPreferredSize(new Dimension(1000, 300));
        bottomPanel.setLayout(new BorderLayout());

        //Empty panels to help push around the typing box
        //Side
        JPanel emptySidePanel = new JPanel();
        emptySidePanel.setBackground(Color.BLUE);
        emptySidePanel.setPreferredSize(new Dimension(100,200));
        bottomPanel.add(emptySidePanel, BorderLayout.WEST);

        //Bottom
        JPanel emptyBottomPanel = new JPanel();
        emptyBottomPanel.setBackground(Color.BLUE);
        emptyBottomPanel.setPreferredSize(new Dimension(1000, 25));
        bottomPanel.add(emptyBottomPanel, BorderLayout.SOUTH);

        //Center
        JPanel emptyCenterPanel = new JPanel();
        emptyCenterPanel.setBackground(Color.BLUE);
        emptyCenterPanel.setLayout(new FlowLayout(FlowLayout.LEFT, 0, 70));
        bottomPanel.add(emptyCenterPanel, BorderLayout.CENTER);

        RoundedPanel typingBox = new RoundedPanel();
        typingBox.setPreferredSize(new Dimension(250, 150));
        emptyCenterPanel.add(typingBox);
        return bottomPanel;
    }
}

