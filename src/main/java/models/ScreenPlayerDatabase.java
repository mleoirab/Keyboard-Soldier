package models;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonSyntaxException;
import com.google.gson.reflect.TypeToken;
import java.io.*;
import java.lang.reflect.Type;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

/**
 * A class for managing the player database.
 * @author Mathew Horrack
 * @version 1.0
 */
public class ScreenPlayerDatabase {
    private static final String FILE_PATH = "src/main/resources/data/players.json";
    private static Gson gson = new GsonBuilder().setPrettyPrinting().create();

    public ScreenPlayerDatabase(String filePath){

    }
    /** Loads all players from the database file. 
     * @return A list of Player objects loaded from the database, or an empty list if the file does not exist or is invalid.
    */
    public static List<Player> loadPlayers() {
        try {
            if (!Files.exists(Paths.get(FILE_PATH))) {
                return new ArrayList<>();
            }
            
            try (Reader reader = new FileReader(FILE_PATH)) {
                Type listType = new TypeToken<List<Player>>(){}.getType();
                List<Player> players = gson.fromJson(reader, listType);
                return players != null ? players : new ArrayList<>();
            }
        } catch (JsonSyntaxException e) {
            System.err.println("Invalid JSON in players file: " + e.getMessage());
            return new ArrayList<>();
        } catch (IOException e) {
            System.err.println("Error loading players: " + e.getMessage());
            return new ArrayList<>();
        }
    }
    /** Saves all players to the database file.
     * @param players The list of players to save.
     * @return true if the save was successful, false otherwise.
     */
    public static boolean savePlayers(List<Player> players) {
        try {
            // Ensure directory exists
            Files.createDirectories(Paths.get("src/main/resources/data"));
            
            try (Writer writer = new FileWriter(FILE_PATH)) {
                gson.toJson(players, writer);
                return true;
            }
        } catch (IOException e) {
            System.err.println("Error saving players: " + e.getMessage());
            return false;
        }
    }
    /** Finds a player by their username.
     * @param username The username to search for.
     * @return The Player object if found, null otherwise.
     */
    public static Player findPlayer(String username) {
        for (Player p : loadPlayers()) {
            if (p != null && p.getUsername() != null && p.getUsername().equals(username)) return p;
        }
        return null;
    }
    /** Adds a new player to the database if the username is not already taken and the player data is valid.
     * @param newPlayer The Player object to add.
     * @return true if the player was added successfully, false if the username is taken or data is invalid.
     */
    public static boolean addPlayer(Player newPlayer) {
        if (newPlayer == null) {
            return false;
        }
        if (newPlayer.getUsername() == null || newPlayer.getUsername().trim().isEmpty()) {
            return false;
        }
        if (newPlayer.getPassword() == null || newPlayer.getPassword().trim().isEmpty()) {
            return false;
        }
        if (newPlayer.getParentalID() == null || newPlayer.getParentalID().trim().isEmpty()) {
            return false;
        }
        // For parent players, recovery answer must not be null
        if (newPlayer.getRole() == Player.Role.PARENT && 
            (newPlayer.getRecoveryAnswer() == null || newPlayer.getRecoveryAnswer().trim().isEmpty())) {
            return false;
        }
        
        List<Player> players = loadPlayers();
        if (findPlayer(newPlayer.getUsername()) == null) {
            players.add(newPlayer);
            return savePlayers(players);
        }
        return false;
    }
    /** Updates an existing player's data in the database. The player is identified by their username.
     * @param updated The Player object containing updated data. The username must match an existing player.
     * @return true if the update was successful, false if the player was not found or data is invalid.
     */
    public static boolean updatePlayer(Player updated) {
        if (updated == null || updated.getUsername() == null) return false;
        List<Player> players = loadPlayers();
        for (int i = 0; i < players.size(); i++) {
            if (players.get(i) != null && players.get(i).getUsername() != null && players.get(i).getUsername().equals(updated.getUsername())) {
                players.set(i, updated);
                break;
            }
        }
        return savePlayers(players);
    }
    /** Finds a player's username by their parental code.
     * @param code The parental code to search for.
     * @return The username if found, null otherwise.
     */
    public static String getUsernameByCode(String code) {
        if (code == null) return null;
        for (Player p : loadPlayers()) {
            if (p != null && p.getParentalID() != null && p.getParentalID().equals(code)
                    && p.getRole() == Player.Role.PARENT) {
                return p.getUsername();
            }
        }
        return null; // no player found with that code
    }

    /** Recovers a player's password using their username and recovery answer.
     * @param username The username of the player whose password is to be recovered.
     * @param recoveryAnswer The recovery answer provided by the player.
     * @return The player's password if the recovery answer is correct, null otherwise.
     */
    public static String recoverPassword(String username, String recoveryAnswer) {
    Player p = findPlayer(username);
    if (p == null) return null; // username not found

    String storedAnswer = p.getRecoveryAnswer();
    if (storedAnswer == null) return null; // player has no recovery answer set

    if (storedAnswer.equalsIgnoreCase(recoveryAnswer.trim())) {
        return p.getPassword();
    }
    return null; // wrong answer
}
}