package application;

import domain.Direction;
import domain.Snake;

public final class TurnLeftUseCase {
    private final Snake snake;

    public TurnLeftUseCase(Snake snake) {
        this.snake = snake;
    }

    public void execute() {
        snake.change(Direction.LEFT);
    }
}