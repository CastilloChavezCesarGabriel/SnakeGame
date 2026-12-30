package domain.integration;

import domain.MockPositionBuilder;
import domain.MockScoreBuilder;
import domain.Food;
import domain.PlayArea;
import domain.Position;
import domain.Snake;
import java.util.List;
import org.junit.jupiter.api.Test;

class FoodTest {
    private final PlayArea area = new PlayArea(1, 1);

    @Test
    void construction_placesTheFoodInsideTheArea() {
        MockPositionBuilder cell = new MockPositionBuilder(new int[]{0, 0});
        Food food = new Food(area);
        food.export(cell);
        cell.verify();
    }

    @Test
    void feed_whenTheHeadReachesIt_feedsTheListener() {
        Food food = new Food(area);
        Snake snake = new Snake(area, food);
        MockScoreBuilder points = new MockScoreBuilder(1);
        food.feed(new Position(0, 0), snake);
        snake.exportScore(points);
        points.verify();
    }

    @Test
    void feed_whenTheHeadMissesIt_feedsNobody() {
        Food food = new Food(area);
        Snake snake = new Snake(area, food);
        MockScoreBuilder points = new MockScoreBuilder(0);
        food.feed(new Position(1, 0), snake);
        snake.exportScore(points);
        points.verify();
    }

    @Test
    void feed_whenACellIsLeftAfterTheMeal_placesTheFoodAgain() {
        Food food = new Food(area);
        Snake snake = new Snake(area, food);
        MockPositionBuilder cell = new MockPositionBuilder(new int[]{0, 0});
        food.feed(new Position(0, 0), snake);
        food.export(cell);
        cell.verify();
    }

    @Test
    void relocate_whenACellIsFree_movesTheFoodThere() {
        PlayArea pair = new PlayArea(2, 1);
        MockPositionBuilder cell = new MockPositionBuilder(new int[]{1, 0});
        Food food = new Food(pair);
        List<Position> body = List.of(new Position(0, 0));
        food.relocate(body);
        food.export(cell);
        cell.verify();
    }

    @Test
    void relocate_whenNoCellIsFree_leavesNoFoodOnTheField() {
        MockPositionBuilder cell = new MockPositionBuilder();
        Food food = new Food(area);
        List<Position> body = List.of(new Position(0, 0));
        food.relocate(body);
        food.export(cell);
        cell.verify();
    }
}