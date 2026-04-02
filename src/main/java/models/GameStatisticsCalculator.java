package models;

import controller.GameEngine;

public class GameStatisticsCalculator {
    private float currentWPM;
    private float currentAccuracy;
    private int errorCount;
    private float peakWPM;
    private int score;
    private GameEngine gameEngine = new GameEngine();

    public GameStatisticsCalculator() {
        this.currentWPM = 0;
        this.currentAccuracy = 0;
        this.errorCount = 0;
        this.peakWPM = 0;
        this.score = 0;
    }

    
    public void calculateCurrentWPM(float timerValue, String text) {
        if (timerValue > 0) {
            
            this.currentWPM = ((float) text.length() / 5) / ((float) timerValue / 60);
            
            System.out.println(currentWPM);

            // Track peak WPM
            if (this.currentWPM > this.peakWPM) {
                this.peakWPM = this.currentWPM;
            }
        }
    }

    public void calculateCurrentWPM(float timerValue, int amount) {
        if (timerValue > 0) {
            
            this.currentWPM = ((float) amount / 5) / ((float) timerValue / 60);
            
            // Track peak WPM
            if (this.currentWPM > this.peakWPM) {
                this.peakWPM = this.currentWPM;
            }
        }
    }
    
    public float calculateAccuracy(char[] correct, char[] input) {
        this.errorCount = 0;
        for (int i = 0; i < input.length; i++) {
            if (input[i] != correct[i]) {
                this.errorCount += 1;
            }
        }
        
        if (input.length == 0) return 0; 
        
        this.currentAccuracy = (((float) input.length - (float) this.errorCount) / (float) input.length) * 100;
        return this.currentAccuracy;
    }

    /**
     * Calculates the score based on speed, accuracy, time, and difficulty.
     * @param difficultyMultiplier (e.g., Easy = 1.0f, Medium = 1.5f, Hard = 2.0f)
     * @param timerValue The time taken by the player in seconds
     * @return The calculated score for this round
     */
    public int calculateScore(float difficultyMultiplier, int timerValue) {
        
        float accuracyFactor = this.currentAccuracy / 100.0f;
        
        
        float calculatedScore = (this.currentWPM * accuracyFactor) * timerValue * difficultyMultiplier;
        
        
        int roundScore = Math.round(calculatedScore);
        
        addScore(roundScore);
        return roundScore;
    }

    public int calculateCurrentScore(float difficultyMultiplier) {
        
        float accuracyFactor = this.currentAccuracy / 100.0f;
        
        
        float calculatedScore = (this.currentWPM * accuracyFactor) * difficultyMultiplier;
        
        
        int roundScore = Math.round(calculatedScore);
        
        addScore(roundScore);
        return roundScore;
    }

    public void addScore(int newPoints) {
        this.score += newPoints;
    }
    
    // Getters for UI display
    public int getScore() {
        return this.score;
    }

    public float getCurrentWPM(){
        return currentWPM;
    }
}