package models;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

/**
 * PlayerDatabase handles all file I/O operations for players.json
 * @author Fatima Bala
 * @version 1.0
 */
public class PlayerDatabase {
    /** The path to the players.json file */
    private final String filePath;
    /** The list of players loaded from the database */
    private List<Player> players;

    /** Initializes a new PlayerDatabase with the given file path
     * @param filePath The path to the players.json file
     */
    public PlayerDatabase(String filePath) {
        this.filePath = filePath;
        this.players = new ArrayList<>();
    }

    /** Loads player data from the players.json file
     * @param filePath The path to the JSON file containing the player data
     * @return true if the data was loaded successfully, false otherwise
     */
    public boolean loadPlayerData (String filePath) {
        Gson gson = new GsonBuilder().create();
        if (!Files.exists(Paths.get(filePath))) {
            System.err.println("File not found: " + filePath);
            return false;
        }

        try (BufferedReader reader = Files.newBufferedReader(Paths.get(filePath))) {
            Player[] loadedPlayers = gson.fromJson(reader, Player[].class);

            players.clear(); // Clear existing players before loading new data

            if (loadedPlayers == null) {
                return true; // Successfully loaded an empty player list
            }

            for (Player player : loadedPlayers) {
                if (player != null) {
                    players.add(player);
                }
            }
            return true; // Successfully loaded player data
        } catch (IOException e) {
            System.err.println("Error loading player data: " + e.getMessage());
            return false;
        }
    }

    /** Adds a player to the players.json file
     * @param player The player object to save
     * @return true if the data was saved successfully, false otherwise
     */
    public boolean registerPlayer(Player player) {
        
        if (player == null || getPlayerByUsername(player.getUsername()) != null) {
            System.err.println("Player with username '" + player.getUsername() + "' already exists.");
            return false; // Player with the same username already exists or invalid player object
        }

        players.add(player); //Player successfully added to the list
        return savePlayerData(); // Save changes to the database after adding the player
    }

    /** Removes a player from the database
     * @param username The username of the player to remove
     * @return true if the player was removed successfully, false otherwise
     */
    public boolean removePlayer(String username) {
        if (username == null || username.trim().isEmpty()) {
            System.err.println("User name cannot be null or empty.");
            return false; // Invalid input
        }
        // Check if the player exists in the database before attempting to remove
        Player existingPlayer = getPlayerByUsername(username);
        if(existingPlayer != null) {
            players.remove(existingPlayer);
        } else {
            System.err.println("Player with username '" + username + "' not found.");
            return false; // Player not found
        }
        return savePlayerData(); // Save changes to the database after removing the player
    }

    /** Updates an existing player's data in the database
     * @param updatedPlayer The player with updated fields
     * @return true if the player was updated successfully, false if not found
     */
    public boolean updatePlayer(Player updatedPlayer) {
        for (int i = 0; i < players.size(); i++) {
            if (players.get(i).getUsername().equals(updatedPlayer.getUsername())) {
                players.set(i, updatedPlayer);
                return savePlayerData();
            }
        }

        System.err.println("Player not found: " + updatedPlayer.getUsername());
        return false;
    }


    /**Retrieves player based on username 
     * @param username The username of the player to retrieve
     * @return The Player object if found, otherwise null
    */
    public Player getPlayerByUsername(String username) {
        if (username == null || username.trim().isEmpty()) {
            return null; // Invalid input
        }
        for (Player player : players) {
            if (player != null && player.getUsername().equals(username)) {
                return player;
            }
        }
        return null; // Player not found
    }
    /** Gets all the child players for global high score table
     * @return A list of all child players in the database
     */
    public List<Player> getAllChildPlayers(){
        List<Player> childPlayers = new ArrayList<>();
        for (Player player : players) {
            if (player != null && player.getRole() == Player.Role.CHILD) {
                childPlayers.add(player);
            }
        }
        return childPlayers;
    }

    /**Saves changes in JSON formatto the players.json file 
     * @return true if the data was saved successfully, false otherwise
     */
    private boolean savePlayerData() {
        Gson gson = new GsonBuilder().setPrettyPrinting().create(); // Use pretty printing for better readability

        try (BufferedWriter writer = Files.newBufferedWriter(Paths.get(filePath))) {
            gson.toJson(players, writer);
            return true;
        } catch (IOException e) {
            System.err.println("Error saving player data: " + e.getMessage());
            return false;
        }
    }
}






