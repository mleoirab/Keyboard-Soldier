package main.java.models;
/**
 * Player class handles all the actions and details related to the user playing the game
 * @author Fatima Bala
 * @version 1.0
 * 
 */
public abstract class Player {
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
    private final Role role;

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

    /** Changes the player's password
     * @param newPassword The new password
     */
    public void changePassword(String newPassword) {
        this.password = newPassword;
    }

    /** Checks if player can access parental controls (is a parent)
     * @return true if player can access parental controls, false otherwise
     */
    public boolean canAccessParentalControls() {
        return role == Role.PARENT;
    }
}
