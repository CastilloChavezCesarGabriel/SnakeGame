package domain.unit;

import domain.Direction;
import domain.MockPositionBuilder;
import domain.Position;
import org.junit.jupiter.api.Test;

class DirectionTest {
    @Test
    void translate_movesOneCellAlongTheHeading() {
        MockPositionBuilder cell = new MockPositionBuilder(new int[]{4, 3});
        Position destination = Direction.UP.translate(new Position(4, 4));
        destination.export(cell);
        cell.verify();
    }
}
