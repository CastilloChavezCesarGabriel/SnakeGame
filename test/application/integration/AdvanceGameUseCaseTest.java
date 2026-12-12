package application.integration;

import application.AdvanceGameUseCase;
import application.ClockEvent;
import application.DummyGameClock;
import application.ExpectingGameClock;
import domain.Direction;
import domain.DummyGameListener;
import domain.ExpectingGameListener;
import domain.ExpectingScoreVisitor;
import domain.ExpectingSnakeVisitor;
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
        ExpectingGameListener screen = new ExpectingGameListener(GameEvent.ADVANCE);
        Snake snake = new Snake(field, new Food(field));
        AdvanceGameUseCase advanceGame = new AdvanceGameUseCase(snake, new DummyGameClock(), screen);
        advanceGame.execute();
        screen.verify();
    }

    @Test
    void execute_whenTheSnakeLeavesTheArea_stopsTheClock() {
        ExpectingGameClock clock = new ExpectingGameClock(ClockEvent.STOP);
        Snake snake = new Snake(corner, new Food(corner));
        AdvanceGameUseCase advanceGame = new AdvanceGameUseCase(snake, clock, new DummyGameListener());
        advanceGame.execute();
        clock.verify();
    }

    @Test
    void execute_whenTheSnakeLeavesTheArea_tellsTheScreenItEnded() {
        ExpectingGameListener screen = new ExpectingGameListener(GameEvent.END);
        Snake snake = new Snake(corner, new Food(corner));
        AdvanceGameUseCase advanceGame = new AdvanceGameUseCase(snake, new DummyGameClock(), screen);
        advanceGame.execute();
        screen.verify();
    }

    @Test
    void execute_whenTheHeadReachesTheFood_scoresAPoint() {
        Snake snake = new Snake(cell, new Food(cell));
        AdvanceGameUseCase advanceGame = new AdvanceGameUseCase(snake, new DummyGameClock(), new DummyGameListener());
        ExpectingScoreVisitor points = new ExpectingScoreVisitor(1);
        steer(snake, advanceGame, Direction.UP, 5);
        steer(snake, advanceGame, Direction.LEFT, 8);
        snake.tally(points);
        points.verify();
    }

    @Test
    void execute_afterEating_growsTheSnake() {
        Snake snake = new Snake(cell, new Food(cell));
        AdvanceGameUseCase advanceGame = new AdvanceGameUseCase(snake, new DummyGameClock(), new DummyGameListener());
        ExpectingSnakeVisitor cells = new ExpectingSnakeVisitor(
            new int[]{-1, 0}, new int[]{0, 0}, new int[]{1, 0}, new int[]{2, 0}, new int[]{3, 0});
        steer(snake, advanceGame, Direction.UP, 5);
        steer(snake, advanceGame, Direction.LEFT, 9);
        snake.accept(cells);
        cells.verify();
    }

    @Test
    void onTick_advancesTheGame() {
        ExpectingGameListener screen = new ExpectingGameListener(GameEvent.ADVANCE);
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