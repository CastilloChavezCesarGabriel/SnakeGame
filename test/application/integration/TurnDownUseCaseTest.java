package application.integration;

import application.TurnDownUseCase;
import domain.MockPositionBuilder;
import domain.Food;
import domain.PlayArea;
import domain.Snake;
import org.junit.jupiter.api.Test;

class TurnDownUseCaseTest {
    @Test
    void execute_turnsTheSnakeDown() {
        PlayArea area = new PlayArea(1, 1);
        Snake snake = new Snake(area, new Food(area));
        MockPositionBuilder cells = new MockPositionBuilder(
            new int[]{8, 6}, new int[]{8, 5}, new int[]{7, 5}, new int[]{6, 5});
        TurnDownUseCase turnDown = new TurnDownUseCase(snake);
        turnDown.execute();
        snake.move();
        snake.exportSegment(cells);
        cells.verify();
    }
}