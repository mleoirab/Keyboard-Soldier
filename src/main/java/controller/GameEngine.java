package controller;

import interfaces.PowerUp;
import models.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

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
    private static Statistics statistics;
    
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
        statistics = new Statistics(this);
    }
    
    public static void startGame(Timer timer){
        timer.start();
        //reqires the rest of everything to fuction
    }

    public void reduceLevelTimer(int seconds){
        timeRemaining -= seconds;
    }

    public void clearZombies(){
        for (int i = 0; i < activeZombies.length; i++) {
            activeZombies[i] = null;
        }
    }

    public void spawnZombie(){
        Zombie newZombie = new Zombie();
        Zombie[] tmpArray = new Zombie[activeZombies.length + 1];
        for (int i = 0; i < activeZombies.length; i++) {
            activeZombies[i] = tmpArray[i];
        }
        tmpArray = activeZombies;
    }

    public void applyPowerUp(PowerUp powerup){
        powerup.activate();
    }

    public void gameOver(){
        //todo: Ping SceneManager to go to a GameOver scene
    }
    
    public static int calculateCurrentWPM(int timerValue, String text){
        return statistics.calculateCurrentWPM(timerValue, text);
    }

    public float calcualteAccuracy(char[] correct, char[] input){
        return statistics.calcualteAccuracy(correct, input);
    }

    public Player getActivePlayer() {
        return activePlayer;
    }

    public int getCurrentLevel() {
        return currentLevel;
    }

    public int getErrorCount() {
        return errorCount;
    }

    public Level[] getLevelList() {
        return levelList;
    }

    public static Statistics getStatistics() {
        return statistics;
    }

    public int getHp(){
        return remainingHP;
    }

    public int getTimeRemaining() {
        return timeRemaining;
    }

    public Zombie[] getActiveZombies(){
        return activeZombies;
    }

    public int getLevelStartTime(){
        return levelStartTime;
    }

    public void setActivePlayer(Player activePlayer) {
        this.activePlayer = activePlayer;
    }

    public void setHp(int health){
        remainingHP = health;
    }

    public void setCurrentLevel(int currentLevel) {
        this.currentLevel = currentLevel;
    }

    public void setErrorCount(int errorCount) {
        this.errorCount = errorCount;
    }

    public void setLevelList(Level[] levelList) {
        this.levelList = levelList;
    }

    public void setLevelStartTime(int newStartTime){
        levelStartTime = newStartTime;
        timeRemaining = newStartTime;
    }
}