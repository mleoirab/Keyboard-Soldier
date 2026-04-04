package models;

public class GameStatisticsCalculator {
    private float currentWPM;
    private float currentAccuracy;
    private int errorCount;
    private float peakWPM;
    private int score;
    private int lastCharCount = 0;
    private float lastCharTime = 0f;

    public GameStatisticsCalculator() {
        resetStats();
    }

    public void calculateCurrentWPM(float timerValue, String text) {
        calculateCurrentWPM(timerValue, text != null ? text.length() : 0);
    }

public void calculateCurrentWPM(float timerValue, int amount) {
    if (timerValue <= 0) {
        this.currentWPM = 0;
        return;
    }

    // Track when characters were last typed
    if (amount != lastCharCount) {
        lastCharCount = amount;
        lastCharTime = timerValue;
    }

    // If player hasn't typed in over 2 seconds, decay WPM toward 0
    float idleTime = timerValue - lastCharTime;
    if (idleTime > 2.0f) {
        this.currentWPM = Math.max(0, this.currentWPM - (this.currentWPM * 0.05f));
        return;
    }

    // Normal WPM calculation
    this.currentWPM = ((float) amount / 5) / (timerValue / 60);
    if (this.currentWPM > this.peakWPM) {
        this.peakWPM = this.currentWPM;
    }
}


    public float calculateAccuracy(char[] correct, char[] input) {
        if (input == null || input.length == 0 || correct == null) {
            this.currentAccuracy = 0;
            return 0;
        }

        // Edge case: correct text is empty but input is not — everything is an error
        if (correct.length == 0) {
            this.errorCount = input.length;
            this.currentAccuracy = 0;
            return 0;
        }

        this.errorCount = 0;

        int minLength = Math.min(input.length, correct.length);
        for (int i = 0; i < minLength; i++) {
            if (input[i] != correct[i]) {
                this.errorCount++;
            }
        }

        // Extra characters typed beyond correct text length are errors
        if (input.length > correct.length) {
            this.errorCount += (input.length - correct.length);
        }

        this.currentAccuracy = (((float) input.length - (float) this.errorCount) / (float) input.length) * 100;
        return this.currentAccuracy;
    }

    /**
     * Calculates the score based on speed, accuracy, time, and difficulty.
     * A faster completion time yields a higher score.
     * @param difficultyMultiplier (e.g., Easy = 1.0f, Medium = 1.5f, Hard = 2.0f)
     * @param timerValue The time taken by the player in seconds (must be > 0)
     * @return The calculated score for this round, or 0 if inputs are invalid
     */
    public int calculateScore(float difficultyMultiplier, int timerValue) {
        if (timerValue <= 0) {
            throw new IllegalArgumentException("timerValue must be greater than 0.");
        }
        if (difficultyMultiplier <= 0) {
            throw new IllegalArgumentException("difficultyMultiplier must be greater than 0.");
        }

        float accuracyFactor = this.currentAccuracy / 100.0f;

        // Divide by timerValue so faster completion yields a higher score
        float calculatedScore = ((this.currentWPM / 40) * accuracyFactor) / timerValue * difficultyMultiplier * 1000;

        return Math.round(calculatedScore);
    }

    public void addScore(int newPoints) {
        this.score += newPoints;
    }

    /**
     * Resets all stats for a new round or game.
     */
    public void resetStats() {
        this.currentWPM = 0;
        this.currentAccuracy = 0;
        this.errorCount = 0;
        this.peakWPM = 0;
        this.score = 0;
    }

    
    public int getScore() {
        return this.score;
    }

    public float getCurrentWPM() {
        return this.currentWPM;
    }

    public float getPeakWPM() {
        return this.peakWPM;
    }

    public float getCurrentAccuracy() {
        return this.currentAccuracy;
    }

    public int getErrorCount() {
        return this.errorCount;
    }
}