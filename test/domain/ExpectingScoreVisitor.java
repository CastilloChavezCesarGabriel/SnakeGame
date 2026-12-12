package domain;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.List;
import domain.visitor.ScoreVisitor;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public final class ExpectingScoreVisitor implements ScoreVisitor {
    private final Deque<Integer> scores;

    public ExpectingScoreVisitor(int score) {
        this.scores = new ArrayDeque<>(List.of(score));
    }

    @Override
    public void visitScore(int score) {
        assertFalse(scores.isEmpty(), "An unexpected score was visited");
        assertEquals(scores.removeFirst(), score);
    }

    public void verify() {
        assertTrue(scores.isEmpty(), "The expected score was never visited");
    }
}