package presentation;

import domain.Snake;
import domain.visitor.PositionVisitor;
import domain.visitor.SnakeVisitor;
import java.awt.Color;
import java.awt.Graphics2D;
import presentation.design.Ink;

public final class SnakeView implements SnakeVisitor, PositionVisitor {
    private static final Color EDGE = new Color(34, 150, 74);
    private static final int ARC = 6;
    private static final int INSET = 1;
    private final Graphics2D surface;
    private final SwingGrid grid;

    public SnakeView(Graphics2D surface, SwingGrid grid) {
        this.surface = surface;
        this.grid = grid;
    }

    @Override
    public void visitSnake(Snake snake) {
        snake.iterate(this);
    }

    @Override
    public void visitPosition(int column, int row) {
        int left = grid.measure(column);
        int top = grid.measure(row);
        int size = grid.measure(1);
        int innerSize = size - INSET * 2;
        surface.setColor(EDGE);
        surface.fillRoundRect(left, top, size, size, ARC, ARC);
        Ink.GREEN.tint(surface);
        surface.fillRoundRect(left + INSET, top + INSET, innerSize, innerSize, ARC, ARC);
    }
}