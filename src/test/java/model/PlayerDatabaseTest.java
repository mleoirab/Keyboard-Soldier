package model;

import org.junit.jupiter.api.*;
import models.Player;
import models.PlayerDatabase;
import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;


public class PlayerDatabaseTest {

    private ScreenPlayerDatabase playerDatabase;
    

    @BeforeEach
    public void setUp() {
        playerDatabase = new ScreenPlayerDatabase();
        playerDatabase.loadDatabase();
    }

    // Test adding players to the database
    @Test
    public void testAddPlayer() {

        Player childPlayer = new Player("newUser", "newPassword",);
        assertTrue(playerDatabase.addPlayer(childPlayer));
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
        Player existingPlayer = playerDatabase.findPlayer("john_doe");
        assertNotNull(existingPlayer, "Player to remove should exist in the database");
        assertTrue(playerDatabase.removePlayer(existingPlayer));
    }

}
