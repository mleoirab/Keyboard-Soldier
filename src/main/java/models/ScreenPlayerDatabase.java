package models;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import java.io.*;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

public class ScreenPlayerDatabase {
    private static final String FILE_PATH = "src/main/resources/data/players.json";
    private static Gson gson = new GsonBuilder().setPrettyPrinting().create();

    
    public static List<Player> loadPlayers() {
        try (Reader reader = new FileReader(FILE_PATH)) {
            Type listType = new TypeToken<List<Player>>(){}.getType();
            return gson.fromJson(reader, listType);
        } catch (IOException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    public static boolean savePlayers(List<Player> players) {
        try (Writer writer = new FileWriter(FILE_PATH)) {
            gson.toJson(players, writer);
            return true;
        } catch (IOException e) {
            e.printStackTrace();
            return false;
        }
    }

    public static Player findPlayer(String username) {
        for (Player p : loadPlayers()) {
            if (p.getUsername().equals(username)) return p;
        }
        return null;
    }

    public static boolean addPlayer(Player newPlayer) {
        if(newPlayer == null || newPlayer.getUsername() == null || newPlayer.getParentalID() == null) {
            return false; // Invalid player data
        }
        List<Player> players = loadPlayers();
        if (findPlayer(newPlayer.getUsername()) != null) {
            return false; // Player with this username already exists
        }
        
        // If this is a parent player, save parental control credentials
        if (newPlayer.getRole() == Player.Role.PARENT) {
            ParentalControlDatabase parentalControlDB = new ParentalControlDatabase("src/main/resources/data/parentalControl.json");
            if (!parentalControlDB.addParentalControlEntry(newPlayer.getUsername(), newPlayer.getParentalID(), newPlayer.getPassword())) {
                System.err.println("Failed to save parental control credentials for: " + newPlayer.getUsername());
                return false;
            }
        }
        
        players.add(newPlayer);
        return savePlayers(players);
    }

    public static boolean updatePlayer(Player updated) {
        if (updated == null || updated.getUsername() == null || updated.getParentalID() == null) {
            return false; // Invalid player data
        }
        List<Player> players = loadPlayers();
        for (int i = 0; i < players.size(); i++) {
            if (players.get(i).getUsername().equals(updated.getUsername())) {
                players.set(i, updated);
                break;
            }
        }
        return savePlayers(players);
    }

    public static String getUsernameByCode(String code) {
        for (Player p : loadPlayers()) {
            if (p.getParentalID().equals(code)) {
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