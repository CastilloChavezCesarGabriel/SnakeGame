package application.integration;

import application.ShowGameUseCase;
import domain.MockFoodVisitor;
import domain.MockScoreVisitor;
import domain.MockSnakeVisitor;
import domain.Food;
import domain.PlayArea;
import domain.Snake;
import org.junit.jupiter.api.Test;

class ShowGameUseCaseTest {
    @Test
    void execute_handsTheGameToEveryVisitor() {
        PlayArea area = new PlayArea(1, 1);
        Food food = new Food(area);
        MockSnakeVisitor snake = new MockSnakeVisitor(
            new int[]{8, 5}, new int[]{7, 5}, new int[]{6, 5}, new int[]{5, 5});
        MockFoodVisitor cell = new MockFoodVisitor(0, 0);
        MockScoreVisitor score = new MockScoreVisitor(0);
        ShowGameUseCase showGame = new ShowGameUseCase(new Snake(area, food), food);
        showGame.execute(snake, cell, score);
        snake.verify();
        cell.verify();
        score.verify();
    }
}