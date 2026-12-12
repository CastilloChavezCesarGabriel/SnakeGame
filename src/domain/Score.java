package domain;

import domain.visitor.ScoreVisitor;

public final class Score {
    private int points;

    public Score() {
        reset();
    }

    public void increment() {
        points++;
    }

    public void reset() {
        points = 0;
    }

    public void accept(ScoreVisitor visitor) {
        visitor.visitScore(points);
    }
}