package main.java.models;

public class ScoreObj {
    private int score;
    private String username;
    private int level;

    public ScoreObj(int score, String username, int level) {
        this.score = score;
        this.username = username;
        this.level = level;
    }

    public int getScore() { return score; }
    public String getUsername() { return username; }
    public int getLevel() { return level; }
}