package application;

import domain.Snake;

public final class StartGameUseCase {
    private final Snake snake;
    private final GameClock clock;

    public StartGameUseCase(Snake snake, GameClock clock) {
        this.snake = snake;
        this.clock = clock;
    }

    public void execute() {
        snake.spawn();
        clock.start();
    }
}