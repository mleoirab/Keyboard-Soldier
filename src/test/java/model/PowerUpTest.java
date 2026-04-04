package model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import controller.GameEngine;
import models.ClearZombiePowerUp;
import models.ReduceTimePowerUp;
import models.RestoreHealthPowerUp;
import models.Zombie;

public class PowerUpTest {
    
    //Tests for ReduceTimePowerUp, RestoreHealthPowerUp, and ClearZombiePowerUp
    @Test
    public void testTimeReduction(){
        controller.GameEngine gameEngine = new GameEngine();
        ReduceTimePowerUp testPowerUpTime = new ReduceTimePowerUp("testName", 100, 10, gameEngine);
        GameEngine.setLevelStartTime(100);
        int testStartTime = gameEngine.getLevelStartTime();
        gameEngine.applyPowerUp(testPowerUpTime);
        int testRemainingTime = gameEngine.getTimeRemaining();
        assertEquals(testPowerUpTime.getReductionAmount(), (testStartTime - testRemainingTime));
    }

    @Test
    public void testHealing(){
        controller.GameEngine gameEngine = new GameEngine();
        RestoreHealthPowerUp testPowerUpHeal = new RestoreHealthPowerUp("testName", 100, 1, gameEngine);
        gameEngine.setHp(10);
        int testStartHealth = gameEngine.getHp();
        gameEngine.applyPowerUp(testPowerUpHeal);
        int testRemainingHealth = gameEngine.getHp();
        assertEquals(testPowerUpHeal.getReplenishAmount(), (testRemainingHealth - testStartHealth ));
    }

    @Test
    public void testClearZombies(){
        controller.GameEngine gameEngine = new GameEngine();
        ClearZombiePowerUp testPowerUpZombie = new ClearZombiePowerUp("testName", 100, gameEngine);
        gameEngine.spawnZombie();
        gameEngine.applyPowerUp(testPowerUpZombie);
        Zombie[] testZombies = gameEngine.getActiveZombies();
        assertEquals(0, testZombies.length);
    }
}
