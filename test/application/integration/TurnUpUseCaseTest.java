package application.integration;

import application.TurnUpUseCase;
import domain.MockSnakeVisitor;
import domain.Food;
import domain.PlayArea;
import domain.Snake;
import org.junit.jupiter.api.Test;

class TurnUpUseCaseTest {
    @Test
    void execute_turnsTheSnakeUp() {
        PlayArea area = new PlayArea(1, 1);
        Snake snake = new Snake(area, new Food(area));
        MockSnakeVisitor cells = new MockSnakeVisitor(
            new int[]{8, 4}, new int[]{8, 5}, new int[]{7, 5}, new int[]{6, 5});
        TurnUpUseCase turnUp = new TurnUpUseCase(snake);
        turnUp.execute();
        snake.move();
        snake.accept(cells);
        cells.verify();
    }
}