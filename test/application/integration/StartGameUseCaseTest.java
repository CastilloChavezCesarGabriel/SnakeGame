package application.integration;

import application.ClockEvent;
import application.DummyGameClock;
import application.MockGameClock;
import application.StartGameUseCase;
import domain.MockPositionBuilder;
import domain.MockScoreBuilder;
import domain.Food;
import domain.PlayArea;
import domain.Position;
import domain.Snake;
import java.util.List;
import org.junit.jupiter.api.Test;

class StartGameUseCaseTest {
    private final PlayArea area = new PlayArea(1, 1);
    private final Food food = new Food(area);

    @Test
    void execute_startsTheClock() {
        MockGameClock clock = new MockGameClock(ClockEvent.START);
        StartGameUseCase startGame = new StartGameUseCase(new Snake(area, food), clock);
        startGame.execute();
        clock.verify();
    }

    @Test
    void execute_respawnsTheSnake() {
        Snake snake = new Snake(area, food);
        MockPositionBuilder cells = new MockPositionBuilder(
            new int[]{8, 5}, new int[]{7, 5}, new int[]{6, 5}, new int[]{5, 5});
        StartGameUseCase startGame = new StartGameUseCase(snake, new DummyGameClock());
        snake.move();
        startGame.execute();
        snake.exportSegment(cells);
        cells.verify();
    }

    @Test
    void execute_clearsTheScore() {
        Snake snake = new Snake(area, food);
        MockScoreBuilder points = new MockScoreBuilder(0);
        StartGameUseCase startGame = new StartGameUseCase(snake, new DummyGameClock());
        snake.onEat();
        startGame.execute();
        snake.exportScore(points);
        points.verify();
    }

    @Test
    void execute_whenNoFoodIsLeft_placesTheFoodAgain() {
        Snake snake = new Snake(area, food);
        MockPositionBuilder cell = new MockPositionBuilder(new int[]{0, 0});
        StartGameUseCase startGame = new StartGameUseCase(snake, new DummyGameClock());
        List<Position> body = List.of(new Position(0, 0));
        food.relocate(body);
        startGame.execute();
        food.export(cell);
        cell.verify();
    }
}