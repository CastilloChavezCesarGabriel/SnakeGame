package domain;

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

    public void export(ScoreBuilder builder) {
        builder.addScore(points);
    }
}