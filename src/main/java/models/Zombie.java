package models;

import controller.GameEngine;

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

    public Zombie() {
        this.currentWord = "";
        this.lettersTyped = new char[0];
        this.position = 0;
        this.isFocused = false;
    }

    public boolean equals(Zombie other){
        if(other.isFocused && this.isFocused && other.currentWord.equals(this.currentWord)){
            return true;
        } else {
            return false;
        }
    }

    public void setWord(String word) {
        this.currentWord = word;
        this.lettersTyped = new char[word.length()];
    }

    public String getWord() {
        return currentWord;
    }

    public float getPosition() {
        return position;
    }

    public void changePosition(float newPos) {
        this.position = newPos;
    }

    public void changeFocus(boolean focused) {
        this.isFocused = focused;
    }

    public void setIsFocused(boolean isFocused) {
        this.isFocused = isFocused;
    }

    public boolean getIsFocused() {
        return isFocused;
    }

    public void setSpeed(float newSpeed) {
        this.speed = newSpeed;
    }
}
