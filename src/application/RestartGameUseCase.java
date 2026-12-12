package application;

import domain.Food;
import domain.Snake;

public final class RestartGameUseCase {
    private final Snake snake;
    private final Food food;
    private final GameClock clock;

    public RestartGameUseCase(Snake snake, Food food, GameClock clock) {
        this.snake = snake;
        this.food = food;
        this.clock = clock;
    }

    public void execute() {
        snake.spawn();
        food.relocate();
        clock.start();
    }
}