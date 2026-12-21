package presentation.victory;

import java.util.Random;

public enum ConfettiRange {
    COLUMN(0, 1),
    ROW(-0.6, 0),
    DRIFT(-0.15, 0.15),
    FALL(1.7, 2.3),
    ROTATION(-720, 720);
    private final double lowest;
    private final double highest;

    ConfettiRange(double lowest, double highest) {
        this.lowest = lowest;
        this.highest = highest;
    }

    public double pick(Random random) {
        return lowest + random.nextDouble() * (highest - lowest);
    }
}