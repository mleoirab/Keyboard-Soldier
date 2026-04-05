package models;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * A class for managing and displaying high scores.
 * @author Cheung Yu Fan
 * @version 1.0
 */

public class Leaderboard {
    private List<ScoreObj> highScores;
    private int scoresLimit;

    /**
     * Creates a new leaderboard with a default capacity of 10 slots.
     */
    public Leaderboard() {
        this.highScores = new ArrayList<>();
        this.scoresLimit = 10;
    }

    /**
     * Submits a score to the board. 
     * If the user is already on the leaderboard, their previous entry is completely 
     * replaced by this new one, regardless of whether the new score is higher or lower.
     * The board is automatically sorted and truncated after adding.
     *
     * @param score The points achieved.
     * @param username The player's identifier.
     * @param level The stage or difficulty where the score was achieved.
     */
    public void addScore(int score, String username, int level) {
        removeScore(username); // Remove existing entry for this username if present
        ScoreObj newScore = new ScoreObj(score, username, level);
        highScores.add(newScore);
        adjustLeaderboard();
    }

    /**
     * remove a specific player from the leaderboard completely.
     * Safely ignores the request if the player isn't on the board to begin with.
     */
    public void removeScore(String username) {
        highScores.removeIf(s -> s.getUsername().equals(username));
    }

    /**
     * Gets the current #1 score on the board.
     * Returns 0 if the leaderboard is completely empty.
     */
    public int getHighestScore() {
        if (highScores.isEmpty()) return 0;
        adjustLeaderboard(); // Ensure sorted before reading
        return highScores.get(0).getScore();
    }

    /**
     * Gets the lowest score currently holding a spot on the board.
     * Useful for checking the minimum threshold needed to make the list.
     * Returns 0 if the leaderboard is empty.
     */
    public int getLowestScore() {
        if (highScores.isEmpty()) return 0;
        adjustLeaderboard(); // Ensure sorted before reading
        return highScores.get(highScores.size() - 1).getScore();
    }

    /**
     * Changes how many scores the board can hold.
     * If the new limit is smaller than the current list, the board is immediately 
     * truncated, and players at the bottom will lose their spots.
     *
     * @param limit Must be 1 or greater.
     * @throws IllegalArgumentException if you try to set a limit of 0 or less.
     */
    public void setScoresLimit(int limit) {
        if (limit < 1) throw new IllegalArgumentException("Scores limit must be at least 1.");
        this.scoresLimit = limit;
        adjustLeaderboard();
    }

    public int getScoresLimit() {
        return scoresLimit;
    }

    /**
     * Retrieves the current standings.
     * @return A read-only view of the scores. You cannot add or sort this list directly; 
     * use {@link #addScore} instead.
     */
    public List<ScoreObj> getHighScores() {
        return Collections.unmodifiableList(highScores);
    }

 
    public void adjustLeaderboard() {
        highScores.sort((a, b) -> Integer.compare(b.getScore(), a.getScore()));
        if (highScores.size() > scoresLimit) {
            highScores.subList(scoresLimit, highScores.size()).clear();
        }
    }


    public void clearScores() {
        highScores.clear();
    }
}