package main.java.models;

import java.util.ArrayList;
import java.util.List;
import main.java.controller.GameEngine;

public class Leaderboard {
    private List<ScoreObj> highScores;
    private int scoresLimit;
    private GameEngine gameEngine;

    public Leaderboard() {
        this.highScores = new ArrayList<>();
        this.scoresLimit = 10; // default limit
    }

    public void addScore(int score, String username, int level) {
        ScoreObj newScore = new ScoreObj(score, username, level);
        highScores.add(newScore);
        adjustLeaderboard();
    }

    public void removeScore(String username) {
        highScores.removeIf(s -> s.getUsername().equals(username));
    }

    public int getHighestScore() {
        if (highScores.isEmpty()) return 0;
        int highest = Integer.MIN_VALUE;
        for (ScoreObj s : highScores) {
            if (s.getScore() > highest) highest = s.getScore();
        }
        return highest;
    }

    public int getLowestScore() {
        if (highScores.isEmpty()) return 0;
        int lowest = Integer.MAX_VALUE;
        for (ScoreObj s : highScores) {
            if (s.getScore() < lowest) lowest = s.getScore();
        }
        return lowest;
    }

    public void setScoresLimit(int limit) {
        this.scoresLimit = limit;
        adjustLeaderboard();
    }

    public void adjustLeaderboard() {
        // Sort descending by score
        highScores.sort((a, b) -> b.getScore() - a.getScore());
        // Trim to limit
        if (highScores.size() > scoresLimit) {
            highScores = highScores.subList(0, scoresLimit);
        }
    }

    public void clearScores() {
        highScores.clear();
    }
}