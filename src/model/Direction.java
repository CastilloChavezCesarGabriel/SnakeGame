package model;

public enum Direction {
    UP(0, -1),
    DOWN(0, 1),
    LEFT(-1, 0),
    RIGHT(1, 0);
    private final int column;
    private final int row;

    Direction(int column, int row) {
        this.column = column;
        this.row = row;
    }

    public Position translate(Position current) {
        return current.translate(column, row);
    }

    public Direction turn(Direction requested) {
        if (isOpposite(requested)) {
            return this;
        }

        return requested;
    }

    private boolean isOpposite(Direction other) {
        return column + other.column == 0
            && row + other.row == 0;
    }
}