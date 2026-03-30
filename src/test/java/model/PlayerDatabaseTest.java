package model;

import org.junit.jupiter.api.Test;
import models.Player;
import models.PlayerDatabase;
import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;


public class PlayerDatabaseTest {

    private PlayerDatabase playerDatabase;
    

    @BeforeEach
    public void setUp() {
        playerDatabase = new PlayerDatabase("src/main/resources/data/playerdatabase.json");
        playerDatabase.loadDatabase();
    }

    // Test loading the database
    @Test
    public void testLoadDatabase() {
        assertTrue(playerDatabase.loadDatabase());
    }

    // Test adding players to the database
    @Test
    public void testAddPlayer() {
        Player newPlayer = new Player("new_user", "new_password", "new_parental_control_password", "123456789", Player.Role.CHILD);
        assertTrue(playerDatabase.addPlayer(newPlayer));
    }

    //Test adding a player with an existing username
    @Test
    public void testAddPlayerDuplicateUsername() {
        Player duplicatePlayer = new Player("john_doe", "another_password", "another_parental_control_password", "123456789", Player.Role.CHILD);
        assertFalse(playerDatabase.addPlayer(duplicatePlayer));
    }

    //Test removing players from the database
    @Test
    public void testRemovePlayer() {
        Player existingPlayer = playerDatabase.getPlayerByUsername("john_doe");
        assertNotNull(existingPlayer, "Player to remove should exist in the database");
        assertTrue(playerDatabase.removePlayer(existingPlayer));
    }

}
