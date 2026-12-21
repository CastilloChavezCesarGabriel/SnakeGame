package application.integration;

import application.AdvanceGameUseCase;
import application.ClockEvent;
import application.DummyGameClock;
import application.MockGameClock;
import domain.Direction;
import domain.DummyGameListener;
import domain.MockGameListener;
import domain.MockPositionBuilder;
import domain.MockScoreBuilder;
import domain.Food;
import domain.GameEvent;
import domain.PlayArea;
import domain.Snake;
import org.junit.jupiter.api.Test;

class AdvanceGameUseCaseTest {
    private final PlayArea field = new PlayArea(30, 20);
    private final PlayArea corner = new PlayArea(9, 6);
    private final PlayArea cell = new PlayArea(1, 1);

    @Test
    void execute_whenTheSnakeMovesFreely_tellsTheScreenItAdvanced() {
        MockGameListener screen = new MockGameListener(GameEvent.ADVANCE);
        Snake snake = new Snake(field, new Food(field));
        AdvanceGameUseCase advanceGame = new AdvanceGameUseCase(snake, new DummyGameClock(), screen);
        advanceGame.execute();
        screen.verify();
    }

    @Test
    void execute_whenTheSnakeLeavesTheArea_stopsTheClock() {
        MockGameClock clock = new MockGameClock(ClockEvent.STOP);
        Snake snake = new Snake(corner, new Food(corner));
        AdvanceGameUseCase advanceGame = new AdvanceGameUseCase(snake, clock, new DummyGameListener());
        advanceGame.execute();
        clock.verify();
    }

    @Test
    void execute_whenTheSnakeLeavesTheArea_tellsTheScreenItEnded() {
        MockGameListener screen = new MockGameListener(GameEvent.END);
        Snake snake = new Snake(corner, new Food(corner));
        AdvanceGameUseCase advanceGame = new AdvanceGameUseCase(snake, new DummyGameClock(), screen);
        advanceGame.execute();
        screen.verify();
    }

    @Test
    void execute_whenTheHeadReachesTheFood_scoresAPoint() {
        Snake snake = new Snake(cell, new Food(cell));
        AdvanceGameUseCase advanceGame = new AdvanceGameUseCase(snake, new DummyGameClock(), new DummyGameListener());
        MockScoreBuilder points = new MockScoreBuilder(1);
        steer(snake, advanceGame, Direction.UP, 5);
        steer(snake, advanceGame, Direction.LEFT, 8);
        snake.exportScore(points);
        points.verify();
    }

    @Test
    void execute_afterEating_growsTheSnake() {
        Snake snake = new Snake(cell, new Food(cell));
        AdvanceGameUseCase advanceGame = new AdvanceGameUseCase(snake, new DummyGameClock(), new DummyGameListener());
        MockPositionBuilder cells = new MockPositionBuilder(
            new int[]{-1, 0}, new int[]{0, 0}, new int[]{1, 0}, new int[]{2, 0}, new int[]{3, 0});
        steer(snake, advanceGame, Direction.UP, 5);
        steer(snake, advanceGame, Direction.LEFT, 9);
        snake.exportSegment(cells);
        cells.verify();
    }

    @Test
    void execute_whenTheSnakeFillsTheArea_tellsTheScreenItWon() {
        MockGameListener screen = new MockGameListener(GameEvent.WIN);
        Snake snake = new Snake(cell, new Food(cell));
        AdvanceGameUseCase approach = new AdvanceGameUseCase(snake, new DummyGameClock(), new DummyGameListener());
        AdvanceGameUseCase advanceGame = new AdvanceGameUseCase(snake, new DummyGameClock(), screen);
        steer(snake, approach, Direction.UP, 5);
        steer(snake, approach, Direction.LEFT, 7);
        advanceGame.execute();
        screen.verify();
    }

    @Test
    void execute_whenTheSnakeFillsTheArea_stopsTheClock() {
        MockGameClock clock = new MockGameClock(ClockEvent.STOP);
        Snake snake = new Snake(cell, new Food(cell));
        AdvanceGameUseCase approach = new AdvanceGameUseCase(snake, new DummyGameClock(), new DummyGameListener());
        AdvanceGameUseCase advanceGame = new AdvanceGameUseCase(snake, clock, new DummyGameListener());
        steer(snake, approach, Direction.UP, 5);
        steer(snake, approach, Direction.LEFT, 7);
        advanceGame.execute();
        clock.verify();
    }

    @Test
    void execute_whenTheSnakeFillsTheArea_leavesNoFoodOnTheField() {
        Food food = new Food(cell);
        Snake snake = new Snake(cell, food);
        AdvanceGameUseCase advanceGame = new AdvanceGameUseCase(snake, new DummyGameClock(), new DummyGameListener());
        MockPositionBuilder foodCell = new MockPositionBuilder();
        steer(snake, advanceGame, Direction.UP, 5);
        steer(snake, advanceGame, Direction.LEFT, 8);
        food.export(foodCell);
        foodCell.verify();
    }

    @Test
    void onTick_advancesTheGame() {
        MockGameListener screen = new MockGameListener(GameEvent.ADVANCE);
        Snake snake = new Snake(field, new Food(field));
        AdvanceGameUseCase advanceGame = new AdvanceGameUseCase(snake, new DummyGameClock(), screen);
        advanceGame.onTick();
        screen.verify();
    }

    private void steer(Snake snake, AdvanceGameUseCase advanceGame, Direction direction, int steps) {
        snake.change(direction);
        for (int step = 0; step < steps; step++) {
            advanceGame.execute();
        }
    }
}