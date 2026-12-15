package application;

import domain.Food;
import domain.Snake;
import domain.PositionBuilder;
import domain.ScoreBuilder;

public final class ShowGameUseCase {
    private final Snake snake;
    private final Food food;

    public ShowGameUseCase(Snake snake, Food food) {
        this.snake = snake;
        this.food = food;
    }

    public void execute(PositionBuilder snakeCell, PositionBuilder foodCell, ScoreBuilder score) {
        snake.exportSegment(snakeCell);
        food.export(foodCell);
        snake.exportScore(score);
    }
}