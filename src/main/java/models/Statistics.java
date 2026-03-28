package main.java.models;

import main.java.controller.GameEngine;

public class Statistics {
    private float currentWPM;
    private float currentAccuracy;
    private int errorCount;
    private float peakWPM;
    private int score;
    private GameEngine gameEngine;
    

    public Statistics(GameEngine gameEngine) {
        this.gameEngine = gameEngine;
        this.currentWPM = 0;
        this.currentAccuracy = 0;
        this.errorCount = 0;
        this.peakWPM = 0;
        this.score = 0;
    }

    public static int calculateCurrentWPM(int timerValue, String text){
    return text.length()*12/timerValue;
    }

    public float calcualteAccuracy(char[] correct, char[] input){
        errorCount = 0;
        for (int i = 0; i < input.length; i++) {
            if (input[i] != correct[i]){
            errorCount += 1;
            }
        }
        return (((float)input.length - (float)errorCount) / (float)input.length) * 100;
    }

    public int calculateScore() {
        // I forget what logic do we want about the score, will finish after next meeting
        return score;
    }

    public void addScore(int score) {
        this.score += score;
        if (currentWPM > peakWPM) {
            peakWPM = currentWPM;
        }
    }
}