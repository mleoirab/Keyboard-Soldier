package controller;

import interfaces.PowerUp;
import models.*;
import javax.swing.*;

/**
 * The Game Engine is a class that controlles all elements of the gameplay sections of this project
 * It's subclass is {@Link Statistics}, which controlls the players statistics over the course of
 * a gameplay segment.
 * @author Declan Hallam
 * @version 1.0
 */
public class GameEngine {
    private static Player activePlayer;
    private static int currentLevel;
    private static int timeRemaining;
    private static Zombie[] activeZombies;
    private static int levelStartTime;
    private static boolean isGameOver;
    private static Level[] levelList;
    private static int remainingHP;
    private static int errorCount;
    private static int totalTyped;
    private static GameStatisticsCalculator statistics;
    private static Timer countdownTimer;
    private static Timer WPMAccuracyTimer;
    private static float totalTimeTyping;
    private static boolean hasStartedTyping; // ← tracks first keystroke

    /** Initializes a new GameEngine
     */
    static {
        activePlayer = null;
        currentLevel = 0;
        timeRemaining = 0;
        activeZombies = new Zombie[0];
        levelStartTime = 0;
        isGameOver = false;
        levelList = new Level[]{
            new Level(1, 1.0f, 2000, 1, new int[]{3, 5}, 60),
            new Level(2, 1.3f, 4000, 2, new int[]{4, 7}, 120),
            new Level(3, 1.8f, 6000, 3, new int[]{2, 8}, 180),
            new Level(4, 1.5f, 8000, 2, new int[]{6, 9}, 180),
            new Level(5, 2f,  20000, 4, new int[]{5, 8}, 400)
        };
        remainingHP = 5;
        errorCount = 0;
        totalTyped = 0;
        hasStartedTyping = false;
        statistics = new GameStatisticsCalculator();
        countdownTimer = new Timer(1000, e -> {
            timeRemaining -= 1;
            if(timeRemaining <= 0){
                isGameOver = true;
                stopGame();
            }
        });
        // Ticks every 10ms — only runs after first keystroke
        WPMAccuracyTimer = new Timer(10, e -> {
            totalTimeTyping += 0.01f;
            statistics.calculateCurrentWPM(totalTimeTyping, totalTyped);
        });
    }
    
    /** Starts the gameplay segment
     * and begins the timer for the level
     * @param timer The timer which tracks the length of the level, and
     * is used to calculate WPM.
     */
    public static void startGame(){
        setLevelStartTime(levelList[currentLevel].getLevelTime());
        countdownTimer.start();
        WPMAccuracyTimer.start(); 
    }

    /** Stops the gameplay segment
     * and ends the timer for the level
     */
    public static void stopGame(){
        countdownTimer.stop();
    }
    /** Starts the timer for the WPM calculation
     */
    public static void startTyping(){
        WPMAccuracyTimer.start();
    }

    /** Stops the timer for the WPM calculation
     */
    public static void stopTyping(){
        WPMAccuracyTimer.stop();
    }

    /**
     * Call this on every keystroke from your UI.
     * Starts the WPM timer on first keypress so totalTimeTyping
     * only counts time the player is actually engaged.
     */
    public static void notifyKeyPress() {
        if (!hasStartedTyping) {
            hasStartedTyping = true;
            startTyping();
        }
    }

    /** Reduces the time remaining by the given amount in seconds
     * @param seconds reduces the remaining time by x in seconds
     */
    public void reduceLevelTimer(int seconds) {
        timeRemaining -= seconds;
    }

    /** Clears the active zombies on screen */
    public void clearZombies() {
        for (int i = 0; i < activeZombies.length; i++) {
            activeZombies[i] = null;
        }
        activeZombies = new Zombie[0];
    }
    /** Removes a specific zombie from the active zombies
     * @param zombie The zombie to be removed from the function
     * @see clearZombies
     * @see spawnZombie
     */
    public void removeZombie(Zombie zombie){
        for (int i = 0; i < activeZombies.length; i++) {
            if (activeZombies[i].equals(zombie)) {
                Zombie[] tmpArray = new Zombie[activeZombies.length - 1];
                for (int j = 0; j < i; j++) {
                    tmpArray[j] = activeZombies[j];
                }
                for (int j = i; j < activeZombies.length - 1; j++) {
                    tmpArray[j] = activeZombies[j + 1];
                }
                activeZombies = tmpArray;
            }
        }
    }

    /** Spawns a new zombie onto the screen, and adds it to the list
     * of active zombies.
     * @param word The word the zombie will spawn with (optional)
     * @see clearZombies
     * @see removeZombie
     */
    public void spawnZombie(){
        Zombie newZombie = new Zombie();
        Zombie[] tmpArray = new Zombie[activeZombies.length + 1];
        for (int i = 0; i < activeZombies.length; i++) {
            tmpArray[i] = activeZombies[i];
        }
        tmpArray[tmpArray.length - 1] = newZombie;
        activeZombies = tmpArray;
    }

    public void spawnZombie(String word) {
        System.out.println(word);
        Zombie newZombie = new Zombie(word);
        Zombie[] tmpArray = new Zombie[activeZombies.length + 1];
        for (int i = 0; i < activeZombies.length; i++) {
            tmpArray[i] = activeZombies[i];
        }
        tmpArray[tmpArray.length - 1] = newZombie;
        activeZombies = tmpArray;
    }

    /** Applies the given powerup
     *  @param powerUp the powerup to be applied
     */
    public void applyPowerUp(PowerUp powerUp) {
        powerUp.activate();
    }

    public void gameOver() {
        isGameOver = true;
    }
    
    /** Calls the statistics subclass to calculate the current WPM
     * @param timerValue the current value of the timer in seconds
     * @param text All of the text the user has typed, which will be calculated into WPM
     * @return the current WPM
     * @see calculateAccuracy
     */
    public static float calculateCurrentWPM(){
        statistics.calculateCurrentWPM(totalTimeTyping, totalTyped);
        return statistics.getCurrentWPM();
    }

    public static float calculateCurrentWPM(int seconds, String characters) {
        statistics.calculateCurrentWPM(seconds, characters);
        return statistics.getCurrentWPM();
    }

    public float calculateAccuracy(char[] correct, char[] input) {
        return statistics.calculateAccuracy(correct, input);
    }

    /** Adds score to the current score in Statistics
     * @param addScore score to be added
     */
    public void addScore(int addScore){
        statistics.addScore(addScore);
    }
    
    /** Calculates the score for the end of the level
     * @return final score for the level
     */
    public int calculateFinalScore(){
        return statistics.calculateScore(levelList[currentLevel].getDifficultyMultiplier(),timeRemaining);
    }

    /** Attempts to match the typed word against active zombie words.
     * If a match is found, removes the zombie and updates score/stats.
     * If no match is found, decrements HP and increments error count.
     * @param typedWord the word the player typed
     * @return true if the word matched a zombie, false otherwise
     */
    public boolean tryMatch(String typedWord) {
        if (typedWord == null || typedWord.trim().isEmpty()) {
            return false;
        }

        for (Zombie zombie : activeZombies) {
            if (zombie.getWord().equalsIgnoreCase(typedWord)) {
                removeZombie(zombie);
                addScore(100);
                totalTyped += typedWord.length(); // ← feeds WPM calculation
                return true;
            }
        }

        errorCount++;
        remainingHP--;

        if (remainingHP <= 0) {
            isGameOver = true;
            stopGame();
        }

        return false;
    }

    /** Gets the active player
     * @return the active player
     */
    public Player getActivePlayer() { return activePlayer; }

    /** Gets the current level
     * @return the the current level
     */
    public Level getCurrentLevel() {
        return levelList[currentLevel];
    }

    /** Gets the error count
     * @return the error count
     */
    public int getErrorCount() {
        return errorCount;
    }

    /** Gets the level list
     * @return the level list
     */
    public Level[] getLevelList() {
        return levelList;
    }

    /** Gets the statistics subclass
     * @return the statistics subclass
     */
    public static GameStatisticsCalculator getStatistics() {
        return statistics;
    }

    /** Gets the current Hp
     * @return the current Hp
     */
    public int getHp(){
        return remainingHP;
    }

    /** Gets whether the game is over
     * @return true if the game is over, false otherwise
     */
    public boolean isGameOver() {
        return isGameOver;
    }

    /** Checks if the level was completed (player finished with lives remaining)
     * @return true if game is over and player still has HP > 0, false otherwise
     */
    public boolean isLevelCompleted() {
        // Level is completed if game is over AND player has health remaining
        // This handles both cases:
        // 1. Timer runs out with HP > 0 → Level Completed (advance to next level)
        // 2. Player loses all lives (HP <= 0) → Level Lost (game over screen)
        return isGameOver && remainingHP > 0;
    }

    /** Gets whether the level was lost (game over but not all zombies cleared)
     * @return true if game is over but level was not completed
     */
    public boolean isLevelLost() {
        return isGameOver && !isLevelCompleted();
    }

    /** Gets the time remaining
     * @return the time remaining
     */
    public int getTimeRemaining() {
        return timeRemaining;
    }

    /** Gets the list of active zombies
     * @return the list of actives zombies
     */
    public Zombie[] getActiveZombies(){
        return activeZombies;
    }

    /** Gets the level start time
     * @return the level start time
     */
    public int getLevelStartTime(){
        return levelStartTime;
    }

    /** Gets the total words typed
     * @return the total words typed
     */
    public int getTotalTyped(){
        return totalTyped;
    }

    /** Gets the score
     * @return the score
     */
    public int getScore(){
        return statistics.getScore();
    }

    /** Resets the game state for a level restart
     * Resets all statistics, HP, zombies, and game over flag
     */
    public static void resetGameState() {
        statistics.resetStats();
        remainingHP = 5;
        errorCount = 0;
        totalTyped = 0;
        totalTimeTyping = 0;
<<<<<<< HEAD
        // Clear active zombies from previous level
        activeZombies = new Zombie[0];
        // Reset time remaining based on current level
        if (currentLevel >= 0 && currentLevel < levelList.length) {
            timeRemaining = levelList[currentLevel].getLevelTime();
        }
=======
        isGameOver = false;
        hasStartedTyping = false; // ← reset so timer waits for first keystroke again
>>>>>>> afd6b6e6f7ac0c7c2fca32ab8433724cf55e3772
    }

    /** Sets the active player
     * @param activePlayer the new active player
     */
    public void setActivePlayer(Player activePlayer) { this.activePlayer = activePlayer; }

    /** Sets the current health
     * @param health the new current health
     */
    public void setHp(int health) { remainingHP = health; }

    /** Removes a life when a zombie reaches the shore
     * Decrements remaining HP and triggers game over if HP reaches 0
     */
    public void removeLife() {
        remainingHP--;
        if (remainingHP <= 0) {
            isGameOver = true;
            stopGame();
        }
    }

    /** Removes a zombie from activeZombies by its word
     * Used when a zombie falls to the shore without being typed
     * @param word the word of the zombie to remove
     */
<<<<<<< HEAD
    public void removeZombieByWord(String word) {
        if (word == null) return;
        for (int i = 0; i < activeZombies.length; i++) {
            if (activeZombies[i] != null) {
                Zombie z = activeZombies[i];
                if (z.getWord() != null && z.getWord().equalsIgnoreCase(word)) {
                    removeZombie(z);
                    break;
                }
            }
        }
    }

    /** Sets the current level
     * @param levelNumber the new current level (0-indexed: 0=Level1, 1=Level2, etc.)
     */
    public static void setCurrentLevel(int levelNumber) {
        currentLevel = levelNumber;
    }
=======
    public void setCurrentLevel(int levelNumber) { this.currentLevel = levelNumber; }
>>>>>>> afd6b6e6f7ac0c7c2fca32ab8433724cf55e3772

    /** Sets the error count
     * @param errorCount the new error count 
     */
    public void setErrorCount(int errorCount) { this.errorCount = errorCount; }

    /** Sets the level list
     * @param levelList sets the new level list
     */
    public void setLevelList(Level[] levelList) { this.levelList = levelList; }

    /** Sets the total typed
     * @param levelList sets the new total typed
     */
    public void setTotalTyped(int newTotalTyped) { this.totalTyped = newTotalTyped; }

    /** Sets the level starting time 
     * @param newStartTime the new level starting time
     */
    public static void setLevelStartTime(int newStartTime) {
        levelStartTime = newStartTime;
        timeRemaining = newStartTime;
    }

    /** Gets the word length range for the current level
     * @return array with [minLength, maxLength] for words in current level
     */
    public static int[] getWordLengthRange() {
        if (currentLevel >= 0 && currentLevel < levelList.length) {
            return levelList[currentLevel].getWordLengthRange();
        }
        return new int[]{3, 5}; // Default fallback
    }
}