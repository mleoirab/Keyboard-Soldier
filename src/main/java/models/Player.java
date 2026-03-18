package main.java.models;
/**
 * Player class handles all the actions and details related to the user playing the game
 * @author Fatima Bala
 * @version 1.0
 * 
 */
public class Player {
    /** The player's username */
    protected String username;
    /** The player's password */
    protected String password;

    /** Initializes a new player with the given username and password
     * @param username The player's username
     * @param password The player's password
     */
    Player(String username, String password) {
        this.username = username;
        this.password = password;
    }

    /** Attempts to log in the player with the given username and password
     * @param username The player's username
     * @param password The player's password
     * @return true if the login is successful, false otherwise
     */
    public boolean Login(String username, String password) {
        int attempts = 0;
        while (attempts < 5) {
            if (this.username.equals(getUsername()) && this.password.equals(getPassword())) {
                System.out.println("Login successful!");
                return true;
            } else if (!this.username.equals(getUsername())) {
                attempts++;
                System.out.println("Invalid username. Please try again.");
            } else if (!this.password.equals(getPassword())) {
                attempts++;
                System.out.println("Invalid password. Please try again.");
            }
        }
        System.out.println("Too many failed attempts. Please try again later.");
        return false;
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
    
    /** Changes the player's password
     * @param newPassword The new password
     */
    public void setPassword(String newPassword) {
        this.password = newPassword;
    }

}
