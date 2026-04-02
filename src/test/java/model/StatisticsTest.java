package model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import models.GameStatisticsCalculator;

import static org.junit.jupiter.api.Assertions.*;

class StatisticsTest {

    private GameStatisticsCalculator statistics;

    @BeforeEach
    void setUp() {
        // No mocks needed! Pure model testing.
        statistics = new GameStatisticsCalculator();
    }

    // ── calculateCurrentWPM ──────────────────────────────────────────────────

    @Test
    void calculateCurrentWPM_computesCorrectly() {
        // 10 chars / 5 = 2 "words", timer = 60s → 2 WPM
        statistics.calculateCurrentWPM(60, "0123456789");
        assertEquals(2.0f, statistics.getCurrentWPM(), 0.01f);
    }

    @Test
    void calculateCurrentWPM_zeroTimer_doesNotUpdate() {
        statistics.calculateCurrentWPM(0, "hello");
        assertEquals(0.0f, statistics.getCurrentWPM(), 0.01f);
    }

    @Test
    void calculateCurrentWPM_tracksPeakWPM() {
        statistics.calculateCurrentWPM(60, "0123456789");   // 2 WPM
        statistics.calculateCurrentWPM(30, "0123456789");   // 4 WPM — higher
        assertEquals(4.0f, statistics.getPeakWPM(), 0.01f);
    }

    @Test
    void calculateCurrentWPM_peakWPM_doesNotDecreaseOnSlowerRound() {
        statistics.calculateCurrentWPM(30, "0123456789");   // 4 WPM
        statistics.calculateCurrentWPM(60, "0123456789");   // 2 WPM — slower
        assertEquals(4.0f, statistics.getPeakWPM(), 0.01f);
    }

    // ── calculateAccuracy ────────────────────────────────────────────────────

    @Test
    void calculateAccuracy_perfectMatch_returns100() {
        char[] correct = {'h', 'e', 'l', 'l', 'o'};
        char[] input   = {'h', 'e', 'l', 'l', 'o'};
        float accuracy = statistics.calculateAccuracy(correct, input);
        assertEquals(100.0f, accuracy, 0.01f);
    }

    @Test
    void calculateAccuracy_allWrong_returns0() {
        char[] correct = {'a', 'b', 'c'};
        char[] input   = {'x', 'y', 'z'};
        float accuracy = statistics.calculateAccuracy(correct, input);
        assertEquals(0.0f, accuracy, 0.01f);
    }

    @Test
    void calculateAccuracy_partialErrors_computesCorrectly() {
        // 1 error out of 4 chars → 75%
        char[] correct = {'a', 'b', 'c', 'd'};
        char[] input   = {'a', 'b', 'x', 'd'};
        float accuracy = statistics.calculateAccuracy(correct, input);
        assertEquals(75.0f, accuracy, 0.01f);
    }

    @Test
    void calculateAccuracy_emptyInput_returns0() {
        char[] correct = {};
        char[] input   = {};
        float accuracy = statistics.calculateAccuracy(correct, input);
        assertEquals(0.0f, accuracy, 0.01f);
    }

    @Test
    void calculateAccuracy_updatesErrorCount() {
        char[] correct = {'a', 'b', 'c'};
        char[] input   = {'a', 'x', 'z'};
        statistics.calculateAccuracy(correct, input);
        assertEquals(2, statistics.getErrorCount());
    }

    @Test
    void calculateAccuracy_inputLongerThanCorrect_handlesSafelyAndPenalizes() {
        char[] correct = {'c', 'a', 't'};
        char[] input   = {'c', 'a', 't', 's', '!'}; // 2 extra characters
        
        float accuracy = statistics.calculateAccuracy(correct, input);
        
        // Total input length = 5. Correct matches = 3. Errors = 2.
        // (5 - 2) / 5 = 0.60 -> 60%
        assertEquals(60.0f, accuracy, 0.01f);
        assertEquals(2, statistics.getErrorCount());
    }

    // ── calculateScore ───────────────────────────────────────────────────────

    @Test
    void calculateScore_returnsPositiveValue() {
        statistics.calculateCurrentWPM(60, "0123456789"); // 2 WPM
        char[] c = {'a','b','c','d','e'};
        statistics.calculateAccuracy(c, c);               // 100%

        int score = statistics.calculateScore(1.0f, 60);
        assertTrue(score > 0);
    }

    @Test
    void calculateScore_zeroAccuracy_returnsZero() {
        statistics.calculateCurrentWPM(60, "0123456789");
        char[] correct = {'a', 'b'};
        char[] input   = {'x', 'y'};
        statistics.calculateAccuracy(correct, input);     // 0%

        int score = statistics.calculateScore(2.0f, 60);
        assertEquals(0, score);
    }

    @Test
    void calculateScore_higherDifficultyMultiplier_givesHigherScore() {
        statistics.calculateCurrentWPM(60, "0123456789");
        char[] c = {'a','b','c','d','e'};
        statistics.calculateAccuracy(c, c);

        int easyScore = statistics.calculateScore(1.0f, 60);

        // Reset & repeat with hard difficulty (Using the updated empty constructor)
        GameStatisticsCalculator fresh = new GameStatisticsCalculator();
        fresh.calculateCurrentWPM(60, "0123456789");
        fresh.calculateAccuracy(c, c);
        int hardScore = fresh.calculateScore(2.0f, 60);

        assertTrue(hardScore > easyScore);
    }

    @Test
    void calculateScore_accumulatesIntoTotalScore() {
        char[] c = {'a','b','c','d','e'};
        statistics.calculateCurrentWPM(60, "0123456789");
        statistics.calculateAccuracy(c, c);
        int round1 = statistics.calculateScore(1.0f, 60);

        statistics.calculateCurrentWPM(60, "0123456789");
        statistics.calculateAccuracy(c, c);
        int round2 = statistics.calculateScore(1.0f, 60);

        assertEquals(round1 + round2, statistics.getScore());
    }

    // ── addScore ─────────────────────────────────────────────────────────────

    @Test
    void addScore_incrementsTotalScore() {
        statistics.addScore(50);
        statistics.addScore(25);
        assertEquals(75, statistics.getScore());
    }

    @Test
    void addScore_initialScoreIsZero() {
        assertEquals(0, statistics.getScore());
    }
}