package domain;

import domain.visitor.SnakeVisitor;

public final class ExpectingSnakeVisitor implements SnakeVisitor {
    private final ExpectingPositionVisitor cells;

    public ExpectingSnakeVisitor(int[]... cells) {
        this.cells = new ExpectingPositionVisitor(cells);
    }

    @Override
    public void visitSnake(Snake snake) {
        snake.iterate(cells);
    }

    public void verify() {
        cells.verify();
    }
}