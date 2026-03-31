package controller;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class GameEngineTest{
    private GameEngine gameEngine = new GameEngine();

    @Test
    void startGameTest(){
        fail(); // Cannot be implemented yet
    }

    @Test
    void spawnZombieTest(){
        gameEngine.spawnZombie();
        assertEquals(1, gameEngine.getActiveZombies().length);
    }

    @Test
    void clearZombieTest(){
        gameEngine.clearZombies();
        assertEquals(0, gameEngine.getActiveZombies().length);
    }
}