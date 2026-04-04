package models;

import java.util.*;

import com.google.gson.*;

import java.io.IOException;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;


/** WordDatabase class handles the storage and retrieval of words for the game
 * @author Fatima Bala
 * @version 1.0
 */

public class WordDatabase {
    /** A map to store words in a specific level */
    private Map<Integer, List<String>> words;
    /** A random number generator for selecting words */
    private Random random;
    /** The file path for the word database */
    private String filePath;

    /** Constructor for the WordDatabase class to initialize the variables and load the default database */
    public WordDatabase() {
        this.words = new HashMap<>();
        this.random = new Random();
        this.filePath = "src/main/resources/data/wordDatabase.json"; // Default file path in this project
    }
    
    /** Constructor that allow for a custom location for the word database file (relative to the working directory). */
    public WordDatabase(String filePath) {
        this.words = new HashMap<>();
        this.random = new Random();
        this.filePath = filePath;
    }
    /** Helper class to help Gson deserialize the JSON data automatically*/
    private static class LevelWord {
        int level;
        List<String> words;
    }

    /** Loads the word database from a JSON file
     * <p> The JSON file is structured as an array of objects, 
     * where each object has a "level" field and a "words". </p>
     * @param filePath The path to the JSON file containing the word data
     * @return true if the database was loaded successfully, false otherwise
     */
    public boolean loadDatabase() {
        Gson gson = new Gson();
        try {
            try (BufferedReader reader = openDatabaseReader()) {
                LevelWord[] levelWordsArray = gson.fromJson(reader, LevelWord[].class);
                words.clear(); // Clear existing words before loading new ones

                if (levelWordsArray != null) {
                    for (LevelWord lw : levelWordsArray) {
                        if (lw != null && lw.words != null) {
                            words.put(lw.level, new ArrayList<>(lw.words));
                        }
                    }
                }
                return true; // Successfully loaded the database
            }
        } catch (Exception e) {
            System.err.println("Error loading word database: " + e.getMessage());
            return false; // Failed to load the database due to an IO error
        }
    }

    /** Retrieves a random word with a specified length range for a given level
     * @param level The current level of the player
     * @param minLength The minimum length of the desired word
     * @param maxLength The maximum length of the desired word
     * @return The word if found, otherwise null
     */
    public String getRandomWord(int currentLevel, int minLength, int maxLength) {
        if (minLength > maxLength) {
            System.err.println("Minimum length cannot be greater than maximum length.");
            return null; // min length is greater than max length
        }
        try(BufferedReader reader = openDatabaseReader()) {
            JsonArray levelWordsArray = JsonParser.parseReader(reader).getAsJsonArray();

            for(JsonElement levelWord: levelWordsArray){
                JsonObject levelWordObject = levelWord.getAsJsonObject();

                if(levelWordObject.get("level").getAsInt() == currentLevel){
                    JsonArray wordsArray = levelWordObject.getAsJsonArray("words");


                    List<String> filteredByLength = new ArrayList<>();
                    for(JsonElement element: wordsArray){
                        String word = element.getAsString();
                        if(word.length() >= minLength && word.length() <= maxLength){
                            filteredByLength.add(word);
                        }
                    }

                    if(filteredByLength.isEmpty()){
                        return null; // No words found within the specified length range
                    }
               return filteredByLength.get(random.nextInt(filteredByLength.size())); // Return a random word from the filtered list
                }
            }
            return null; // No words found for the specified level
        } catch (IOException e) {
            System.err.println("Error retrieving random word: " + e.getMessage());
            return null; // Failed to retrieve a random word due to an IO error
        }
    }

    private BufferedReader openDatabaseReader() throws IOException {
        if (Files.exists(Paths.get(this.filePath))) {
            return Files.newBufferedReader(Paths.get(this.filePath));
        }

        String normalized = this.filePath.startsWith("/") ? this.filePath.substring(1) : this.filePath;
        String[] candidates = {normalized, "data/wordDatabase.json", "wordDatabase.json"};

        for (String candidate : candidates) {
            InputStream input = WordDatabase.class.getClassLoader().getResourceAsStream(candidate);
            if (input != null) {
                return new BufferedReader(new InputStreamReader(input, StandardCharsets.UTF_8));
            }
        }

        throw new IOException("File does not exist: " + this.filePath);
    }

    /** Adds a word to the specified level in the words map
     * @param level The level to which the word belongs
     * @param word The word to add to that level
     */
    public void addWord(int level, String word) {
        if(word == null || word.trim().isEmpty()){
            System.err.println("Cannot add empty word to the database.");
            return; 
        }
        if(level < 1 || level > 5){
            System.err.println("Level must be between 1 and 5.");
            return; 
        }

        Gson gson = new Gson();

        if(words.containsKey(level)){
            if(!words.get(level).contains(word)){
                words.get(level).add(word);
            }
        } else {
            List<String> newWordList = new ArrayList<>();
            newWordList.add(word);
            words.put(level, newWordList);
        }

        List<LevelWord> levelWordsList = new ArrayList<>();
        for(int levelKey : words.keySet()){
            LevelWord lw = new LevelWord();
            lw.level = levelKey;
            lw.words = words.get(levelKey);
            levelWordsList.add(lw);

        }
        try(BufferedWriter writer = Files.newBufferedWriter(Paths.get(this.filePath))) {
            gson.toJson(levelWordsList, writer);
            writer.flush(); // Clear the buffer and write the data to the file
            writer.close();
        } catch (IOException e) {
            System.err.println("Error adding word to database: " + e.getMessage());
        }
    }

    /** Removes a word from the database
     * @param word The word to remove
     * @return true if the word was removed successfully, false otherwise
     */
    public boolean removeWord(String word) {
        if(word == null || word.trim().isEmpty()){
            System.err.println("Cannot remove empty word from the database.");
            return false; 
        }
        
        Gson gson = new Gson();
        boolean wordFoundAndRemoved = false;

        for(int levelKey : words.keySet()){
            if(words.get(levelKey).contains(word)){
                words.get(levelKey).remove(word);
                wordFoundAndRemoved = true;
                break; // Exit the loop once the word is found and removed
            }
        }
        List<LevelWord> levelWordsList = new ArrayList<>();
        for(int levelKey : words.keySet()){
            LevelWord lw = new LevelWord();
            lw.level = levelKey;
            lw.words = words.get(levelKey);
            levelWordsList.add(lw);
        }

        try(BufferedWriter writer = Files.newBufferedWriter(Paths.get(this.filePath))) {
            gson.toJson(levelWordsList, writer);
            writer.flush(); //clear the buffer and write the data to the file
            writer.close();
            return wordFoundAndRemoved; // Return true if the word was found and removed, false otherwise
        } catch (IOException e) {
            System.err.println("Error removing word from database: " + e.getMessage());
            return false; // Failed to remove the word due to an IO error
        }
    }

    /** Gets the internal words map for unit testing purposes
     * @return The map of words organized by level
     */
    public Map<Integer, List<String>> getWords() {
        return this.words;
    }

}