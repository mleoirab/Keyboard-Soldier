package models;
//class taken from this AI conversation https://claude.ai/share/39cecd06-c9f9-4a72-a034-bc2f3a554376

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import java.io.*;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

public class HighScoreDatabase {
    private static final String FILE_PATH = "src/main/resources/data/globalhighscores.json";
    private static Gson gson = new GsonBuilder().setPrettyPrinting().create();

    public static class HighScore {
        public String username;
        public int highestScore;
    }

    // Read all high scores
    public static List<HighScore> loadHighScores() {
        try (Reader reader = new FileReader(FILE_PATH)) {
            Type listType = new TypeToken<List<HighScore>>(){}.getType();
            return gson.fromJson(reader, listType);
        } catch (IOException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    // Save all high scores
    public static void saveHighScores(List<HighScore> scores) {
        try (Writer writer = new FileWriter(FILE_PATH)) {
            gson.toJson(scores, writer);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // Reset a specific player's score to 0
    public static void resetScore(String username) {
        List<HighScore> scores = loadHighScores();
        for (HighScore s : scores) {
            if (s.username.equals(username)) {
                s.highestScore = 0;
                break;
            }
        }
        saveHighScores(scores);
    }

    // Get a specific player's high score
    public static HighScore findScore(String username) {
        for (HighScore s : loadHighScores()) {
            if (s.username.equals(username)) return s;
        }
        return null;
    }

    // Add a new player's score entry
    public static void addScore(String username) {
        List<HighScore> scores = loadHighScores();
        HighScore newScore = new HighScore();
        newScore.username = username;
        newScore.highestScore = 0;
        scores.add(newScore);
        saveHighScores(scores);
    }

    // Reset all high scores to 0
    public static void resetAllScores() {
        List<HighScore> scores = loadHighScores();
        for (HighScore s : scores) {
            s.highestScore = 0;
        }
        saveHighScores(scores);
    }

    // Get top 10 high scores in descending order
    public static List<HighScore> getTopTen() {
        List<HighScore> scores = loadHighScores();
        scores.sort((a, b) -> b.highestScore - a.highestScore);
        return scores.subList(0, Math.min(10, scores.size()));
    }
}
