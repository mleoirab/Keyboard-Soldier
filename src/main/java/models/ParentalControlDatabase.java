package models;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;


import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
/**
 * ParentalControlDatabase handles all file I/O operations for parentalcontrol.json
 * @author Fatima Bala
 * @version 1.0
 */
public class ParentalControlDatabase {
    /** The path to the parentalcontrol.json file */
    private final String filePath;
    /** The list of parental control entries loaded from the database */
    private List<ParentalControl.ParentalControlData> entries;

    /** Initializes a new ParentalControlDatabase with the given file path
     * @param filePath The path to the parentalcontrol.json file
     */
    public ParentalControlDatabase(String filePath) {
        this.filePath = filePath;
        this.entries  = new ArrayList<>();
        loadDatabase();
    }

    /** Loads all parental control entries from the database into memory
     * @return true if the database was loaded successfully, false otherwise
     */
    public boolean loadDatabase() {
        Gson gson = new GsonBuilder().create();

        if (!Files.exists(Paths.get(filePath))) {
            System.err.println("File not found: " + filePath);
            return false;
        }

        try (BufferedReader reader = Files.newBufferedReader(Paths.get(filePath))) {
            ParentalControl.ParentalControlData[] loadedData = gson.fromJson(
                reader, ParentalControl.ParentalControlData[].class
            );

            entries.clear();

            if (loadedData == null) {
                return true;
            }

            for (ParentalControl.ParentalControlData entry : loadedData) {
                if (entry != null) {
                    entries.add(entry);
                }
            }

            return true;

        } catch (IOException e) {
            System.err.println("Error loading parental control database: " + e.getMessage());
            return false;
        }
    }

    /** Writes the entries back to parentalcontrol.json
     * @return true if the database was saved successfully, false otherwise
     */
    private boolean saveDatabase() {
        Gson gson = new GsonBuilder().setPrettyPrinting().create();

        try (BufferedWriter writer = Files.newBufferedWriter(Paths.get(filePath))) {
            gson.toJson(entries, writer);
            return true;
        } catch (IOException e) {
            System.err.println("Error saving parental control database: " + e.getMessage());
            return false;
        }
    }

    /** Authenticates a parental control password for a given parental ID
     * @param parentalID The parental ID to authenticate
     * @param password The password to authenticate
     * @return true if the password matches, false otherwise
     */
    public boolean authenticate(String parentalID, String password) {
        for (ParentalControl.ParentalControlData entry : entries) {
            if (entry.parentalID.equals(parentalID) &&
                entry.parentalControlPassword.equals(password)) {
                return true;
            }
        }
        return false;
    }
    /**Recovers a parental control password for a given parental ID
     * @param parentalID The parental ID to recover
     * @param recoveryAnswer The recovery answer to verify
     * @return true if the recovery answer matches, false otherwise
     */
    public boolean recoverPassword(String parentalID, String recoveryAnswer) {
        for (ParentalControl.ParentalControlData entry : entries) {
            if (entry.parentalID.equals(parentalID) &&
                entry.recoveryAnswer.equals(recoveryAnswer)) {
                return true;
            }
        }
        return false;
    }

    /** Updates the parental control password for a given parental ID
     * @param parentalID The parental ID to update
     * @param newPassword The new password to set
     * @return true if the password was updated successfully, false if parental ID not found
     */
    public boolean updatePassword(String parentalID, String newPassword) {
        for (ParentalControl.ParentalControlData entry : entries) {
            if (entry.parentalID.equals(parentalID)) {
                entry.parentalControlPassword = newPassword;
                return saveDatabase();
            }
        }

        System.err.println("Parental ID not found: " + parentalID);
        return false;
    }
}