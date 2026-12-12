package domain;

import domain.visitor.PositionVisitor;

public final class Position {
    private final int column;
    private final int row;

    public Position(int column, int row) {
        this.column = column;
        this.row = row;
    }

    public Position translate(int deltaColumn, int deltaRow) {
        return new Position(column + deltaColumn, row + deltaRow);
    }

    public boolean matches(Position other) {
        return column == other.column && row == other.row;
    }

    public boolean isWithin(int columns, int rows) {
        return column >= 0 && row >= 0 && column < columns && row < rows;
    }

    public void accept(PositionVisitor visitor) {
        visitor.visitPosition(column, row);
    }
}