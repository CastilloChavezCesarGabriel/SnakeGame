package domain.unit;

import domain.ExpectingPositionVisitor;
import domain.PlayArea;
import domain.Position;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class PlayAreaTest {
    private final PlayArea area = new PlayArea(30, 20);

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
    void pick_inAOneCellArea_returnsThatCell() {
        ExpectingPositionVisitor cell = new ExpectingPositionVisitor(new int[]{0, 0});
        PlayArea single = new PlayArea(1, 1);
        Position picked = single.pick();
        picked.accept(cell);
        cell.verify();
    }
}