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
        assertTrue(wordDatabase.getTotalWordsLoaded() > 0, "No words were loaded from the database");
    }  
    
    // Test adding words to the database
    @Test
    public void testAddWord(){
        assertTrue(wordDatabase.addWord(1, "test"));
    }
    @Test
    public void testAddWordNewLevel() {
        assertTrue(wordDatabase.addWord(6, "newword"));
    }

    @Test
    public void testAddWordDuplicateWord() {
        wordDatabase.addWord(1, "sprint");
        assertFalse(wordDatabase.addWord(1, "sprint"));
    }

    @Test
    public void testAddWordEmptyWord() {
        assertFalse(wordDatabase.addWord(1, ""));
    }
    @Test
    public void testInvalidLevel() {
        assertFalse(wordDatabase.addWord(-1, "invalid"));
    }

    //Test removing words from the database
    @Test
    public void testRemoveWord() {
        wordDatabase.addWord(1, "toremove");
        assertTrue(wordDatabase.removeWord(1, "toremove"));
    }

    @Test
    public void testRemoveWordNotExist() {
        assertFalse(wordDatabase.removeWord(1, "nonexistent"));
    }

    @Test
    public void testRemoveWordEmpty() {
        assertFalse(wordDatabase.removeWord(1, ""));
    }

    @Test
    public void testRemoveWordInvalidLevel() {
        assertFalse(wordDatabase.removeWord(-1, "invalid"));
    }

    @Test
    public void testWordAlreadyRemoved() {
        wordDatabase.addWord(1, "toremove");
        wordDatabase.removeWord(1, "toremove");
        assertFalse(wordDatabase.removeWord(1, "toremove"));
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


