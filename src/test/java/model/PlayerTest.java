package model;

import models.Player;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PlayerTest {
        private Player parentPlayer;
        private Player childPlayer;
        private Player parentPlayer2;
        
        @BeforeEach
        public void setUp() {
            parentPlayer = new Player("john_doe", "password123", "GH67890", "Lisa");
            childPlayer = new Player("jane_doe", "password456", "GH67890");
            parentPlayer2 = new Player("bob_smith", "password789", "H5678", "Mike");
        }

        // Test getters
        @Test
        public void testGetUsername() {
            assertEquals(parentPlayer.getUsername(), "john_doe");
        }

        @Test
        public void testGetPassword() {
            assertEquals(parentPlayer.getPassword(), "password123");
        }
        @Test
        public void testGetParentalControlPassword() {
            assertEquals(parentPlayer.getPassword(), "password123");
        }
        @Test
        public void testGetParentalID() {
            assertEquals(parentPlayer.getParentalID(), "GH67890");
        }
        @Test
        public void testGetRole() {
            assertEquals(parentPlayer.getRole(), Player.Role.PARENT);
            assertEquals(childPlayer.getRole(), Player.Role.CHILD);
        }
        @Test
        public void testGetRecoveryAnswer() {
            assertEquals(parentPlayer.getRecoveryAnswer(), "Lisa");
        }
        @Test
        public void testSettingssGettersAndSetters(){
            parentPlayer.getSettings().setDarkMode(true);
            assertTrue(parentPlayer.getSettings().isDarkMode());
            parentPlayer.getSettings().setOnSoundMode(false);
            assertFalse(parentPlayer.getSettings().isOnSoundMode());
        }
        
        @Test
        public void testProgressGettersAndSetters(){
            childPlayer.getProgress().setCoins(2);
            assertEquals(childPlayer.getProgress().getCoins(), 2);
            parentPlayer.getProgress().setCurrentLevel(3);
            assertEquals(parentPlayer.getProgress().getCurrentLevel(), 3);
        }

        @Test
        public void testPlayerStatisticsGettersAndSetters(){
            childPlayer.getStatistics().setPlayerAverageWpm(5.0f);
            assertEquals(childPlayer.getStatistics().getPlayerAverageWpm(), 5.0f);
            childPlayer.getStatistics().setPlayerPeakWpm(10.0f);
            assertEquals(childPlayer.getStatistics().getPlayerPeakWpm(), 10.0f);
            childPlayer.getStatistics().setPlayerAccuracy(19.0f);
            assertEquals(childPlayer.getStatistics().getPlayerAccuracy(), 19.0f);
            childPlayer.getStatistics().setPlayerTotalErrorCount(3);
            assertEquals(childPlayer.getStatistics().getPlayerTotalErrorCount(), 3);
            childPlayer.getStatistics().setPlayerMaxHighScore(1500);
            assertEquals(childPlayer.getStatistics().getPlayerMaxHighScore(), 1500);
            childPlayer.getStatistics().setPlayerTotalGameplayTime(0.0f);
            childPlayer.getStatistics().setPlayerTotalWordsTypedCorrectly(0);
            assertEquals(childPlayer.getStatistics().getPlayerTotalWordsTypedCorrectly(), 0);

            childPlayer.getStatistics().reset();
            assertEquals(childPlayer.getStatistics().getPlayerAverageWpm(), 0.0f);
            assertEquals(childPlayer.getStatistics().getPlayerPeakWpm(), 0.0f);
            assertEquals(childPlayer.getStatistics().getPlayerAccuracy(), 0.0f);
            assertEquals(childPlayer.getStatistics().getPlayerTotalErrorCount(), 0);
            assertEquals(childPlayer.getStatistics().getPlayerMaxHighScore(), 0);
            assertEquals(childPlayer.getStatistics().getPlayerTotalGameplayTime(), 0.0f);
            assertEquals(childPlayer.getStatistics().getPlayerTotalWordsTypedCorrectly(), 0);

        }

        

        @Test
        public void testLoginCredentials() {
            assertTrue(parentPlayer.login("john_doe", "password123"));
        }
        @Test
        public void testLoginWrongUsername() {
            assertFalse(parentPlayer.login("wronguser", "password123"));
        }
        @Test
        public void testLoginWrongPassword() {
            assertFalse(parentPlayer.login("john_doe", "wrongpassword"));
        }
        @Test
        public void testLoginWrongBoth() {
            assertFalse(parentPlayer.login("wronguser", "wrongpassword"));
        }
        @Test
        public void testLoginEmpty() {
            assertFalse(parentPlayer.login("", ""));
        }
        
        //Test acess to parental controls
        @Test
        public void testCanAccessParentalControls() {
            assertTrue(parentPlayer.canAccessParentalControls(parentPlayer, childPlayer));
        }
        @Test
        public void testCannotAccessParentalControlsWrongRole() {
            assertFalse(childPlayer.canAccessParentalControls(childPlayer, childPlayer));
        }
        @Test
        public void testCannotAccessParentalControlsWrongParentalID() {
            assertFalse(parentPlayer2.canAccessParentalControls(parentPlayer2, childPlayer));
        }

        //Test change password
        @Test
        public void testChangePasswordValid() {
            parentPlayer.changePassword(parentPlayer, childPlayer, "newpassword456");
            assertEquals(childPlayer.getPassword(), "newpassword456");
        }
        @Test
        public void testChangePasswordChild() {
            // Child tried to change parent's password - should not work
            childPlayer.changePassword(childPlayer, parentPlayer, "newpassword456");
            assertEquals(parentPlayer.getPassword(), "password123"); // Should remain unchanged

        }
        @Test
        public void testChangePasswordWrongParentalID() {
            // parentPlayer2 has different parental ID, so cannot change childPlayer's password
            parentPlayer2.changePassword(parentPlayer2, childPlayer, "shouldfail");
            assertEquals(childPlayer.getPassword(), "password456"); // Should remain unchanged from setUp
        }
        @Test
        public void testChangePasswordEmpty() {
            parentPlayer.changePassword(parentPlayer, childPlayer, ""); // Should not allow empty password
            assertNotEquals(childPlayer.getPassword(), "");
        }
}
