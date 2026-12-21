package domain;

import java.util.List;

public final class MockPlayAreaListener implements PlayAreaListener {
    private final MockPositionBuilder remaining;

    public MockPlayAreaListener(int[]... cells) {
        this.remaining = new MockPositionBuilder(cells);
    }

    @Override
    public void onExclude(List<Position> cells) {
        for (Position cell : cells) {
            cell.export(remaining);
        }
    }

    public void verify() {
        remaining.verify();
    }
}