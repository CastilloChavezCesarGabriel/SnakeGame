package domain.unit;

import domain.GameEvent;
import domain.MockGameListener;
import domain.MockPlayAreaListener;
import domain.PlayArea;
import domain.Position;
import java.util.List;
import org.junit.jupiter.api.Test;

class PlayAreaTest {
    private final PlayArea area = new PlayArea(30, 20);
    private final PlayArea pair = new PlayArea(2, 1);
    private final List<Position> body = List.of(new Position(0, 0));
    private final List<Position> filling = List.of(new Position(0, 0), new Position(1, 0));

    @Test
    void report_whenTheHeadIsOnTheLastCell_advancesTheGame() {
        MockGameListener listener = new MockGameListener(GameEvent.ADVANCE);
        area.report(new Position(29, 19), body, listener);
        listener.verify();
    }

    @Test
    void report_whenTheHeadLeavesTheArea_endsTheGame() {
        MockGameListener listener = new MockGameListener(GameEvent.END);
        area.report(new Position(30, 19), body, listener);
        listener.verify();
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
        pair.report(body.getFirst(), body, listener);
        listener.verify();
    }

    @Test
    void report_whenTheBodyFillsTheArea_winsTheGame() {
        MockGameListener listener = new MockGameListener(GameEvent.WIN);
        pair.report(filling.getFirst(), filling, listener);
        listener.verify();
    }
}