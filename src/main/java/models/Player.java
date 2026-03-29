package models;

import java.util.ArrayList;
import java.util.List;
import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import com.google.gson.Gson;
import com.google.gson.*;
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
    private Statistics statistics;

    /** Initializes a new player with the given username and password
     * @param username The player's username
     * @param password The player's password
     * @param parentalID The parental ID if the player is a parent
     * @param role indicates whether child or parent player
     */
    public Player(String username, String password, String parentalID, Role role) {
        this.username = username;
        this.password = password;
        this.parentalID = parentalID;
        this.role = role;
    }
    /** Helper function to help map settings in database */
    public static class Settings {
        boolean isDarkMode;
        boolean isOnSoundMode;

    }
    /* */
    public static class Progress{
        int currentLevel;
        int maxLevelUnlocked;
    }
    /** Helper function to help map statistics in database */
    public static class Statistics {
        double averageWPM;
        double peakWPM;
        double accuracy;
        int totalErrorCount;
        int maxHighScore;
        long totalGameplayTime;
        int totalWordsTypedCorrectly;
    }


    /** Attempts to log in the player with the given username and password
     * @param username The player's username
     * @param password The player's password
     * @return true if the login is successful, false otherwise
     */
    public boolean login(String username, String password) {
        return this.username.equals(username) && this.password.equals(password);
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

    /** Changes the player's password if the parent player is authenticated and has access to parental controls
     * @param newPassword The new password
     */
    public void changePassword(Player parent, Player selectedPlayer, String newPassword) {
        if(parent.canAccessParentalControls(parent, selectedPlayer)) {
            selectedPlayer.password = newPassword;   
        }
    }

    /** Checks if player can access parental controls (is a parent)
     * @return true if player can access parental controls, false otherwise
     */
    public boolean canAccessParentalControls(Player parent, Player child) {
        return parent.getRole() == Player.Role.PARENT && parent.getParentalID().equals(child.getParentalID());
    }
}
