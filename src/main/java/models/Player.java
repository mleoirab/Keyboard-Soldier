package models;

import controller.GameEngine;

/**
 * Player class handles all the actions and details related to the user playing the game
 * @author Fatima Bala
 * @version 1.0
 * 
 */
public class Player {
    /** The type of the player 
     * Allows us to to differentiate between parent and child player for granted access
     */
    public enum Role {
        CHILD,
        PARENT
    }
    /** The player's username */
    protected String username;
    /** The player's password */
    protected String password;
    /** Parental ID if parent player */
    private String parentalID;
    /** The type of the player */
    private Role role;
    /** The player's settings */
    private Settings settings;
    /** The player's progress */
    private Progress progress;
    /** The player's statistics */
    private GameEngine gameEngine;
    /** Recovery question for parental control recovery */
    private String recoveryQuestion;
    /** Recovery answer for parental control recovery */
    private String recoveryAnswer;

    /** Initializes a new child player
     * @param username The player's username
     * @param password The player's password
     * @param parentalID The parental ID linking them to a parent
     */
    public Player(String username, String password, String parentalID) {
        this.username   = username;
        this.password   = password;
        this.parentalID = parentalID;
        this.role       = Role.CHILD;
        this.settings   = new Settings();
        this.progress   = new Progress();
        this.gameEngine = new GameEngine();
    }

    /** Initializes a new parent player
     * @param username The player's username
     * @param password The player's password
     * @param parentalID The parental ID for their family group
     * @param recoveryQuestion The security question for parental control recovery
     * @param recoveryAnswer The answer to the security question
     */
    public Player(String username, String password, String parentalID, String recoveryQuestion, String recoveryAnswer) {
        this.username         = username;
        this.password         = password;
        this.parentalID       = parentalID;
        this.role             = Role.PARENT;
        this.recoveryQuestion = recoveryQuestion;
        this.recoveryAnswer   = recoveryAnswer;
        this.settings         = new Settings();
        this.progress         = new Progress();
        this.gameEngine       = new GameEngine();
    }

    /** Helper function to help map settings in database */
    public static class Settings {
        /** Indicates if the player has dark mode enabled */
        boolean isDarkMode;
        /** Indicates if the player has sound enabled */
        boolean isOnSoundMode;

        /** Getter method that indicated whether dark mode is enabled 
         * @return true if dark mode is enabled, false otherwise
         */
        public boolean isDarkMode() {
            return isDarkMode;
        }

        /** Getter method that indicated whether sound is enabled 
         * @return true if sound is enabled, false otherwise
         */
        public boolean isOnSoundMode() {
            return isOnSoundMode;
        }

        /** Setter method to set dark mode 
         * @param isDarkMode true to enable dark mode, false to disable
         */        
        public void setDarkMode(boolean isDarkMode) {
            this.isDarkMode = isDarkMode;
        }   

        /** Setter method to set sound mode 
         * @param isOnSoundMode true to enable sound, false to disable
         */        
        public void setOnSoundMode(boolean isOnSoundMode) {
            this.isOnSoundMode = isOnSoundMode;
        }
    }

    /** Represents the player's progress in the game */
    public static class Progress{
        int currentLevel;
        int maxLevelUnlocked;
        int coins;

        /** Getter method for the player's current number of coins
         * @return The player's current number of coins
         */ 
        public int getCoins(){
            return coins;
        }
        /** Setter method to set the player's current coins
         * @param coins The new number of coins to set
         */ 
        public void setCoins(int coins){
            this.coins = coins;
        }

        /** Getter method for the player's current level
         * @return The player's current level
         */        
        public int getCurrentLevel() {
            return currentLevel;
        }

        /** Getter method for the player's maximum level unlocked
         * @return The player's maximum level unlocked
         */
        public int getMaxLevelUnlocked() {
            return maxLevelUnlocked;
        }
        /** Setter method to set the player's current level
         * @param currentLevel The new current level to set
         */        
        public void setCurrentLevel(int currentLevel) {
            this.currentLevel = currentLevel;
        }

        /** Setter method to set the player's maximum level unlocked
         * @param maxLevelUnlocked The new maximum level unlocked to set
         */        
        public void setMaxLevelUnlocked(int maxLevelUnlocked) {
            this.maxLevelUnlocked = maxLevelUnlocked;
        }
    }

    public static class Statistics {
        float averageWpm;
        float peakWpm;
        float accuracy;
        int totalErrorCount;
        int maxHighScore;
        float totalGameplayTime;
        int totalWordsTypedCorrectly;
    }

    /** Returns the player's username
     * @return The player's username
     */
    public String getUsername() {
        return username;
    }
    /** Returns the player's password
     * @return The player's password
     */
    public String getPassword() {
        return password;
    }
    /** Returns the player's parental ID
    * @return The player's parental ID
    */    
    public String getParentalID() {
        return parentalID;
    }
    /** Returns the player's role
     * @return The player's role
     */    
    public Role getRole() {
        return role;
    }
    /** Returns the player's settings
     * @return The player's settings
     */    public Settings getSettings() {
        return settings;
    }
    /** Returns the player's progress
     * @return The player's progress
     */    public Progress getProgress() {
        return progress;
    }
    /** Returns the player's statistics
     * @return The player's statistics
     */    
    public Statistics getStatistics() {
        return gameEngine.getStatistics();
    }
    /** Returns the player's recovery question
     * @return The player's recovery question
     */    
    public String getRecoveryQuestion() {
        return recoveryQuestion;
    }
    /** Returns the player's recovery answer
     * @return The player's recovery answer
     */    
    public String getRecoveryAnswer() {
        return recoveryAnswer;
    }

    /** Attempts to log in the player with the given username and password
     * @param username The player's username
     * @param password The player's password
     * @return true if the login is successful, false otherwise
     */
    public boolean login(String username, String password) {
        if (username == null || password == null) {
            return false; // Invalid input
        }
        return this.username.equals(username) && this.password.equals(password);
    }
    /** Changes the player's password if the parent player is authenticated and has access to parental controls
     * @param newPassword The new password
     */
    public void changePassword(Player parent, Player selectedPlayer, String newPassword) {
        if (newPassword == null) {
            return; // Invalid input
        }
        if(parent.canAccessParentalControls(parent, selectedPlayer)) {
            selectedPlayer.password = newPassword;   
        }
    }

    /** Checks if player can access parental controls (is a parent)
     * @return true if player can access parental controls, false otherwise
     */
    public boolean canAccessParentalControls(Player parent, Player child) {
        return parent.role == Role.PARENT
            && parent.parentalID.equals(child.parentalID);
    }
}
