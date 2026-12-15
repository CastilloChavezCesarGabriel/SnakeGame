package application.integration;

import application.ShowGameUseCase;
import domain.MockPositionBuilder;
import domain.MockScoreBuilder;
import domain.Food;
import domain.PlayArea;
import domain.Snake;
import org.junit.jupiter.api.Test;

class ShowGameUseCaseTest {
    @Test
    void execute_handsTheGameToEveryBuilder() {
        PlayArea area = new PlayArea(1, 1);
        Food food = new Food(area);
        MockPositionBuilder snakeCell = new MockPositionBuilder(
            new int[]{8, 5}, new int[]{7, 5}, new int[]{6, 5}, new int[]{5, 5});
        MockPositionBuilder foodCell = new MockPositionBuilder(new int[]{0, 0});
        MockScoreBuilder score = new MockScoreBuilder(0);
        ShowGameUseCase showGame = new ShowGameUseCase(new Snake(area, food), food);
        showGame.execute(snakeCell, foodCell, score);
        snakeCell.verify();
        foodCell.verify();
        score.verify();
    }
}