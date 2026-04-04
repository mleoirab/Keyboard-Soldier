package models;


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
    /** The type of the player. Defaults to CHILD */
    private Role role = Role.CHILD;
    /** The player's settings */
    private Settings settings;
    /** The player's progress */
    private Progress progress;
    /** The player's statistics */
    private Statistics statistics;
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
        this.statistics = new Statistics();
    }

    /** Initializes a new parent player
     * @param username The player's username
     * @param password The player's password
     * @param parentalID The parental ID for their family group
     * @param recoveryAnswer The answer to the security question
     */
    public Player(String username, String password, String parentalID, String recoveryAnswer) {
        this.username         = username;
        this.password         = password;
        this.parentalID       = parentalID;
        this.role             = Role.PARENT;
        this.recoveryAnswer   = recoveryAnswer;
        this.settings         = new Settings();
        this.progress         = new Progress();
        this.statistics       = new Statistics();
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
        /** The player's current level */
        int currentLevel;
        /** The player's maximum level unlocked */
        int maxLevelUnlocked;
        /** The player's current number of coins */
        int coins;
        /** Check which powerups the player currently has. Defaults to none*/
        Boolean hasHealthPowerUp = false;
        Boolean hasTimePowerUp = false;
        Boolean hasClearPowerUp = false;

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
        /**
         * Getter method to get the player's current power-up status
         * @return An array of booleans representing the player's power-up status
         */
        public Boolean[] getPowerUps(){
            Boolean[] tmpArray = new Boolean[]{hasHealthPowerUp, hasTimePowerUp, hasClearPowerUp};
            return tmpArray;
        }

        /** Setter method to set the player's power-up status
         * @param powerUps An array of booleans representing the new power-up status to set
         */
        public void setPowerUps(Boolean[] powerUps){
            hasHealthPowerUp = powerUps[0];
            hasTimePowerUp = powerUps[1];
            hasClearPowerUp = powerUps[2];
        }
    }
    
    /** Represents the player's statistics in the game */
    public static class Statistics {
        /** Player's average words per minute */
        float playerAverageWpm = 0.0f;

        /** Player's peak words per minute */
        float playerPeakWpm = 0.0f;

        /** Player's accuracy percentage */
        float playerAccuracy = 0.0f;

        /** Player's total error count */
        int playerTotalErrorCount = 0;

        /** Player's max high score */
        int playerMaxHighScore = 0;

        /** Player's total gameplay time in seconds */
        float playerTotalGameplayTime = 0.0f;

        /** Player's total words typed correctly */
        int playerTotalWordsTypedCorrectly = 0;

        /** Getter method for the player's average WPM
         * @return The player's average WPM
         */
        public float getPlayerAverageWpm() {
            return playerAverageWpm;
        }

        /** Getter method for the player's peak WPM
         * @return The player's peak WPM
         */ 
        public float getPlayerPeakWpm() {
            return playerPeakWpm;
        }

        /** Getter method for the player's accuracy
         * @return The player's accuracy
         */        
        public float getPlayerAccuracy() {
            return playerAccuracy;
        }

        /** Getter method for the player's total error count
         * @return The player's total error count
         */        
        public int getPlayerTotalErrorCount() {
            return playerTotalErrorCount;
        }

        /** Getter method for the player's max high score
         * @return The player's max high score
         */        
        public int getPlayerMaxHighScore() {
            return playerMaxHighScore;
        }

        /** Getter method for the player's total gameplay time
         * @return The player's total gameplay time
         */
        public float getPlayerTotalGameplayTime() {
            return playerTotalGameplayTime;
        }
        /** Getter method for the player's total words typed correctly
         * @return The player's total words typed correctly
         */        
        public int getPlayerTotalWordsTypedCorrectly() {
            return playerTotalWordsTypedCorrectly;
        }

        /** Setter method to set the player's average WPM
         * @param averageWpm The new average WPM to set
         */        
        public void setPlayerAverageWpm(float averageWpm) {
            this.playerAverageWpm = averageWpm;
        }
        /** Setter method to set the player's peak WPM
         * @param peakWpm The new peak WPM to set
         */        
        public void setPlayerPeakWpm(float peakWpm) {
            this.playerPeakWpm = peakWpm;
        }
        /** Setter method to set the player's accuracy
         * @param accuracy The new accuracy to set
         */        
        public void setPlayerAccuracy(float accuracy) {
            this.playerAccuracy = accuracy;
        }
        /** Setter method to set the player's total error count
         * @param totalErrorCount The new total error count to set
         */        
        public void setPlayerTotalErrorCount(int totalErrorCount) {
            this.playerTotalErrorCount = totalErrorCount;
        }  
        /** Setter method to set the player's max high score
         * @param maxHighScore The new max high score to set
         */        
        public void setPlayerMaxHighScore(int maxHighScore) {
            this.playerMaxHighScore = maxHighScore;
        }
        /** Setter method to set the player's total gameplay time
         * @param totalGameplayTime The new total gameplay time to set
         */        
        public void setPlayerTotalGameplayTime(float totalGameplayTime) {
            this.playerTotalGameplayTime = totalGameplayTime;
        }
        /** Setter method to set the player's total words typed correctly
         * @param totalWordsTypedCorrectly The new total words typed correctly to set
         */        
        public void setPlayerTotalWordsTypedCorrectly(int totalWordsTypedCorrectly) {
            this.playerTotalWordsTypedCorrectly = totalWordsTypedCorrectly;
        }

        /**Helper method to reset player statistics 
         * @param player The player whose statistics are being reset
         */
        public void reset() {
            setPlayerAverageWpm(0.0f);
            setPlayerPeakWpm(0.0f);
            setPlayerAccuracy(0.0f);
            setPlayerTotalErrorCount(0);
            setPlayerMaxHighScore(0);
            setPlayerTotalGameplayTime(0.0f);
            setPlayerTotalWordsTypedCorrectly(0);
        }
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
        return statistics;
    }
    /** Returns the player's recovery answer
     * @return The player's recovery answer
     */    
    public String getRecoveryAnswer() {
        return recoveryAnswer;
    }

    /**Sets the player' statistics
     * @param statistics The new statistics to set for the player
     */
    public void setStatistics(Statistics statistics) {
        this.statistics = statistics;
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
        if (newPassword == null || newPassword.isEmpty()) {
        return; //Invalid input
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
