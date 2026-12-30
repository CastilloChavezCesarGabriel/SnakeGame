package domain;

import java.util.ArrayList;
import java.util.List;

public final class PlayArea {
    private final int columns;
    private final int rows;

    public PlayArea(int columns, int rows) {
        this.columns = columns;
        this.rows = rows;
    }

    public void exclude(List<Position> body, PlayAreaListener listener) {
        if (!isFull(body)) {
            List<Position> free = gather(body);
            listener.onExclude(free);
        }
    }

    public void report(Position head, List<Position> body, GameListener listener) {
        if (head.isWithin(columns, rows)) {
            announce(body, listener);
        } else {
            listener.onEnd();
        }
    }

    private void announce(List<Position> body, GameListener listener) {
        if (isFull(body)) {
            listener.onWin();
        } else {
            listener.onAdvance();
        }
    }

    private List<Position> gather(List<Position> body) {
        List<Position> free = new ArrayList<>();
        for (int index = 0; index < columns * rows; index++) {
            Position cell = locate(index);
            if (isFree(cell, body)) {
                free.add(cell);
            }
        }

        return free;
    }

    private boolean isFull(List<Position> body) {
        List<Position> free = gather(body);
        return free.isEmpty();
    }

    private boolean isFree(Position cell, List<Position> body) {
        for (Position segment : body) {
            if (segment.matches(cell)) {
                return false;
            }
        }

        return true;
    }

    private Position locate(int index) {
        return new Position(index % columns, index / columns);
    }
}