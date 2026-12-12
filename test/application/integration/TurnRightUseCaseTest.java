package application.integration;

import application.TurnRightUseCase;
import domain.Direction;
import domain.ExpectingSnakeVisitor;
import domain.Food;
import domain.PlayArea;
import domain.Snake;
import org.junit.jupiter.api.Test;

class TurnRightUseCaseTest {
    @Test
    void execute_turnsTheSnakeRight() {
        PlayArea area = new PlayArea(1, 1);
        Snake snake = new Snake(area, new Food(area));
        ExpectingSnakeVisitor cells = new ExpectingSnakeVisitor(
            new int[]{9, 4}, new int[]{8, 4}, new int[]{8, 5}, new int[]{7, 5});
        snake.change(Direction.UP);
        snake.move();
        TurnRightUseCase turnRight = new TurnRightUseCase(snake);
        turnRight.execute();
        snake.move();
        snake.accept(cells);
        cells.verify();
    }
}