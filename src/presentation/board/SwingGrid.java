package presentation.board;

import java.awt.Dimension;

public final class SwingGrid {
    private static final int CELL_SIZE = 20;

    public int measure(int cells) {
        return cells * CELL_SIZE;
    }

    public Dimension span(int columns, int rows) {
        int width = measure(columns);
        int height = measure(rows);
        return new Dimension(width, height);
    }
}