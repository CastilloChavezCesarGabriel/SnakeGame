package domain.unit;

import domain.ExpectingPositionVisitor;
import domain.Position;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class PositionTest {
    private static final int COLUMNS = 30;
    private static final int ROWS = 20;
    private final Position cell = new Position(4, 7);

    @Test
    void translate_shiftsTheCellByTheOffset() {
        ExpectingPositionVisitor shifted = new ExpectingPositionVisitor(new int[]{3, 2});
        Position origin = new Position(2, 3);
        Position destination = origin.translate(1, -1);
        destination.accept(shifted);
        shifted.verify();
    }

    @Test
    void matches_whenBothCoordinatesAreEqual_returnsTrue() {
        boolean same = cell.matches(new Position(4, 7));
        assertTrue(same);
    }

    @Test
    void matches_whenTheColumnDiffers_returnsFalse() {
        boolean same = cell.matches(new Position(5, 7));
        assertFalse(same);
    }

    @Test
    void matches_whenTheRowDiffers_returnsFalse() {
        boolean same = cell.matches(new Position(4, 8));
        assertFalse(same);
    }

    @Test
    void isWithin_whenOnTheFirstCell_returnsTrue() {
        Position corner = new Position(0, 0);
        boolean inside = corner.isWithin(COLUMNS, ROWS);
        assertTrue(inside);
    }

    @Test
    void isWithin_whenOnTheLastCell_returnsTrue() {
        Position corner = new Position(29, 19);
        boolean inside = corner.isWithin(COLUMNS, ROWS);
        assertTrue(inside);
    }

    @Test
    void isWithin_whenLeftOfTheFirstColumn_returnsFalse() {
        Position outside = new Position(-1, 0);
        boolean inside = outside.isWithin(COLUMNS, ROWS);
        assertFalse(inside);
    }

    @Test
    void isWithin_whenAboveTheFirstRow_returnsFalse() {
        Position outside = new Position(0, -1);
        boolean inside = outside.isWithin(COLUMNS, ROWS);
        assertFalse(inside);
    }

    @Test
    void isWithin_whenPastTheLastColumn_returnsFalse() {
        Position outside = new Position(30, 0);
        boolean inside = outside.isWithin(COLUMNS, ROWS);
        assertFalse(inside);
    }

    @Test
    void isWithin_whenPastTheLastRow_returnsFalse() {
        Position outside = new Position(0, 20);
        boolean inside = outside.isWithin(COLUMNS, ROWS);
        assertFalse(inside);
    }
}