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
            if (timeRemaining <= 0) {
                isGameOver = true;
            }
        });
        // Ticks every 10ms — only runs after first keystroke
        WPMAccuracyTimer = new Timer(10, e -> {
            totalTimeTyping += 0.01f;
            statistics.calculateCurrentWPM(totalTimeTyping, totalTyped);
        });
    }


    public static void startGame() {
        setLevelStartTime(levelList[currentLevel].getLevelTime());
        countdownTimer.start();
        WPMAccuracyTimer.start(); 
    }

    public static void stopGame() {
        countdownTimer.stop();
        WPMAccuracyTimer.stop();
    }

    public static void startTyping() {
        //WPMAccuracyTimer.start();
    }

    public static void stopTyping() {
        //WPMAccuracyTimer.stop();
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

    public void removeZombie(Zombie zombie) {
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

    public void spawnZombie() {
        Zombie newZombie = new Zombie();
        Zombie[] tmpArray = new Zombie[activeZombies.length + 1];
        for (int i = 0; i < activeZombies.length; i++) {
            tmpArray[i] = activeZombies[i];
        }
        tmpArray[tmpArray.length - 1] = newZombie;
        activeZombies = tmpArray;
    }

    public void spawnZombie(String word) {
        Zombie newZombie = new Zombie(word);
        Zombie[] tmpArray = new Zombie[activeZombies.length + 1];
        for (int i = 0; i < activeZombies.length; i++) {
            tmpArray[i] = activeZombies[i];
        }
        tmpArray[tmpArray.length - 1] = newZombie;
        activeZombies = tmpArray;
    }

    public void applyPowerUp(PowerUp powerUp) {
        powerUp.activate();
    }

    public void gameOver() {
        //todo: Ping SceneManager to go to a GameOver scene
    }

    public static float calculateCurrentWPM() {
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

    public void addScore(int addScore) {
        statistics.addScore(addScore);
    }

    public int calculateFinalScore() {
        return statistics.calculateScore(levelList[currentLevel].getDifficultyMultiplier(), timeRemaining);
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

    public Player getActivePlayer() { return activePlayer; }
    public Level getCurrentLevel() { return levelList[currentLevel]; }
    public int getErrorCount() { return errorCount; }
    public Level[] getLevelList() { return levelList; }
    public static GameStatisticsCalculator getStatistics() { return statistics; }
    public int getHp() { return remainingHP; }
    public boolean isGameOver() { return isGameOver; }
    public int getTimeRemaining() { return timeRemaining; }
    public Zombie[] getActiveZombies() { return activeZombies; }
    public int getLevelStartTime() { return levelStartTime; }
    public int getTotalTyped() { return totalTyped; }
    public int getScore() { return statistics.getScore(); }

    /** Resets the game state for a level restart */
    public static void resetGameState() {
        statistics.resetStats();
        remainingHP = 5;
        errorCount = 0;
        totalTyped = 0;
        totalTimeTyping = 0;
        isGameOver = false;
        hasStartedTyping = false; // ← reset so timer waits for first keystroke again
    }

    public void setActivePlayer(Player activePlayer) { this.activePlayer = activePlayer; }
    public void setHp(int health) { remainingHP = health; }

    public void removeLife() {
        remainingHP--;
        if (remainingHP <= 0) {
            isGameOver = true;
            stopGame();
        }
    }

    public void setCurrentLevel(int levelNumber) { this.currentLevel = levelNumber; }
    public void setErrorCount(int errorCount) { this.errorCount = errorCount; }
    public void setLevelList(Level[] levelList) { this.levelList = levelList; }
    public void setTotalTyped(int newTotalTyped) { this.totalTyped = newTotalTyped; }

    public static void setLevelStartTime(int newStartTime) {
        levelStartTime = newStartTime;
        timeRemaining = newStartTime;
    }
}