package main.java.models;

/** Parental control class handles all the additional copntrols that parents and teachers have access to in the game
 * @author Fatima Bala
 * @version 1.0
 * 
 */

import java.io.IOException;

import main.java.controller.GameEngine;
import main.java.models.Player;
import google.gson.Gson;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class ParentalControl {
    /** The database of players */
    private String database;
    /** The database for global high scores */
    private String globalHighScoresDatabase;
    /** The currently selected player */
    private Player selectedPlayer;
    /** Indicates if the parent is authenticated */
    private boolean isAuthenticated;

    /** Initializes a new ParentalControl with the given database 
     * @param database The database of players
     * @param globalHighScoresDatabase The database for global high scores
     * @param selectedPlayer The currently selected player
    */
    public ParentalControl(Player selectedPlayer, String database, String globalHighScoresDatabase) {
        this.database = database;
        this.globalHighScoresDatabase = globalHighScoresDatabase;
        this.selectedPlayer = selectedPlayer;
        this.isAuthenticated = false;
    }

    /** Authenticates the parent player with the given password
     * @param password The password to authenticate
     */
    public void authenticate(String password) {
        if (selectedPlayer != null && selectedPlayer.getPassword().equals(password)) {
            isAuthenticated = true;
        }
    }

    /** Resets the password for the selected player if the parent is authenticated and has access to parental controls
     * @param newPassword The new password
     */
    public void resetPlayerPassword(Player player, String newPassword) {
        if (isAuthenticated && selectedPlayer != null) {
            player.setPassword(newPassword);
        }
    }
    /** Resets the statistics for the selected player in the database
     * @param player The player whose statistics will be reset
     */
    public void resetPlayerStatistics(Player player) {
        Gson gson = new Gson();
        if (isAuthenticated && selectedPlayer != null) {
            try {
                FileReader reader = new FileReader(database);
                JsonArray jsonObject = JsonParser.parse(reader).getAsJsonArray();
                reader.close();

                JSONArray playerData = new JSObject();
                playerData.remove(player.getStatistics());
            } catch (IOException e) {
                System.err.println("Error resetting player statistics: " + e.getMessage());
            }
        }
    }

    /** Resets the global high scores in the database
     */
    public void resetGlobalHighScores() {
        if (isAuthenticated) {
            try {
                FileWriter writer = new FileWriter(globalHighScoresDatabase);
                writer.write("[]"); // Reset to an empty array
                writer.close();
            } catch (IOException e) {
                System.err.println("Error resetting global high scores: " + e.getMessage());
            }
        }
    }
    /** Deletes the account for the specified player
     * @param player The player whose account will be deleted
     */
    public void deletePlayerAccount(Player player) {
        if (isAuthenticated && selectedPlayer != null) {
            try {
                FileReader reader = new FileReader(database);
                JsonArray jsonObject = JsonParser.parse(reader).getAsJsonArray();
                reader.close();

                jsonObject.remove(player);
            } catch (IOException e) {
                System.err.println("Error deleting player account: " + e.getMessage());
            }
        }
    }
}

