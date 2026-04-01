package models;


import com.google.gson.Gson;
import com.google.gson.GsonBuilder;


import models.Player;
import models.PlayerDatabase;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;

/**
 * ParentalControl handles all parental control operations for a selected child player
 * @author Fatima Bala
 * @version 1.0
 */
public class ParentalControl {
    /** The parent player */
    private Player parent;
    /** The players database manager */
    private PlayerDatabase playerDatabase;
    /** Parental control database manager */
    private ParentalControlDatabase parentalControlDatabase;
    /** The currently selected child player */
    private Player selectedPlayer;
    /** Indicates if the parent has been authenticated */
    private boolean isAuthenticated;

    /** Helper class to map parental control data from the database */
    public static class ParentalControlData {
        String parentalControlPassword;
        String parentalID;
        String recoveryQuestion;
        String recoveryAnswer;
    }

    /** Initializes a new ParentalControl instance
     * @param selectedPlayer The child player whose data is being managed
     * @param playerDatabase The player database to access and modify player data
     * @param parentalControlPath The path to the parental control JSON file
     */
    public ParentalControl(Player parent, Player selectedPlayer, PlayerDatabase playerDatabase,String filename) {
        this.parent = parent;
        this.selectedPlayer  = selectedPlayer;
        this.playerDatabase  = playerDatabase;
        this.parentalControlDatabase = new ParentalControlDatabase(filename);
        this.isAuthenticated = false;
    }

    /** Authenticates a parent player to access parental controls
     * <p> Authentication succeeds if the parent's role is PARENT, their parentalID matches
     * the child's, and the provided password matches the parental control password. </p>
     * @param parentalControlPassword The parental control password to verify
     * @return true if authentication is successful, false otherwise
     */
    public boolean authenticateParent(String parentalControlPassword) {
        if (!parent.canAccessParentalControls(parent, selectedPlayer)) {
            return false;
        }
        isAuthenticated = parentalControlDatabase.authenticate(parent.getParentalID(), parentalControlPassword);
        return isAuthenticated;

    }

    /** Recovers parental control access via the security question
     * @param answer The answer to the recovery question
     * @param newPassword The new parental control password to set
     * @return true if recovery was successful, false otherwise
     */
    public boolean recoverAccess(String answer, String newPassword) {
        if (parent.getRecoveryAnswer() == null) {
            return false;
        }

        if (!parent.getRecoveryAnswer().equals(answer)) {
            return false;
        }

        isAuthenticated = true;
        return parentalControlDatabase.updatePassword(parent.getParentalID(), newPassword);
}

    /** Resets the password for the selected player if the parent is authenticated
     * @param newPassword The new password to set
     * @return true if the password was reset successfully, false otherwise
     */
    public boolean resetPlayerPassword(String newPassword) {
        if (!isAuthenticated || selectedPlayer == null) {
            return false;
        }

        selectedPlayer.changePassword(selectedPlayer, selectedPlayer, newPassword);
        return playerDatabase.updatePlayer(selectedPlayer);
    }

    /** Resets the statistics for the selected player if the parent is authenticated
     * @return true if the statistics were reset successfully, false otherwise
     */
    public boolean resetPlayerStatistics() {
        if (!isAuthenticated || selectedPlayer == null) {
            return false;
        }
        //Statistics reset = new Statistics();
        //selectedPlayer.setStatistics(reset);
        return playerDatabase.updatePlayer(selectedPlayer);
    }


    /** Resets all global high scores if the parent is authenticated
     * @return true if the high scores were reset successfully, false otherwise
     */
    public boolean resetGlobalHighScores() {
        if (!isAuthenticated) {
            return false;
        }
        List<Player> childPlayers = playerDatabase.getAllChildPlayers();
        for (Player child : childPlayers) {
            //child.getStatistics().setMaxHighScore(0);
            playerDatabase.updatePlayer(child);
        }

        return true;
    }

    /** Deletes the account for the selected player if the parent is authenticated
     * @return true if the account was deleted successfully, false otherwise
     */
    public boolean deletePlayerAccount() {
        if (!isAuthenticated || selectedPlayer == null) {
            return false;
        }

        boolean removed = playerDatabase.removePlayer(selectedPlayer.getUsername());

        if (removed) {
            selectedPlayer  = null;
            isAuthenticated = false;
        }

        return removed;
    }

    /** Returns whether the parent is currently authenticated
     * @return true if authenticated, false otherwise
     */
    public boolean isAuthenticated() {
        return isAuthenticated;
    }

    /** Returns the currently selected player
     * @return The selected player
     */
    public Player getSelectedPlayer() {
        return selectedPlayer;
    }
}