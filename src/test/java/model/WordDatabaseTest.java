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


    @BeforeEach
    public void setUp() {
        wordDatabase = new WordDatabase("src/main/resources/data/worddatabase.json");
        wordDatabase.loadDatabase();
    }

    // Test loading the database
    @Test
    public void testLoadDatabase() {
        assertTrue(wordDatabase.loadDatabase(), "Failed to load the word database");
        // Verify that we can retrieve a word from the database after loading
        String word = wordDatabase.getRandomWord(1, 3, 6);
        assertNotNull(word, "Should be able to retrieve a word after loading database");
    }  
    
    // Test adding words to the database

    @Test
    public void testAddWord() {
        wordDatabase.addWord(1, "test");
        // Check if word is present after reload
        wordDatabase.loadDatabase();
        String randomWord = wordDatabase.getRandomWord(1, 4, 4);
        assertEquals("test", randomWord);
    }

    @Test
    public void testAddWordDuplicateWord() {
        wordDatabase.addWord(1, "sprint");
        int before = wordDatabase.getRandomWord(1, 6, 6) != null ? 1 : 0;
        wordDatabase.addWord(1, "sprint");
        int after = wordDatabase.getRandomWord(1, 6, 6) != null ? 1 : 0;
        assertEquals(before, after); // Should not add duplicate
    }

    @Test
    public void testAddWordEmptyWord() {
        wordDatabase.addWord(1, ""); // Should not throw
        assertNull(wordDatabase.getRandomWord(1, 0, 0));
    }

    @Test
    public void testAddWordNullWord() {
        wordDatabase.addWord(1, null); // Should not throw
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
        wordDatabase.addWord(1, "toremove");
        assertTrue(wordDatabase.removeWord("toremove"));
        // Check persistence
        wordDatabase.loadDatabase();
        assertNull(wordDatabase.getRandomWord(1, 7, 7));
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
    // Test loading a missing file
    @Test
    public void testLoadDatabaseMissingFile() {
        WordDatabase missingDb = new WordDatabase("nonexistent.json");
        assertFalse(missingDb.loadDatabase());
    }

    // Test loading a corrupt file (simulate by writing invalid JSON)
    @Test
    public void testLoadDatabaseCorruptFile() throws Exception {
        String corruptPath = "src/main/resources/data/corrupt.json";
        java.nio.file.Files.write(java.nio.file.Paths.get(corruptPath), "not a json".getBytes());
        WordDatabase corruptDb = new WordDatabase(corruptPath);
        assertFalse(corruptDb.loadDatabase());
        java.nio.file.Files.delete(java.nio.file.Paths.get(corruptPath));
    }

    // Test getRandomWord when database is empty
    @Test
    public void testGetRandomWordEmptyDatabase() {
        WordDatabase emptyDb = new WordDatabase("src/main/resources/data/empty.json");
        java.io.File f = new java.io.File("src/main/resources/data/empty.json");
        if (f.exists()) f.delete();
        emptyDb.loadDatabase();
        assertNull(emptyDb.getRandomWord(1, 1, 10));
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
        String [] level5 = {"multithreading", "concurrency", "parallelism",
                            "deadlock", "livelock", "starvation",
                            "synchronizer", "executor", "future", "callable"};
        String randomWord = wordDatabase.getRandomWord(5, 3, 20);
        assertNotNull(randomWord);
        assertTrue(java.util.Arrays.asList(level5).contains(randomWord));
    }
}


