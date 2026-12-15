package domain;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public final class MockPositionBuilder implements PositionBuilder {
    private final Deque<int[]> cells;

    public MockPositionBuilder(int[]... cells) {
        this.cells = new ArrayDeque<>(List.of(cells));
    }

    @Override
    public void addPosition(int column, int row) {
        assertFalse(cells.isEmpty(), "An unexpected cell was added");
        assertArrayEquals(cells.removeFirst(), new int[]{column, row});
    }

    public void verify() {
        assertTrue(cells.isEmpty(), "An expected cell was never added");
    }
}