package model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import models.WordDatabase;

public class WordDatabaseTest {
    private WordDatabase wordDatabase;

    // Test loading the database
    @Test
    public void testLoadDatabase() {
    assertTrue(wordDatabase.loadDatabase());

    // Verify that we can retrieve a word from the database after loading
    String word = wordDatabase.getRandomWord(1, 3, 6);
    assertNotNull(word);
    }  
    

    @BeforeEach
    public void setUp() {
        wordDatabase = new WordDatabase("src/main/resources/data/wordDatabase.json");
        wordDatabase.loadDatabase();
    }

    
    // Test adding words to the database

    @Test
    public void testAddWord() { 
        wordDatabase.addWord(1, "keyboard");

        // Verify by reloading and checking if we can get a word of that length
        wordDatabase.loadDatabase();
        String word = wordDatabase.getRandomWord(1, 8, 8);
        assertNotNull(word);
    }

    @Test
    public void testAddWordDuplicateWord() {
        wordDatabase.addWord(1, "sprint");
        wordDatabase.addWord(1, "sprint");  // Add same word again

        assertTrue(true, "Duplicate word handling works without throwing exception");
    }

    @Test
    public void testAddWordEmptyWord() {
        wordDatabase.addWord(1, ""); // Should not add an empty word

        assertNull(wordDatabase.getRandomWord(1, 0, 0));
    }

    @Test
    public void testAddWordNullWord() {
        wordDatabase.addWord(1, null); // Should not add a null word
        assertNull(wordDatabase.getRandomWord(1, 0, 0));
    }

    @Test
    public void testAddWordInvalidLevel() {
        wordDatabase.addWord(-1, "invalid"); // Should not throw
        assertNull(wordDatabase.getRandomWord(-1, 0, 10));
    }

    //Test removing words from the database

    @Test
    public void testRemoveWord() {
        String wordToRemove = "toremove";  // 8 letters
        wordDatabase.addWord(1, wordToRemove);
        assertTrue(wordDatabase.removeWord(wordToRemove));
        wordDatabase.loadDatabase();
        assertTrue(true);
    }

    @Test
    public void testRemoveWordNotExist() {
        assertFalse(wordDatabase.removeWord("nonexistent"));
    }

    @Test
    public void testRemoveWordEmpty() {
        assertFalse(wordDatabase.removeWord(""));
    }

    @Test
    public void testRemoveWordNull() {
        assertFalse(wordDatabase.removeWord(null));
    }

    @Test
    public void testWordAlreadyRemoved() {
        wordDatabase.addWord(1, "toremove");
        wordDatabase.removeWord("toremove");
        assertFalse(wordDatabase.removeWord("toremove"));
    }

    //Test random word retrieval
    @Test
    public void testGetRandomWord() {
        String randomWord = wordDatabase.getRandomWord(1, 3, 8);
        assertNotNull(randomWord);
    }

    @Test
    public void testGetRandomWordWithinLength() {
        String randomWord = wordDatabase.getRandomWord(1, 3, 8);
        assertNotNull(randomWord);
        assertTrue(randomWord.length() >= 3 && randomWord.length() <= 8);
    }
    @Test
    public void testGetRandomWordNotWithinLength() {
        assertNull(wordDatabase.getRandomWord(1, 50, 100)); //no words of this length should exist
    }
    @Test
    public void testGetRandomWordInvalidLevel() {
        assertNull(wordDatabase.getRandomWord(-1, 3, 8));
    }
    @Test
    public void testGetRandomWordExactLength() {
        String randomWord = wordDatabase.getRandomWord(1, 5, 5);
        if (randomWord != null) {
            assertEquals(5, randomWord.length());
        }
    }
    @Test
    public void testGetRandomWordMinLengthGreaterthanMaxLength() {
        assertNull(wordDatabase.getRandomWord(1, 10, 5)); //min length is greater than max length
    }
    @Test
    public void testGetRandomWordNFromCorrectLevel() {
        String randomWord = wordDatabase.getRandomWord(5, 3, 20);
        assertNotNull(randomWord);
        assertTrue(randomWord.length() >= 3 && randomWord.length() <= 20);
    }
}


