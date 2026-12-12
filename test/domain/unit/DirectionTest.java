package domain.unit;

import domain.Direction;
import domain.ExpectingPositionVisitor;
import domain.Position;
import org.junit.jupiter.api.Test;

class DirectionTest {
    @Test
    void translate_movesOneCellAlongTheHeading() {
        ExpectingPositionVisitor cell = new ExpectingPositionVisitor(new int[]{4, 3});
        Position destination = Direction.UP.translate(new Position(4, 4));
        destination.accept(cell);
        cell.verify();
    }
}
