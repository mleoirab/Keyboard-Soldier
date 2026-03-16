package main.java.models;

public class Statistics {
    private float currentWPM;
    private float currentAccuracy;
    private int errorCount;
    private float peakWPM;
    private int score;
    private GameEngine gameEngine;

    Statistics(){}

    public float calculateCurrentWPM(){
        return currentWPM;
    }

    public float calculateAccuracy(){
        return currentAccuracy;
    }

    public int calculateScore(){
        return score;
    }
}
