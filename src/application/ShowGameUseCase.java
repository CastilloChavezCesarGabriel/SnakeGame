package application;

import domain.Food;
import domain.Snake;
import domain.visitor.FoodVisitor;
import domain.visitor.ScoreVisitor;
import domain.visitor.SnakeVisitor;

public final class ShowGameUseCase {
    private final Snake snake;
    private final Food food;

    public ShowGameUseCase(Snake snake, Food food) {
        this.snake = snake;
        this.food = food;
    }

    public void execute(SnakeVisitor snakeVisitor, FoodVisitor foodVisitor, ScoreVisitor scoreVisitor) {
        snake.accept(snakeVisitor);
        food.accept(foodVisitor);
        snake.tally(scoreVisitor);
    }
}