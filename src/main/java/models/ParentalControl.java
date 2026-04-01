package models;

import models.Player;
import models.ScreenPlayerDatabase;
import java.util.List;

/**
 * ParentalControl handles all parental control operations for a selected child player
 * @author Fatima Bala
 * @version 1.0
 */
public class ParentalControl {
    /** The parent player */
    private Player parent;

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
        ScreenPlayerDatabase.updatePlayer(selectedPlayer);
        return true;
    }

    /** Resets the statistics for the selected player if the parent is authenticated
     * @return true if the statistics were reset successfully, false otherwise
     */
    public boolean resetPlayerStatistics() {
        if (!isAuthenticated || selectedPlayer == null) {
            return false;
        }
        selectedPlayer.getStatistics().reset();
        ScreenPlayerDatabase.updatePlayer(selectedPlayer);
        return true;
    }


    /** Resets all global high scores if the parent is authenticated
     * @return true if the high scores were reset successfully, false otherwise
     */
    public boolean resetGlobalHighScores() {
        if (!isAuthenticated) {
            return false;
        }
        List<Player> allPlayers = ScreenPlayerDatabase.loadPlayers();
        for (Player player : allPlayers) {
                player.getStatistics().setMaxHighScore(0);
        }
        ScreenPlayerDatabase.savePlayers(allPlayers);
        return true;
    }

    /** Deletes the account for the selected player if the parent is authenticated
     * @return true if the account was deleted successfully, false otherwise
     */
    public boolean deletePlayerAccount() {
        if (!isAuthenticated || selectedPlayer == null) {
            return false;
        }

        List<Player> allPlayers = ScreenPlayerDatabase.loadPlayers();
        allPlayers.removeIf(player -> player.getUsername().equals(selectedPlayer.getUsername()));
        ScreenPlayerDatabase.savePlayers(allPlayers);

        selectedPlayer = null; // Clear the selected player after deletion
        isAuthenticated = false; // Log out the parent after account deletion
        return true;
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

    /** Sets the selected player — resets authentication when switching children
     * @param selectedPlayer The new selected player
     */
    public void setSelectedPlayer(Player selectedPlayer) {
        this.selectedPlayer = selectedPlayer;
        this.isAuthenticated = false;
    }

    /** Returns the parent player
     * @return The parent player
     */
    public Player getParent() {
        return parent;
    }
}
}