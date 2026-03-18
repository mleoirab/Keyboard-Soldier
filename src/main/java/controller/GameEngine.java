package main.java.controller;

import main.java.models.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class GameEngine {
    private Player activePlayer;
    private int currentLevel;
    private int timeRemaining;
    private Zombie[] activeZombies;
    private long levelStartTime;
    private boolean isGameOver;
    private Level[] levelList;
    private int remainingHP;
    private int errorCount;
    
    public GameEngine(){}
    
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
        //todo: Activate powerup
    }

    public void gameOver(){
        //todo: gameOver
    }

    public void changeHP(int health){
        remainingHP = health;
    }
    
    public static int calculateCurrentWPM(int timerValue, String text){
        return text.length()*12/timerValue;
    }

    public float calcualteAccuracy(char[] correct, char[] input){
        errorCount = 0;
        for (int i = 0; i < input.length; i++) {
            if (input[i] != correct[i]){
                errorCount += 1;
            }
        }
        return (((float)input.length - (float)errorCount) / (float)input.length) * 100;
    }
}