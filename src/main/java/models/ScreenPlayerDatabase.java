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

public class ScreenPlayerDatabase {
    private static final String FILE_PATH = "src/main/resources/data/players.json";
    private static Gson gson = new GsonBuilder().setPrettyPrinting().create();

    public ScreenPlayerDatabase(String filePath){

    }
    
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

    public static Player findPlayer(String username) {
        for (Player p : loadPlayers()) {
            if (p != null && p.getUsername() != null && p.getUsername().equals(username)) return p;
        }
        return null;
    }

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

    public static String getUsernameByCode(String code) {
        if (code == null) return null;
        for (Player p : loadPlayers()) {
            if (p != null && p.getParentalID() != null && p.getParentalID().equals(code)) {
                return p.getUsername();
            }
        }
        return null; // no player found with that code
    }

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