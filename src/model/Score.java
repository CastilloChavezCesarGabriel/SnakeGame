package model;

import model.visitor.ScoreVisitor;

public final class Score implements IFoodListener {
    private int points;

    public Score() {
        reset();
    }

    @Override
    public void onEat() {
        points++;
    }

    public void reset() {
        points = 0;
    }

    public void accept(ScoreVisitor visitor) {
        visitor.visitScore(points);
    }
}