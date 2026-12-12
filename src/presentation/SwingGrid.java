package presentation;

public final class SwingGrid {
    private final int cellSize;

    public SwingGrid(int cellSize) {
        this.cellSize = cellSize;
    }

    public int measure(int cells) {
        return cells * cellSize;
    }
}