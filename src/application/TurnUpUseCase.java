package application;

import domain.Direction;
import domain.Snake;

public final class TurnUpUseCase {
    private final Snake snake;

    public TurnUpUseCase(Snake snake) {
        this.snake = snake;
    }

    public void execute() {
        snake.change(Direction.UP);
    }
}