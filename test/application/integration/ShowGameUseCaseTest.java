package application.integration;

import application.ShowGameUseCase;
import domain.ExpectingFoodVisitor;
import domain.ExpectingScoreVisitor;
import domain.ExpectingSnakeVisitor;
import domain.Food;
import domain.PlayArea;
import domain.Snake;
import org.junit.jupiter.api.Test;

class ShowGameUseCaseTest {
    @Test
    void execute_handsTheGameToEveryVisitor() {
        PlayArea area = new PlayArea(1, 1);
        Food food = new Food(area);
        ExpectingSnakeVisitor snake = new ExpectingSnakeVisitor(
            new int[]{8, 5}, new int[]{7, 5}, new int[]{6, 5}, new int[]{5, 5});
        ExpectingFoodVisitor cell = new ExpectingFoodVisitor(0, 0);
        ExpectingScoreVisitor score = new ExpectingScoreVisitor(0);
        ShowGameUseCase showGame = new ShowGameUseCase(new Snake(area, food), food);
        showGame.execute(snake, cell, score);
        snake.verify();
        cell.verify();
        score.verify();
    }
}