package domain.integration;

import domain.Direction;
import domain.ExpectingGameListener;
import domain.ExpectingScoreVisitor;
import domain.ExpectingSnakeVisitor;
import domain.Food;
import domain.GameEvent;
import domain.PlayArea;
import domain.Snake;
import org.junit.jupiter.api.Test;

class SnakeTest {
    private final PlayArea area = new PlayArea(30, 20);

    @Test
    void construction_laysTheSnakeAlongTheStartingRow() {
        ExpectingSnakeVisitor cells = new ExpectingSnakeVisitor(
            new int[]{8, 5}, new int[]{7, 5}, new int[]{6, 5}, new int[]{5, 5});
        Snake snake = createSnake(area);
        snake.accept(cells);
        cells.verify();
    }

    @Test
    void move_advancesTheHeadAndDropsTheTail() {
        Snake snake = createSnake(area);
        ExpectingSnakeVisitor cells = new ExpectingSnakeVisitor(
            new int[]{9, 5}, new int[]{8, 5}, new int[]{7, 5}, new int[]{6, 5});
        snake.move();
        snake.accept(cells);
        cells.verify();
    }

    @Test
    void change_whenTheRequestIsPerpendicular_turnsOnTheNextMove() {
        Snake snake = createSnake(area);
        ExpectingSnakeVisitor cells = new ExpectingSnakeVisitor(
            new int[]{8, 6}, new int[]{8, 5}, new int[]{7, 5}, new int[]{6, 5});
        snake.change(Direction.DOWN);
        snake.move();
        snake.accept(cells);
        cells.verify();
    }

    @Test
    void change_whenTheRequestIsOpposite_keepsTheHeading() {
        Snake snake = createSnake(area);
        ExpectingSnakeVisitor cells = new ExpectingSnakeVisitor(
            new int[]{9, 5}, new int[]{8, 5}, new int[]{7, 5}, new int[]{6, 5});
        snake.change(Direction.LEFT);
        snake.move();
        snake.accept(cells);
        cells.verify();
    }

    @Test
    void change_whenTwoTurnsArriveBeforeAMove_neverReversesOntoTheNeck() {
        Snake snake = createSnake(area);
        ExpectingGameListener listener = new ExpectingGameListener(GameEvent.ADVANCE);
        snake.change(Direction.UP);
        snake.change(Direction.LEFT);
        snake.move();
        snake.report(listener);
        listener.verify();
    }

    @Test
    void onEat_growsTheSnakeOnTheNextMove() {
        Snake snake = createSnake(area);
        ExpectingSnakeVisitor cells = new ExpectingSnakeVisitor(
            new int[]{9, 5}, new int[]{8, 5}, new int[]{7, 5}, new int[]{6, 5}, new int[]{5, 5});
        snake.onEat();
        snake.move();
        snake.accept(cells);
        cells.verify();
    }

    @Test
    void onEat_scoresAPoint() {
        Snake snake = createSnake(area);
        ExpectingScoreVisitor points = new ExpectingScoreVisitor(1);
        snake.onEat();
        snake.tally(points);
        points.verify();
    }

    @Test
    void move_afterGrowing_keepsTheNewLength() {
        Snake snake = createSnake(area);
        ExpectingSnakeVisitor cells = new ExpectingSnakeVisitor(
            new int[]{10, 5}, new int[]{9, 5}, new int[]{8, 5}, new int[]{7, 5}, new int[]{6, 5});
        snake.onEat();
        snake.move();
        snake.move();
        snake.accept(cells);
        cells.verify();
    }

    @Test
    void spawn_restoresTheStartingBodyAndHeading() {
        Snake snake = createSnake(area);
        ExpectingSnakeVisitor cells = new ExpectingSnakeVisitor(
            new int[]{9, 5}, new int[]{8, 5}, new int[]{7, 5}, new int[]{6, 5});
        snake.onEat();
        snake.change(Direction.UP);
        snake.move();
        snake.spawn();
        snake.move();
        snake.accept(cells);
        cells.verify();
    }

    @Test
    void spawn_clearsTheScore() {
        Snake snake = createSnake(area);
        ExpectingScoreVisitor points = new ExpectingScoreVisitor(0);
        snake.onEat();
        snake.spawn();
        snake.tally(points);
        points.verify();
    }

    @Test
    void bite_whenTheHeadReachesTheFood_feedsTheSnake() {
        Snake snake = createSnake(new PlayArea(1, 1));
        ExpectingScoreVisitor points = new ExpectingScoreVisitor(1);
        steer(snake, Direction.UP, 5);
        steer(snake, Direction.LEFT, 8);
        snake.bite();
        snake.tally(points);
        points.verify();
    }

    @Test
    void report_whenTheHeadIsInsideAndClear_advancesTheGame() {
        Snake snake = createSnake(area);
        ExpectingGameListener listener = new ExpectingGameListener(GameEvent.ADVANCE);
        snake.move();
        snake.report(listener);
        listener.verify();
    }

    @Test
    void report_whenTheHeadLeavesTheArea_endsTheGame() {
        Snake snake = createSnake(new PlayArea(9, 6));
        ExpectingGameListener listener = new ExpectingGameListener(GameEvent.END);
        snake.move();
        snake.report(listener);
        listener.verify();
    }

    @Test
    void report_whenTheHeadHitsTheBody_endsTheGame() {
        Snake snake = createSnake(area);
        ExpectingGameListener listener = new ExpectingGameListener(GameEvent.END);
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

    private void steer(Snake snake, Direction direction, int steps) {
        snake.change(direction);
        for (int step = 0; step < steps; step++) {
            snake.move();
        }
    }
}