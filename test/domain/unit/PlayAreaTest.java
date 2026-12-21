package domain.unit;

import domain.GameEvent;
import domain.MockGameListener;
import domain.MockPlayAreaListener;
import domain.PlayArea;
import domain.Position;
import java.util.List;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class PlayAreaTest {
    private final PlayArea area = new PlayArea(30, 20);
    private final PlayArea pair = new PlayArea(2, 1);
    private final List<Position> body = List.of(new Position(0, 0));
    private final List<Position> filling = List.of(new Position(0, 0), new Position(1, 0));

    @Test
    void contains_whenThePositionIsInside_returnsTrue() {
        boolean inside = area.contains(new Position(29, 19));
        assertTrue(inside);
    }

    @Test
    void contains_whenThePositionIsOutside_returnsFalse() {
        boolean inside = area.contains(new Position(30, 19));
        assertFalse(inside);
    }

    @Test
    void exclude_whenACellIsFree_tellsOnlyTheFreeCells() {
        MockPlayAreaListener listener = new MockPlayAreaListener(new int[]{1, 0});
        pair.exclude(body, listener);
        listener.verify();
    }

    @Test
    void exclude_whenTheBodyFillsTheArea_tellsNoCell() {
        MockPlayAreaListener listener = new MockPlayAreaListener();
        pair.exclude(filling, listener);
        listener.verify();
    }

    @Test
    void report_whenACellIsFree_advancesTheGame() {
        MockGameListener listener = new MockGameListener(GameEvent.ADVANCE);
        pair.report(body, listener);
        listener.verify();
    }

    @Test
    void report_whenTheBodyFillsTheArea_winsTheGame() {
        MockGameListener listener = new MockGameListener(GameEvent.WIN);
        pair.report(filling, listener);
        listener.verify();
    }
}