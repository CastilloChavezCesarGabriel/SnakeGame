package model;

import java.util.List;
import model.visitor.FoodVisitor;
import model.visitor.ScoreVisitor;
import model.visitor.SnakeVisitor;
import observer.IGameListener;
import observer.IGameNotifier;

public final class SnakeGame {
    private final Score score;
    private final Snake snake;
    private final Food food;
    private final PlayArea area;
    private final IGameNotifier notifier;

    public SnakeGame(PlayArea area, IGameNotifier notifier) {
        this.score = new Score();
        this.area = area;
        this.notifier = notifier;
        this.snake = new Snake();
        this.food = new Food(area, List.of(snake, score));
    }

    public void update() {
        snake.move();
        snake.bite(food);
        snake.report(area, notifier);
    }

    public void change(Direction newDirection) {
        snake.change(newDirection);
    }

    public void reset() {
        snake.spawn();
        food.relocate();
        score.reset();
    }

    public void register(IGameListener listener) {
        notifier.add(listener);
    }

    public void inspect(SnakeVisitor visitor) {
        snake.accept(visitor);
    }

    public void survey(FoodVisitor visitor) {
        food.accept(visitor);
    }

    public void tally(ScoreVisitor visitor) {
        score.accept(visitor);
    }
}