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

    public ScreenPlayerDatabase(String filePath){

    }
    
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
        List<Player> players = loadPlayers();
        if (findPlayer(newPlayer.getUsername()) == null) {
            players.add(newPlayer);
            return savePlayers(players);
        }
        return false;
    }

    public static boolean updatePlayer(Player updated) {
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