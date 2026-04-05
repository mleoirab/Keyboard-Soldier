package controller;

import org.junit.jupiter.api.Test;

import models.Zombie;

import static org.junit.jupiter.api.Assertions.*;

public class GameEngineTest{
    private GameEngine gameEngine = new GameEngine();

    @Test
    void spawnZombieTest(){
        gameEngine.clearZombies();
        gameEngine.spawnZombie();
        assertEquals(1, gameEngine.getActiveZombies().length);
    }

     @Test
    void clearZombieTest(){
        gameEngine.clearZombies();
        assertEquals(0, gameEngine.getActiveZombies().length);
    }

    @Test
    void startGameTest() throws InterruptedException{
        gameEngine.setCurrentLevel(0);
        gameEngine.startGame();
        Thread.sleep(1001);
        gameEngine.stopGame();
        assertEquals(59, gameEngine.getTimeRemaining());
    }

    @Test
    void reduceLevelTimer() {
        gameEngine.setCurrentLevel(0);
        gameEngine.startGame();
        gameEngine.stopGame();
        gameEngine.reduceLevelTimer(10);
        assertEquals(50, gameEngine.getTimeRemaining());
    }
}