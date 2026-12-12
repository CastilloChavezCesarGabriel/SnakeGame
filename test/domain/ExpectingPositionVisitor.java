package domain;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.List;
import domain.visitor.PositionVisitor;
import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public final class ExpectingPositionVisitor implements PositionVisitor {
    private final Deque<int[]> cells;

    public ExpectingPositionVisitor(int[]... cells) {
        this.cells = new ArrayDeque<>(List.of(cells));
    }

    @Override
    public void visitPosition(int column, int row) {
        assertFalse(cells.isEmpty(), "An unexpected cell was visited");
        assertArrayEquals(cells.removeFirst(), new int[]{column, row});
    }

    public void verify() {
        assertTrue(cells.isEmpty(), "An expected cell was never visited");
    }
}