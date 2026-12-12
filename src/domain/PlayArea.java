package domain;

import java.util.Random;

public final class PlayArea {
    private final int columns;
    private final int rows;
    private final Random random;

    public PlayArea(int columns, int rows) {
        this.columns = columns;
        this.rows = rows;
        this.random = new Random();
    }

    public boolean contains(Position position) {
        return position.isWithin(columns, rows);
    }

    public Position pick() {
        int column = random.nextInt(columns);
        int row = random.nextInt(rows);
        return new Position(column, row);
    }
}