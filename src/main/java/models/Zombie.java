package models;

import controller.GameEngine;
/* A class representing a zombie in the game. 
 * @author Cheung Yu Fan
 * @version 1.0
 */
public class Zombie {
    private String currentWord;
    private char[] lettersTyped;
    private float position;
    private boolean isFocused;
    private float speed;
    private GameEngine gameEngine;
    private WordDatabase wordDatabase;

    public Zombie(String word) {
        this.currentWord = word;
        this.lettersTyped = new char[word.length()];
        this.position = 0;
        this.isFocused = false;
    }
    /* Constructor for creating a zombie with default values */
    public Zombie() {
        this.currentWord = "";
        this.lettersTyped = new char[0];
        this.position = 0;
        this.isFocused = false;
    }
    /* Checks if this zombie is equal to another zombie 
    @param other The other zombie to compare with.
    @return true if the zombies are equal, false otherwise.
     */
    public boolean equals(Zombie other){
        if(other.isFocused && this.isFocused && other.currentWord.equals(this.currentWord)){
            return true;
        } else {
            return false;
        }
    }
    /* Sets the word for this zombie.
     * @param word The word to set.
     */
    public void setWord(String word) {
        this.currentWord = word;
        this.lettersTyped = new char[word.length()];
    }
    /* Gets the word for this zombie.
     * @return The word.
     */
    public String getWord() {
        return currentWord;
    }
    /* Gets the position of this zombie.
     * @return The position.
     */
    public float getPosition() {
        return position;
    }
    /* Gets the speed of this zombie.
     * @return The speed.
     */
    public void changePosition(float newPos) {
        this.position = newPos;
    }
    /* Checks if this zombie is focused.
     * @return true if the zombie is focused, false otherwise.
     */
    public void changeFocus(boolean focused) {
        this.isFocused = focused;
    }
    /* Gets the focus status of this zombie.
     * @return true if the zombie is focused, false otherwise.
     */
    public void setIsFocused(boolean isFocused) {
        this.isFocused = isFocused;
    }
    /* Gets the focus status of this zombie.
     * @return true if the zombie is focused, false otherwise.
     */
    public boolean getIsFocused() {
        return isFocused;
    }
    /* Gets the speed of this zombie.
     * @return The speed.
     */
    public void setSpeed(float newSpeed) {
        this.speed = newSpeed;
    }
}
