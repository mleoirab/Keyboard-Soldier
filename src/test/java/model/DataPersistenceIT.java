package model;

import models.Player;
import models.ScreenPlayerDatabase;



import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import java.util.List;

public class DataPersistenceIT {
    
    @BeforeEach
    public void cleanupBefore() {
        // Clean up any test data before running the test
        List<Player> players = ScreenPlayerDatabase.loadPlayers();
        players.removeIf(p -> p != null && (
            p.getUsername().equals("newUser") ||
            p.getUsername().equals("newParent") ||
            p.getUsername().equals("parentUser") ||
            p.getUsername().equals("childUser")
        ));
        ScreenPlayerDatabase.savePlayers(players);
    }
    
    @AfterEach
    public void cleanupAfter() {
        // Remove test players after each test to ensure clean state for next test
        List<Player> players = ScreenPlayerDatabase.loadPlayers();
        players.removeIf(p -> p != null && (
            p.getUsername().equals("newUser") ||
            p.getUsername().equals("newParent") ||
            p.getUsername().equals("parentUser") ||
            p.getUsername().equals("childUser")
        ));
        ScreenPlayerDatabase.savePlayers(players);
    }
    
    @Test
    public void testPlayerDataPersistence() {
        //Create new players with specific data
        Player childPlayer = new Player("newUser", "updatedPassword", "PH12");
        Player parentPlayer = new Player("newParent", "parentPassword", "GH67", "Katherine");
        childPlayer.getProgress().setCurrentLevel(5);
        childPlayer.getProgress().setCoins(10);
        parentPlayer.getSettings().setDarkMode(true);
        parentPlayer.getStatistics().setPlayerAverageWpm(0.1f);

        // Add players to the database
        boolean childPlayerAdded = ScreenPlayerDatabase.addPlayer(childPlayer);
        boolean parentPlayerAdded = ScreenPlayerDatabase.addPlayer(parentPlayer);
        assertTrue(childPlayerAdded, "Child player should be added successfully");
        assertTrue(parentPlayerAdded, "Parent player should be added successfully");

        // Load players again to verify data persistence
        ScreenPlayerDatabase.loadPlayers();

        // Verify that the data for both players has persisted correctly
        assertEquals(5, ScreenPlayerDatabase.findPlayer("newUser").getProgress().getCurrentLevel(), "Child player's current level should persist");
        assertEquals(10, ScreenPlayerDatabase.findPlayer("newUser").getProgress().getCoins(), "Child player's coins should persist");
        assertTrue(ScreenPlayerDatabase.findPlayer("newParent").getSettings().isDarkMode(), "Parent player's dark mode setting should persist");
        assertEquals(0.1f, ScreenPlayerDatabase.findPlayer("newParent").getStatistics().getPlayerAverageWpm(), "Parent player's average WPM should persist");
    }

    @Test
    public void testParentalControlDataPersistence() {
        // Test that parent-child player relationships persist in database
        Player parent = new Player("parentUser", "parentPass", "GH12345", "Lisa");
        Player child = new Player("childUser", "childPass", "GH12345");
        
        boolean parentAdded = ScreenPlayerDatabase.addPlayer(parent);
        boolean childAdded = ScreenPlayerDatabase.addPlayer(child);
        assertTrue(parentAdded, "Parent player should be added successfully");
        assertTrue(childAdded, "Child player should be added successfully");

        // Verify parent-child relationship by checking both exist with correct role
        ScreenPlayerDatabase.loadPlayers();
        
        Player dbParent = ScreenPlayerDatabase.findPlayer("parentUser");
        Player dbChild = ScreenPlayerDatabase.findPlayer("childUser");
        
        assertNotNull(dbParent, "Parent should exist in database");
        assertNotNull(dbChild, "Child should exist in database");
        assertEquals("PARENT", dbParent.getRole().toString(), "Parent should have PARENT role");
        assertEquals("CHILD", dbChild.getRole().toString(), "Child should have CHILD role");
        assertEquals("Lisa", dbParent.getRecoveryAnswer(), "Parent recovery answer should persist");
    }
}

