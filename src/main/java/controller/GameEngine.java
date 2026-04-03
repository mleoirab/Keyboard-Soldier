package controller;

import interfaces.PowerUp;
import models.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
/**
 * The Game Engine is a class that controlles all elements of the gameplay sections of this project
 * It's subclass is {@Link Statistics}, which controlls the players statistics over the course of 
 * a gameplay segment. 
 * @author Declan Hallam
 * @version 1.0
 */
public class GameEngine {
    private Player activePlayer;
    private int currentLevel;
    private int timeRemaining;
    private Zombie[] activeZombies;
    private int levelStartTime;
    private boolean isGameOver;
    private Level[] levelList;
    private int remainingHP;
    private int errorCount;
    private static GameStatisticsCalculator statistics;

    /** Initializes a new GameEngine
     */
    public GameEngine(){
        activePlayer = null;
        currentLevel = 0;
        timeRemaining = 0;
        activeZombies = new Zombie[0];
        levelStartTime = 0;
        isGameOver = false;
        levelList = new Level[0];
        remainingHP = 0;
        errorCount = 0;
        statistics = new GameStatisticsCalculator(this);
    }
    
    /** Starts the gameplay segment, which includes tracking WPM, acuracy,
     * and begins the timer for the level
     * @param timer The timer which tracks the length of the level, and
     * is used to calculate WPM.
     */
    public static void startGame(Timer timer){
        timer.start();
        //reqires the rest of everything to fuction
    }

    /** Reduces the time remaining by the given amount in seconds
     * @param seconds reduces the remaining time by x in seconds
     */
    public void reduceLevelTimer(int seconds){
        timeRemaining -= seconds;
    }

    /** Clears the actives zombies on screen
     * @see spawnZombie
     */
    public void clearZombies(){
        for (int i = 0; i < activeZombies.length; i++) {
            activeZombies[i] = null;
        }
    }

    /** Spawns a new zombie onto the screen, and adds it to the list
     * of active zombies.
     * @see clearZombies
     */
    public void spawnZombie(){
        Zombie newZombie = new Zombie();
        Zombie[] tmpArray = new Zombie[activeZombies.length + 1];
        for (int i = 0; i < activeZombies.length; i++) {
            tmpArray[i] = activeZombies[i];
        }
        activeZombies = tmpArray;
    }

    /** Activates the provided powerup to have its relevent effects
     * @param powerUp the powerup to be activated
     */
    public void applyPowerUp(PowerUp powerUp){
        powerUp.activate();
    }

    /** Ends the gameplay segment and transitions to the end-of-game statistics
     * scene.
     */
    public void gameOver(){
        //todo: Ping SceneManager to go to a GameOver scene
    }
    
    /** Calls the statistics subclass to calculate the current WPM
     * @param timerValue the current value of the timer in seconds
     * @param text All of the text the user has typed, which will be calculated into WPM
     * @return the current WPM
     * @see calculateAccuracy
     */
    //public static int calculateCurrentWPM(int timerValue, String text){
        //return statistics.calculateCurrentWPM(timerValue, text);
    //}

    /** Calls the statistics subclass to calculate the current accuracy
     * @param correct A character array of the correct sentence, for the input to be compared against
     * @param input A character array of the currently typed letters, which is checked against the correct letters
     * @return the current accuracy
     * @see calculateCurrentWPM
     */
    public float calculateAccuracy(char[] correct, char[] input){
        return statistics.calculateAccuracy(correct, input);
    }

    /** Gets the active player
     * @return the active player
     */
    public Player getActivePlayer() {
        return activePlayer;
    }

    /** Gets the current level
     * @return the the current level
     */
    public int getCurrentLevel() {
        return currentLevel;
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

    /** Gets the 
     * @return the active player
     */
    public int getLevelStartTime(){
        return levelStartTime;
    }

    /** Sets the active player
     * @param activePlayer the new active player
     */
    public void setActivePlayer(Player activePlayer) {
        this.activePlayer = activePlayer;
    }

    /** Sets the current health
     * @param health the new current health
     */
    public void setHp(int health){
        remainingHP = health;
    }

    /** Sets the current level
     * @param health the new current level
     */
    public void setCurrentLevel(int currentLevel) {
        this.currentLevel = currentLevel;
    }

    /** Sets the error count
     * @param errorCount the new error count 
     */
    public void setErrorCount(int errorCount) {
        this.errorCount = errorCount;
    }

    /** Sets the level list
     * @param levelList sets the new level list
     */
    public void setLevelList(Level[] levelList) {
        this.levelList = levelList;
    }

    /** Sets the level starting time 
     * @param newStartTime the new level starting time
     */
    public void setLevelStartTime(int newStartTime){
        levelStartTime = newStartTime;
        timeRemaining = newStartTime;
    }
}