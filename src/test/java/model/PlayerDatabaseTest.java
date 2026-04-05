package model;

import org.junit.jupiter.api.*;
import models.Player;
import models.ScreenPlayerDatabase;
import static org.junit.jupiter.api.Assertions.*;


public class PlayerDatabaseTest {

    @Test
    public void testLoadPlayers() {
        assertNotNull(ScreenPlayerDatabase.loadPlayers(), "Should not return null when loading players");
    }
    

    @BeforeEach
    public void setUp() {
        ScreenPlayerDatabase.loadPlayers();
    }

    // Test adding players to the database
    //@Test
    //public void testAddPlayer() {
    //    Player childPlayer = new Player("newUser", "newPassword", "PH12");
    //    Player parentPlayer = new Player("newParent", "parentPassword", "GH67", "Katherine");
    //    assertTrue(ScreenPlayerDatabase.addPlayer(childPlayer));
    //    assertTrue(ScreenPlayerDatabase.addPlayer(parentPlayer));
    //}

    //Test adding a player with an existing username
    @Test
    public void testAddPlayerDuplicateUsername() {
        Player duplicatePlayer = new Player("newUser", "password123", "LHUI", "Lisa");
        assertFalse(ScreenPlayerDatabase.addPlayer(duplicatePlayer));
    }

    @Test
    public void testAddPlayerNull() {
        assertFalse(ScreenPlayerDatabase.addPlayer(null));
    }

    @Test
    public void testAddPlayerMissingFields() {
        Player noUsernamePlayer = new Player(null, "password123", "LHUI", "Lisa");
        assertFalse(ScreenPlayerDatabase.addPlayer(noUsernamePlayer));
        Player noParentalIDPlayer = new Player("userWithoutParentalID", "password123", null, "Lisa");
        assertFalse(ScreenPlayerDatabase.addPlayer(noParentalIDPlayer));
        Player noPasswordPlayer = new Player("userWithoutPassword", null, "LHUI", "Lisa");
        assertFalse(ScreenPlayerDatabase.addPlayer(noPasswordPlayer));
        Player noRecoveryAnswerPlayer = new Player("userWithoutRecoveryAnswer", "password123", "LHUI", null);
        assertFalse(ScreenPlayerDatabase.addPlayer(noRecoveryAnswerPlayer));
    }
    @Test
    public void testFindPlayer() {
        Player found = ScreenPlayerDatabase.findPlayer("newUser");
        assertNotNull(found, "Should find the player that was just added");
        assertEquals("newUser", found.getUsername());
    }

    @Test
    public void testFindPlayerNotFound() {
        Player notFound = ScreenPlayerDatabase.findPlayer("nonExistentUser");
        assertNull(notFound, "Should return null when player is not found");
    }

    @Test
    public void testUpdatePlayer() {
        Player updatedPlayer = new Player("newUser", "updatedPassword", "LHUI", "Lisa");
        assertTrue(ScreenPlayerDatabase.updatePlayer(updatedPlayer), "Should successfully update existing player");
        Player found = ScreenPlayerDatabase.findPlayer("newUser");
        assertNotNull(found, "Should find the player after update");
        assertEquals("updatedPassword", found.getPassword(), "Password should be updated");
    }

    @Test
    public void testRecoverPassword() {
        String recovered = ScreenPlayerDatabase.recoverPassword("newUser", "Lisa");
        assertEquals("updatedPassword", recovered, "Should recover the correct password with correct recovery answer");
    }
}
