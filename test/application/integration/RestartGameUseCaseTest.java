package application.integration;

import application.ClockEvent;
import application.DummyGameClock;
import application.MockGameClock;
import application.RestartGameUseCase;
import domain.MockPositionBuilder;
import domain.MockScoreBuilder;
import domain.Food;
import domain.PlayArea;
import domain.Snake;
import org.junit.jupiter.api.Test;

class RestartGameUseCaseTest {
    private final PlayArea area = new PlayArea(1, 1);
    private final Food food = new Food(area);

    @Test
    void execute_startsTheClock() {
        MockGameClock clock = new MockGameClock(ClockEvent.START);
        RestartGameUseCase restartGame = new RestartGameUseCase(new Snake(area, food), food, clock);
        restartGame.execute();
        clock.verify();
    }

    @Test
    void execute_respawnsTheSnake() {
        Snake snake = new Snake(area, food);
        MockPositionBuilder cells = new MockPositionBuilder(
            new int[]{8, 5}, new int[]{7, 5}, new int[]{6, 5}, new int[]{5, 5});
        RestartGameUseCase restartGame = new RestartGameUseCase(snake, food, new DummyGameClock());
        snake.move();
        restartGame.execute();
        snake.exportSegment(cells);
        cells.verify();
    }

    @Test
    void execute_clearsTheScore() {
        Snake snake = new Snake(area, food);
        MockScoreBuilder points = new MockScoreBuilder(0);
        RestartGameUseCase restartGame = new RestartGameUseCase(snake, food, new DummyGameClock());
        snake.onEat();
        restartGame.execute();
        snake.exportScore(points);
        points.verify();
    }
}