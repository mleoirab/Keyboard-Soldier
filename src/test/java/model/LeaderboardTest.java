package model;
 
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import models.Leaderboard;
import models.ScoreObj;
 
import java.util.List;
 
import static org.junit.jupiter.api.Assertions.*;
 
class LeaderboardTest {
 
    private Leaderboard leaderboard;
 
    @BeforeEach
    void setUp() {
        leaderboard = new Leaderboard();
    }
 
    // ── addScore ─────────────────────────────────────────────────────────────
 
    @Test
    void addScore_singleEntry_appearsInLeaderboard() {
        leaderboard.addScore(100, "Martin", 1);
        assertEquals(100, leaderboard.getHighestScore());
    }
 
    @Test
    void addScore_multipleEntries_sortedDescending() {
        leaderboard.addScore(50,  "Martin", 1);
        leaderboard.addScore(200, "Declan",   2);
        leaderboard.addScore(75,  "Fatima", 1);
 
        List<ScoreObj> scores = leaderboard.getHighScores();
        assertEquals(200, scores.get(0).getScore());
        assertEquals(75,  scores.get(1).getScore());
        assertEquals(50,  scores.get(2).getScore());
    }
 
    @Test
    void addScore_beyondDefaultLimit_trimsToTen() {
        for (int i = 1; i <= 12; i++) {
            leaderboard.addScore(i * 10, "User" + i, 1);
        }
        assertEquals(10, leaderboard.getHighScores().size());
    }
 
    @Test
    void addScore_beyondLimit_keepsHighestScores() {
        for (int i = 1; i <= 12; i++) {
            leaderboard.addScore(i * 10, "User" + i, 1);
        }
        // Lowest kept score should be 30 (ranks 3–12 of 12 entries → top 10 = 120 down to 30)
        assertEquals(30, leaderboard.getLowestScore());
    }
 
    // ── removeScore ──────────────────────────────────────────────────────────
 
    @Test
    void removeScore_existingUser_isRemoved() {
        leaderboard.addScore(100, "Martin", 1);
        leaderboard.addScore(200, "Declan",   2);
        leaderboard.removeScore("Martin");
 
        List<ScoreObj> scores = leaderboard.getHighScores();
        assertTrue(scores.stream().noneMatch(s -> s.getUsername().equals("Martin")));
        assertEquals(1, scores.size());
    }
 
    @Test
    void removeScore_nonExistentUser_doesNotThrow() {
        leaderboard.addScore(100, "Martin", 1);
        assertDoesNotThrow(() -> leaderboard.removeScore("Ghost"));
        assertEquals(1, leaderboard.getHighScores().size());
    }
 
    @Test
    void removeScore_duplicateUsername_removesAll() {
        leaderboard.addScore(100, "Martin", 1);
        leaderboard.addScore(200, "Martin", 2);
        leaderboard.removeScore("Martin");
        assertTrue(leaderboard.getHighScores().isEmpty());
    }
 
    // ── getHighestScore ───────────────────────────────────────────────────────
 
    @Test
    void getHighestScore_emptyLeaderboard_returnsZero() {
        assertEquals(0, leaderboard.getHighestScore());
    }
 
    @Test
    void getHighestScore_returnsCorrectValue() {
        leaderboard.addScore(50,  "Martin", 1);
        leaderboard.addScore(300, "Declan",   2);
        leaderboard.addScore(150, "Fatima", 1);
        assertEquals(300, leaderboard.getHighestScore());
    }
 
    // ── getLowestScore ────────────────────────────────────────────────────────
 
    @Test
    void getLowestScore_emptyLeaderboard_returnsZero() {
        assertEquals(0, leaderboard.getLowestScore());
    }
 
    @Test
    void getLowestScore_returnsCorrectValue() {
        leaderboard.addScore(50,  "Martin", 1);
        leaderboard.addScore(300, "Declan",   2);
        leaderboard.addScore(150, "Fatima", 1);
        assertEquals(50, leaderboard.getLowestScore());
    }
 
    // ── setScoresLimit ────────────────────────────────────────────────────────
 
    @Test
    void setScoresLimit_reducesExistingEntries() {
        leaderboard.addScore(100, "Martin", 1);
        leaderboard.addScore(200, "Declan",   2);
        leaderboard.addScore(300, "Fatima", 3);
 
        leaderboard.setScoresLimit(2);
 
        assertEquals(2, leaderboard.getHighScores().size());
    }
 
    @Test
    void setScoresLimit_keepsTopScoresAfterTrim() {
        leaderboard.addScore(100, "Martin", 1);
        leaderboard.addScore(200, "Declan",   2);
        leaderboard.addScore(300, "Fatima", 3);
 
        leaderboard.setScoresLimit(2);
 
        List<ScoreObj> scores = leaderboard.getHighScores();
        assertEquals(300, scores.get(0).getScore());
        assertEquals(200, scores.get(1).getScore());
    }
 
    @Test
    void setScoresLimit_limitLargerThanCurrentSize_noTrim() {
        leaderboard.addScore(100, "Martin", 1);
        leaderboard.addScore(200, "Declan",   2);
 
        leaderboard.setScoresLimit(5);
 
        assertEquals(2, leaderboard.getHighScores().size());
    }
 
    // ── adjustLeaderboard ─────────────────────────────────────────────────────
 
    @Test
    void adjustLeaderboard_sortsDescendingAfterManualCall() {
        leaderboard.addScore(150, "Martin", 1);
        leaderboard.addScore(50,  "Declan",   1);
        leaderboard.addScore(300, "Fatima", 2);
 
        leaderboard.adjustLeaderboard();
 
        List<ScoreObj> scores = leaderboard.getHighScores();
        assertEquals(300, scores.get(0).getScore());
        assertEquals(150, scores.get(1).getScore());
        assertEquals(50,  scores.get(2).getScore());
    }
 
    // ── clearScores ───────────────────────────────────────────────────────────
 
    @Test
    void clearScores_removesAllEntries() {
        leaderboard.addScore(100, "Martin", 1);
        leaderboard.addScore(200, "Declan",   2);
        leaderboard.clearScores();
        assertTrue(leaderboard.getHighScores().isEmpty());
    }
 
    @Test
    void clearScores_onEmptyLeaderboard_doesNotThrow() {
        assertDoesNotThrow(() -> leaderboard.clearScores());
    }
 
    @Test
    void clearScores_highestScoreReturnsZeroAfterClear() {
        leaderboard.addScore(500, "Martin", 1);
        leaderboard.clearScores();
        assertEquals(0, leaderboard.getHighestScore());
    }
}