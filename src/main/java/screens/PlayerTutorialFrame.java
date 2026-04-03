package screens;

import javax.swing.*;
import java.awt.*;

public class PlayerTutorialFrame extends JPanel {

    private CardLayout cardLayout;
    private JPanel pagesPanel;
    private int currentPage = 1;
    private final int TOTAL_PAGES = 4; // Includes the new shortcuts page

    private JButton nextButton;
    private JButton prevButton;
    private JButton mainMenuButton;

    public PlayerTutorialFrame() {
        this.setLayout(new BorderLayout());
        this.setBackground(Color.DARK_GRAY);

       
        JLabel titleLabel = new JLabel("Game Instructions & Documentation", JLabel.CENTER);
        titleLabel.setFont(new Font("Courier New", Font.BOLD, 28));
        titleLabel.setForeground(Color.YELLOW);
        titleLabel.setBorder(BorderFactory.createEmptyBorder(20, 0, 20, 0));
        this.add(titleLabel, BorderLayout.NORTH);

       
        cardLayout = new CardLayout();
        pagesPanel = new JPanel(cardLayout);
        
        // Create the individual pages and add them to the deck
        pagesPanel.add(createPageOne(), "Page1");
        pagesPanel.add(createPageTwo(), "Page2");
        pagesPanel.add(createPageThree(), "Page3");
        pagesPanel.add(createPageFour(), "Page4");

        this.add(pagesPanel, BorderLayout.CENTER);

       
        JPanel navPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));
        navPanel.setBackground(Color.DARK_GRAY);

        prevButton = new JButton("<< Previous");
        nextButton = new JButton("Next >>");
        mainMenuButton = new JButton("Return to Main Menu");

        // Initially disable the previous button since we start on page 1
        prevButton.setEnabled(false);

        // Button Listeners
        prevButton.addActionListener(e -> navigatePage(-1));
        nextButton.addActionListener(e -> navigatePage(1));
        
       
        mainMenuButton.addActionListener(e -> {
            System.out.println("Switching back to Main Menu...");
            // TODO: Call your main UI controller to switch to the main menu panel here
        });

        navPanel.add(prevButton);
        navPanel.add(mainMenuButton);
        navPanel.add(nextButton);

        this.add(navPanel, BorderLayout.SOUTH);
    }

    // ---------------------------------------------------------
    // Navigation Logic
    // ---------------------------------------------------------
    private void navigatePage(int direction) {
        currentPage += direction;

        // Flip the card
        if (direction > 0) {
            cardLayout.next(pagesPanel);
        } else {
            cardLayout.previous(pagesPanel);
        }

        // Update button states so they disable at the start/end
        prevButton.setEnabled(currentPage > 1);
        nextButton.setEnabled(currentPage < TOTAL_PAGES);
    }

    // ---------------------------------------------------------
    // Page Content Generators
    // ---------------------------------------------------------
    
    // Satisfies: "Detailed instructions on how to play the game"
    private JPanel createPageOne() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(Color.LIGHT_GRAY);
        
        JTextArea textArea = new JTextArea();
        textArea.setText(
            "HOW TO PLAY:\n\n" +
            "1. Words will fall from the top of the screen.\n" +
            "2. Type the words exactly as they appear.\n" +
            "3. Press [ENTER] or [SPACE] to submit the word.\n" +
            "4. If a word hits the bottom of the screen, you lose a life.\n" +
            "5. Survive as long as you can to get a high score!"
        );
        styleTextArea(textArea);
        panel.add(new JScrollPane(textArea), BorderLayout.CENTER);
        return panel;
    }

    // Satisfies: "Documentation on all major features relevant to the player"
    private JPanel createPageTwo() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(Color.LIGHT_GRAY);
        
        JTextArea textArea = new JTextArea();
        textArea.setText(
            "FEATURES & STATS:\n\n" +
            "WPM (Words Per Minute): Tracks your typing speed.\n" +
            "Score: Earned by successfully destroying words. Longer words = more points.\n" +
            "Difficulty Levels: The game speeds up and words get longer as you progress."
        );
        styleTextArea(textArea);
        panel.add(new JScrollPane(textArea), BorderLayout.CENTER);
        return panel;
    }

    // Satisfies: "Documentation on power-ups/application use"
    private JPanel createPageThree() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(Color.LIGHT_GRAY);
        
        JTextArea textArea = new JTextArea();
        textArea.setText(
            "POWER-UPS:\n\n" +
            "You have up to 5 power-ups per game.\n" +
            "Press [SHIFT] to activate a power-up.\n" +
            "This will instantly clear the lowest word on the screen, saving you from losing a life in an emergency!"
        );
        styleTextArea(textArea);
        panel.add(new JScrollPane(textArea), BorderLayout.CENTER);
        return panel;
    }

    // Satisfies: "Use of the application" (Keyboard Shortcuts)
    private JPanel createPageFour() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(Color.LIGHT_GRAY);
        
        JTextArea textArea = new JTextArea();
        textArea.setText(
            "APPLICATION SHORTCUTS:\n\n" +
            "You can use these keyboard commands at any time to quickly navigate the application:\n\n" +
            "• Ctrl + L = Navigate to Login Screen\n" +
            "• Ctrl + H = Navigate to High Score Screen\n" +
            "• Ctrl + P = Navigate to Parental Controls Screen\n" +
            "• Ctrl + Q = Exit Application"
        );
        styleTextArea(textArea);
        panel.add(new JScrollPane(textArea), BorderLayout.CENTER);
        return panel;
    }

    // Helper method to keep all text areas looking consistent
    private void styleTextArea(JTextArea textArea) {
        textArea.setFont(new Font("Arial", Font.PLAIN, 18));
        textArea.setEditable(false);
        textArea.setLineWrap(true);
        textArea.setWrapStyleWord(true);
        textArea.setMargin(new Insets(20, 20, 20, 20));
        // Ensure the scroll pane doesn't show a caret/cursor
        textArea.setHighlighter(null); 
    }
}