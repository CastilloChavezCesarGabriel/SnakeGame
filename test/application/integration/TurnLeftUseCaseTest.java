package application.integration;

import application.TurnLeftUseCase;
import domain.Direction;
import domain.MockPositionBuilder;
import domain.Food;
import domain.PlayArea;
import domain.Snake;
import org.junit.jupiter.api.Test;

class TurnLeftUseCaseTest {
    @Test
    void execute_turnsTheSnakeLeft() {
        PlayArea area = new PlayArea(1, 1);
        Snake snake = new Snake(area, new Food(area));
        MockPositionBuilder cells = new MockPositionBuilder(
            new int[]{7, 4}, new int[]{8, 4}, new int[]{8, 5}, new int[]{7, 5});
        snake.change(Direction.UP);
        snake.move();
        TurnLeftUseCase turnLeft = new TurnLeftUseCase(snake);
        turnLeft.execute();
        snake.move();
        snake.exportSegment(cells);
        cells.verify();
    }
}