package application;

import domain.Direction;
import domain.Snake;

public final class TurnDownUseCase {
    private final Snake snake;

    public TurnDownUseCase(Snake snake) {
        this.snake = snake;
    }

    public void execute() {
        snake.change(Direction.DOWN);
    }
}