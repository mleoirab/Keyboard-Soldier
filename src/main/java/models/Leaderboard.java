package models;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Leaderboard {
    private List<ScoreObj> highScores;
    private int scoresLimit;

    public Leaderboard() {
        this.highScores = new ArrayList<>();
        this.scoresLimit = 10;
    }

    // Adds a score, replacing the existing entry if the username already exists
    public void addScore(int score, String username, int level) {
        removeScore(username); // Remove existing entry for this username if present
        ScoreObj newScore = new ScoreObj(score, username, level);
        highScores.add(newScore);
        adjustLeaderboard();
    }

    // Removes all entries matching the username
    public void removeScore(String username) {
        highScores.removeIf(s -> s.getUsername().equals(username));
    }

    public int getHighestScore() {
        if (highScores.isEmpty()) return 0;
        adjustLeaderboard(); // Ensure sorted before reading
        return highScores.get(0).getScore();
    }

    public int getLowestScore() {
        if (highScores.isEmpty()) return 0;
        adjustLeaderboard(); // Ensure sorted before reading
        return highScores.get(highScores.size() - 1).getScore();
    }

    public void setScoresLimit(int limit) {
        if (limit < 1) throw new IllegalArgumentException("Scores limit must be at least 1.");
        this.scoresLimit = limit;
        adjustLeaderboard();
    }

    public int getScoresLimit() {
        return scoresLimit;
    }

    // Returns an unmodifiable view to prevent external mutation
    public List<ScoreObj> getHighScores() {
        return Collections.unmodifiableList(highScores);
    }

    private void adjustLeaderboard() {
        highScores.sort((a, b) -> Integer.compare(b.getScore(), a.getScore()));
        if (highScores.size() > scoresLimit) {
            highScores.subList(scoresLimit, highScores.size()).clear();
        }
    }

    public void clearScores() {
        highScores.clear();
    }
}