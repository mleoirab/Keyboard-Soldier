package main.java.models;

public class GameEngine {
    private Player activePlayer;
    private int currentLevel;
    private int timeRemaining;
    private Zombie[] activeZombies;
    private long levelStartTime;
    private boolean isGameOver;
    private Statistics statistics;
    private Level[] levelList;
    private int remainingHP;
    
    GameEngine(){}
    
    public void startGame(){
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
}