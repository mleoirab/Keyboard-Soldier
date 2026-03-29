package models;
//player database class copy pasted from this AI conversation: https://claude.ai/share/39cecd06-c9f9-4a72-a034-bc2f3a554376

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import java.io.*;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

public class PlayerDatabase {
    private static final String FILE_PATH = "src/main/resources/data/players.json";
    private static Gson gson = new GsonBuilder().setPrettyPrinting().create();

    // Read all players from the file
    public static List<Player> loadPlayers() {
        try (Reader reader = new FileReader(FILE_PATH)) {
            Type listType = new TypeToken<List<Player>>(){}.getType();
            return gson.fromJson(reader, listType);
        } catch (IOException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    // Save all players back to the file
    public static void savePlayers(List<Player> players) {
        try (Writer writer = new FileWriter(FILE_PATH)) {
            gson.toJson(players, writer);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // Find a player by username
    public static Player findPlayer(String username) {
        for (Player p : loadPlayers()) {
            if (p.username.equals(username)) return p;
        }
        return null;
    }

    // Add a new player (for account creation)
    public static void addPlayer(Player newPlayer) {
        List<Player> players = loadPlayers();
        players.add(newPlayer);
        savePlayers(players);
    }

    // Update an existing player (for saving progress/stats)
    public static void updatePlayer(Player updated) {
        List<Player> players = loadPlayers();
        for (int i = 0; i < players.size(); i++) {
            if (players.get(i).username.equals(updated.username)) {
                players.set(i, updated);
                break;
            }
        }
        savePlayers(players);
    }

    
}
