package models;

/**
 * A class for calculating game statistics such as WPM and accuracy.
 * @author Cheung Yu Fan
 * @version 1.0
 */
public class GameStatisticsCalculator {

    /* Private fields for storing game statistics */
    private float currentWPM;
    private float currentAccuracy;
    private int errorCount;
    private float peakWPM;
    private int score;
    private int lastCharCount = 0;
    private float lastCharTime = 0f;

    /* Constructor that initializes the game statistics */
    public GameStatisticsCalculator() {
        resetStats();
    }

    /**
     * Calculates the current WPM from a string of typed text.
     * Delegates to {@link #calculateCurrentWPM(float, int)} using the text's character length.
     *
     * @param timerValue the total elapsed typing time in seconds
     * @param text       the full string the player has typed so far; null is treated as empty
     */
    public void calculateCurrentWPM(float timerValue, String text) {
        calculateCurrentWPM(timerValue, text != null ? text.length() : 0);
    }

    /**
     * Calculates the current WPM based on elapsed time and character count.
     * Uses the standard definition of a word as 5 characters.
     *
     *
     * @param timerValue the total elapsed typing time in seconds (must be &gt; 0)
     * @param amount     the total number of characters typed so far
     */
    public void calculateCurrentWPM(float timerValue, int amount) {  //debugged using AI Gemini https://gemini.google.com/share/6220bce6f3b0
        if (timerValue <= 0) {
            this.currentWPM = 0;
            return;
        }

        // Track when characters were last typed
        if (amount != lastCharCount) {
            lastCharCount = amount;
            lastCharTime = timerValue;
        }

        // Decay WPM if player hasn't typed in over 2 seconds
        float idleTime = timerValue - lastCharTime;
        if (idleTime > 2.0f) {
            this.currentWPM -= 0.05f;
            if (this.currentWPM < 0) {
                this.currentWPM = 0;
            }
            return;
        }

        // Normal WPM calculation
        if (amount > 0) {
            this.currentWPM = ((float) amount / 5) / (timerValue / 60);
            if (this.currentWPM > this.peakWPM) {
                this.peakWPM = this.currentWPM;
            }
        }
    }

    /**
     * Calculates the player's current typing accuracy by comparing typed input
     * against the correct text character by character.
     *
     * <p>Characters typed beyond the length of the correct text are counted as errors.
     * Accuracy is expressed as a percentage of correctly typed characters over total
     * characters typed.</p>
     *
     * @param correct a char array of the expected correct text
     * @param input   a char array of what the player has typed so far
     * @return the accuracy as a percentage (0.0 - 100.0), or 0 if input is null or empty
     */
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
     * Calculates the final score for a completed round based on WPM, accuracy,
     * time taken, and difficulty.
     *
     *
     * @param difficultyMultiplier the difficulty scaling factor (e.g. Easy = 1.0, Medium = 1.5, Hard = 2.0);
     *                             must be greater than 0, we have 5 level now
     * @param timerValue           the time taken by the player in seconds; must be greater than 0
     * @return the calculated score for this round as a rounded integer
     * @throws IllegalArgumentException if {@code timerValue} or {@code difficultyMultiplier} is &lt;= 0
     */
    public int calculateScore(float difficultyMultiplier, int timerValue) {
        if (timerValue <= 0) {
            throw new IllegalArgumentException("timerValue must be greater than 0.");
        }
        if (difficultyMultiplier <= 0) {
            throw new IllegalArgumentException("difficultyMultiplier must be greater than 0.");
        }

        float accuracyFactor = this.currentAccuracy / 100.0f;
        float calculatedScore = ((this.currentWPM / 40) * accuracyFactor) / timerValue * difficultyMultiplier * 1000;
        
        return Math.round(calculatedScore);
    }

    /**
     * Adds the given points to the player's cumulative score.
     *
     * @param newPoints the number of points to add
     */
    public void addScore(int newPoints) {
        this.score += newPoints;
    }

    /**
     * Resets all per-round statistics to their default values.
     * Also resets idle detection state so WPM decay behaves correctly from the start of a new round.
     */
    public void resetStats() {
        this.currentWPM = 0;
        this.currentAccuracy = 0;
        this.errorCount = 0;
        this.peakWPM = 0;
        this.score = 0;
        this.lastCharCount = 0;
        this.lastCharTime = -2f;
    }

    /**
     * Returns the player's cumulative score.
     *
     * @return the current score
     */
    public int getScore() {
        return this.score;
    }

    /**
     * Returns the player's current words per minute.
     *
     * @return the current WPM
     */
    public float getCurrentWPM() {
        return this.currentWPM;
    }

    /**
     * Returns the highest WPM the player reached during the current round.
     *
     * @return the peak WPM
     */
    public float getPeakWPM() {
        return this.peakWPM;
    }

    /**
     * Returns the player's current typing accuracy as a percentage.
     *
     * @return the current accuracy (0.0 - 100.0)
     */
    public float getCurrentAccuracy() {
        return this.currentAccuracy;
    }

    /**
     * Returns the total number of incorrectly typed characters in the current round.
     *
     * @return the error count
     */
    public int getErrorCount() {
        return this.errorCount;
    }
}