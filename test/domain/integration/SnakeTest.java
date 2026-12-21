package domain.integration;

import domain.Direction;
import domain.MockFoodListener;
import domain.MockGameListener;
import domain.MockPositionBuilder;
import domain.MockScoreBuilder;
import domain.Food;
import domain.GameEvent;
import domain.PlayArea;
import domain.Position;
import domain.Snake;
import java.util.List;
import org.junit.jupiter.api.Test;

class SnakeTest {
    private static final int ROUNDS = 300;
    private final PlayArea area = new PlayArea(30, 20);

    @Test
    void construction_laysTheSnakeAlongTheStartingRow() {
        MockPositionBuilder cells = new MockPositionBuilder(
            new int[]{8, 5}, new int[]{7, 5}, new int[]{6, 5}, new int[]{5, 5});
        Snake snake = createSnake(area);
        snake.exportSegment(cells);
        cells.verify();
    }

    @Test
    void move_advancesTheHeadAndDropsTheTail() {
        Snake snake = createSnake(area);
        MockPositionBuilder cells = new MockPositionBuilder(
            new int[]{9, 5}, new int[]{8, 5}, new int[]{7, 5}, new int[]{6, 5});
        snake.move();
        snake.exportSegment(cells);
        cells.verify();
    }

    @Test
    void change_whenTheRequestIsPerpendicular_turnsOnTheNextMove() {
        Snake snake = createSnake(area);
        MockPositionBuilder cells = new MockPositionBuilder(
            new int[]{8, 6}, new int[]{8, 5}, new int[]{7, 5}, new int[]{6, 5});
        snake.change(Direction.DOWN);
        snake.move();
        snake.exportSegment(cells);
        cells.verify();
    }

    @Test
    void change_whenTheRequestIsOpposite_keepsTheHeading() {
        Snake snake = createSnake(area);
        MockPositionBuilder cells = new MockPositionBuilder(
            new int[]{9, 5}, new int[]{8, 5}, new int[]{7, 5}, new int[]{6, 5});
        snake.change(Direction.LEFT);
        snake.move();
        snake.exportSegment(cells);
        cells.verify();
    }

    @Test
    void change_whenTwoTurnsArriveBeforeAMove_neverReversesOntoTheNeck() {
        Snake snake = createSnake(area);
        MockGameListener listener = new MockGameListener(GameEvent.ADVANCE);
        snake.change(Direction.UP);
        snake.change(Direction.LEFT);
        snake.move();
        snake.report(listener);
        listener.verify();
    }

    @Test
    void onEat_growsTheSnakeOnTheNextMove() {
        Snake snake = createSnake(area);
        MockPositionBuilder cells = new MockPositionBuilder(
            new int[]{9, 5}, new int[]{8, 5}, new int[]{7, 5}, new int[]{6, 5}, new int[]{5, 5});
        snake.onEat();
        snake.move();
        snake.exportSegment(cells);
        cells.verify();
    }

    @Test
    void onEat_scoresAPoint() {
        Snake snake = createSnake(area);
        MockScoreBuilder points = new MockScoreBuilder(1);
        snake.onEat();
        snake.exportScore(points);
        points.verify();
    }

    @Test
    void move_afterGrowing_keepsTheNewLength() {
        Snake snake = createSnake(area);
        MockPositionBuilder cells = new MockPositionBuilder(
            new int[]{10, 5}, new int[]{9, 5}, new int[]{8, 5}, new int[]{7, 5}, new int[]{6, 5});
        snake.onEat();
        snake.move();
        snake.move();
        snake.exportSegment(cells);
        cells.verify();
    }

    @Test
    void spawn_restoresTheStartingBodyAndHeading() {
        Snake snake = createSnake(area);
        MockPositionBuilder cells = new MockPositionBuilder(
            new int[]{9, 5}, new int[]{8, 5}, new int[]{7, 5}, new int[]{6, 5});
        snake.onEat();
        snake.change(Direction.UP);
        snake.move();
        snake.spawn();
        snake.move();
        snake.exportSegment(cells);
        cells.verify();
    }

    @Test
    void spawn_clearsTheScore() {
        Snake snake = createSnake(area);
        MockScoreBuilder points = new MockScoreBuilder(0);
        snake.onEat();
        snake.spawn();
        snake.exportScore(points);
        points.verify();
    }

    @Test
    void spawn_placesTheFoodOffTheBody() {
        PlayArea corner = new PlayArea(9, 6);
        Food food = new Food(corner);
        Snake snake = new Snake(corner, food);
        List<Position> body = List.of(
                new Position(8, 5),
                new Position(7, 5),
                new Position(6, 5),
                new Position(5, 5));
        for (int round = 0; round < ROUNDS; round++) {
            snake.spawn();
            feed(food, body);
        }
    }

    @Test
    void bite_whenTheHeadReachesTheFood_feedsTheSnake() {
        Snake snake = createSnake(new PlayArea(1, 1));
        MockScoreBuilder points = new MockScoreBuilder(1);
        steer(snake, Direction.UP, 5);
        steer(snake, Direction.LEFT, 8);
        snake.bite();
        snake.exportScore(points);
        points.verify();
    }

    @Test
    void report_whenTheHeadIsInsideAndClear_advancesTheGame() {
        Snake snake = createSnake(area);
        MockGameListener listener = new MockGameListener(GameEvent.ADVANCE);
        snake.move();
        snake.report(listener);
        listener.verify();
    }

    @Test
    void report_whenTheHeadLeavesTheArea_endsTheGame() {
        Snake snake = createSnake(new PlayArea(9, 6));
        MockGameListener listener = new MockGameListener(GameEvent.END);
        snake.move();
        snake.report(listener);
        listener.verify();
    }

    @Test
    void report_whenTheHeadHitsTheBody_endsTheGame() {
        Snake snake = createSnake(area);
        MockGameListener listener = new MockGameListener(GameEvent.END);
        snake.onEat();
        snake.move();
        steer(snake, Direction.DOWN, 1);
        steer(snake, Direction.LEFT, 1);
        steer(snake, Direction.UP, 1);
        snake.report(listener);
        listener.verify();
    }

    private Snake createSnake(PlayArea area) {
        return new Snake(area, new Food(area));
    }

    private void feed(Food food, List<Position> body) {
        for (Position segment : body) {
            food.feed(segment, new MockFoodListener());
        }
    }

    private void steer(Snake snake, Direction direction, int steps) {
        snake.change(direction);
        for (int step = 0; step < steps; step++) {
            snake.move();
        }
    }
}