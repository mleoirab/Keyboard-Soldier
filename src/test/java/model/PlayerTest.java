package model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import models.Player;

public class PlayerTest {
        private Player parentPlayer;
        private Player childPlayer;
        private Player parentPlayer2;
        
        @BeforeEach
        public void setUp() {
            parentPlayer = new Player("john_doe", "password123", 123456789, Player.Role.PARENT);
            childPlayer = new Player("jane_doe", "password456", 123456789, Player.Role.CHILD);
            parentPlayer2 = new Player("bob_smith", "password789", 999999999, Player.Role.PARENT);
        }

        // Test getters
        @Test
        public void testGetUsername() {
            assert parentPlayer.getUsername().equals("john_doe") : "Username getter failed";
        }

        @Test
        public void testGetPassword() {
            assert parentPlayer.getPassword().equals("password123") : "Password getter failed";
        }
        @Test
        public void testGetParentalControlPassword() {
            assert parentPlayer.getParentalControlPassword().equals("password123") : "Parental control password getter failed";
        }
        @Test
        public void testGetParentalID() {
            assert parentPlayer.getParentalID() == 123456789 : "Parental ID getter failed";
        }
        @Test
        public void testGetRole() {
            assert parentPlayer.getRole() == Player.Role.PARENT : "Role getter failed";
        }

        // Test login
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
        //test acess to parental controls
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
            childPlayer.changePassword(childPlayer, parentPlayer, "newpassword456");
            assertEquals(parentPlayer.getPassword(), "password123");

        }
        @Test
        public void testChangePasswordWrongParentalID() {
            parentPlayer2.changePassword(parentPlayer2, childPlayer, "shouldfail");
            assertEquals(childPlayer.getPassword(), "newpassword456");
        }
        @Test
        public void testChangePasswordEmpty() {
            parentPlayer.changePassword(parentPlayer, childPlayer, "");
            assertEquals(childPlayer.getPassword(), "");
        }
}
