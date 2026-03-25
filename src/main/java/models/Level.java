package main.java.models;

public class Level {
    private int levelNumber;
    private float difficultyMultiplier;
    private int targetScore;
    private float spawnRate;
    private int[] wordLengthRange;

    public Level(int levelNum, float difficulty, int target, int rate, int[] wordLengthRange){
        this.levelNumber = levelNum;
        this.difficultyMultiplier = difficulty;
        this.targetScore = target;
        this.spawnRate = rate;
        this.wordLengthRange = wordLengthRange;
    }

    public float getSpawnRate() {
        return spawnRate;
    }

    public float getDifficultyMultiplier() {
        return difficultyMultiplier;
    }

    public int[] getWordLengthRange() {
        return wordLengthRange;
    }

    public int getTargetScore() {
        return targetScore;
    }
}
