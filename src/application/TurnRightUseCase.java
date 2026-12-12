package application;

import domain.Direction;
import domain.Snake;

public final class TurnRightUseCase {
    private final Snake snake;

    public TurnRightUseCase(Snake snake) {
        this.snake = snake;
    }

    public void execute() {
        snake.change(Direction.RIGHT);
    }
}