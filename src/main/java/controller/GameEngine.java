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

    public void addLives(int lives){
        remainingHP += lives;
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
        //todo: gameOver
    }

    public void setHp(int health){
        remainingHP = health;
    }

    public int getHp(){
        return remainingHP;
    }
    
    public static int calculateCurrentWPM(int timerValue, String text){
        return statistics.calculateCurrentWPM(timerValue, text);
    }

    public float calcualteAccuracy(char[] correct, char[] input){
        return statistics.calcualteAccuracy(correct, input);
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

    public void setLevelStartTime(int newStartTime){
        levelStartTime = newStartTime;
        timeRemaining = newStartTime;
    }
}