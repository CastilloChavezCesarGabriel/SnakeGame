package domain.integration;

import domain.MockFoodVisitor;
import domain.MockScoreVisitor;
import domain.Food;
import domain.PlayArea;
import domain.Position;
import domain.Snake;
import org.junit.jupiter.api.Test;

class FoodTest {
    private final PlayArea area = new PlayArea(1, 1);

    @Test
    void construction_placesTheFoodInsideTheArea() {
        MockFoodVisitor cell = new MockFoodVisitor(0, 0);
        Food food = new Food(area);
        food.accept(cell);
        cell.verify();
    }

    @Test
    void feed_whenTheHeadReachesIt_feedsTheListener() {
        Food food = new Food(area);
        Snake snake = new Snake(area, food);
        MockScoreVisitor points = new MockScoreVisitor(1);
        food.feed(new Position(0, 0), snake);
        snake.tally(points);
        points.verify();
    }

    @Test
    void feed_whenTheHeadMissesIt_feedsNobody() {
        Food food = new Food(area);
        Snake snake = new Snake(area, food);
        MockScoreVisitor points = new MockScoreVisitor(0);
        food.feed(new Position(1, 0), snake);
        snake.tally(points);
        points.verify();
    }
}