package domain;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public final class MockScoreBuilder implements ScoreBuilder {
    private final Deque<Integer> scores;

    public MockScoreBuilder(int score) {
        this.scores = new ArrayDeque<>(List.of(score));
    }

    @Override
    public void addScore(int points) {
        assertFalse(scores.isEmpty(), "An unexpected score was added");
        assertEquals(scores.removeFirst(), points);
    }

    public void verify() {
        assertTrue(scores.isEmpty(), "The expected score was never added");
    }
}