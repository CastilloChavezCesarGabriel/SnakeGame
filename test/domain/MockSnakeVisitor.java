package domain;

import domain.visitor.SnakeVisitor;

public final class MockSnakeVisitor implements SnakeVisitor {
    private final MockPositionVisitor cells;

    public MockSnakeVisitor(int[]... cells) {
        this.cells = new MockPositionVisitor(cells);
    }

    @Override
    public void visitSnake(Snake snake) {
        snake.iterate(cells);
    }

    public void verify() {
        cells.verify();
    }
}