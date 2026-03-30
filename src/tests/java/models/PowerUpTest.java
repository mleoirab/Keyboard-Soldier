package models;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import controller.GameEngine;

public class PowerUpTest {
    
    @Test
    public void testTimeReduction(){
        ReduceTimePowerUp testPowerUpTime = new ReduceTimePowerUp("testName", 100, 10);
        controller.GameEngine gameEngine = new GameEngine();
        int testStartTime = gameEngine.getLevelStartTime();
        gameEngine.applyPowerUp(testPowerUpTime);
        int testRemainingTime = gameEngine.getTimeRemaining();
        assertEquals(testPowerUpTime.getReductionAmount(), (testStartTime - testRemainingTime));
    }

    @Test
    public void testHealing(){
        RestoreHealthPowerUp testPowerUpHeal = new RestoreHealthPowerUp("testName", 100, 1);
        controller.GameEngine gameEngine = new GameEngine();;
        int testStartHealth = gameEngine.getHp();
        gameEngine.applyPowerUp(testPowerUpHeal);
        int testRemainingHealth = gameEngine.getHp();
        assertEquals(testPowerUpHeal.getReplenishAmount(), (testStartHealth - testRemainingHealth));
    }

    @Test
    public void testClearZombies(){
        ClearZombiePowerUp testPowerUpZombie = new ClearZombiePowerUp("testName", 100);
        controller.GameEngine gameEngine = new GameEngine();;
        gameEngine.spawnZombie();
        gameEngine.applyPowerUp(testPowerUpZombie);
        Zombie[] testZombies = gameEngine.getActiveZombies();
        assertEquals(0, testZombies.length);
    }
}
