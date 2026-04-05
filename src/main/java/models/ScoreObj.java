package models;

/**
 * A class representing a single score entry on the leaderboard.
 * @author Cheung Yu Fan
 * @version 1.0
 */
public class ScoreObj {
    private int score;
    private String username;
    private int level;

    /* Constructor that initializes a score entry 
    *@ param score The points achieved.
     * @param username The player's identifier.
     * @param level The stage or difficulty where the score was achieved.
     */
    public ScoreObj(int score, String username, int level) {
        this.score = score;
        this.username = username;
        this.level = level;
    }
    /* Getter methods */
    public int getScore() { return score; }
    public String getUsername() { return username; }
    public int getLevel() { return level; }
}