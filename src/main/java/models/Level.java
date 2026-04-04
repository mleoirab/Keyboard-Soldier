package models;
/**
 * The level class determines all the features of a given level, such as the speed of it's enemies,
 * the length of it's words, and the target score of each level.
 * @author Declan Hallam
 * @version 1.0
 */
public class Level {
    private int levelNumber;
    private float difficultyMultiplier;
    private int targetScore;
    private float spawnRate;
    private int[] wordLengthRange;
    private int levelTime;

    
    /** Initializes a new Level
     * @param levelNum the levels given ID in sequence
     * @param difficulty the difficulty of the level. Affects speed of enemies
     * @param target the target score that must be reached by the end of the level
     * @param rate the speed at which enemies are spawned
     * @param wordLengthRange array of length two. First element is the lower bound, second element is the higher one.
     * @param levelTime Length of the level in seconds
     */
    public Level(int levelNum, float difficulty, int target, int rate, int[] wordLengthRange, int levelTime){
        this.levelNumber = levelNum;
        this.difficultyMultiplier = difficulty;
        this.targetScore = target;
        this.spawnRate = rate;
        this.wordLengthRange = wordLengthRange;
        this.levelTime = levelTime;
    }

    /** Gets the spawn rate
     * @return the spawn rate
     */
    public float getSpawnRate() {
        return spawnRate;
    }

    /** Gets the difficulty multiplier
     * @return the spawn rate
     */
    public float getDifficultyMultiplier() {
        return difficultyMultiplier;
    }

    /** Gets the range of words length
     * @return the range of words length
     */
    public int[] getWordLengthRange() {
        return wordLengthRange;
    }

    /** Gets the target score
     * @return the target score
     */
    public int getTargetScore() {
        return targetScore;
    }

    /** Gets the time limit for the level
     * @return the time limit for the level
     */
    public int getLevelTime(){
        return levelTime;
    }
}
