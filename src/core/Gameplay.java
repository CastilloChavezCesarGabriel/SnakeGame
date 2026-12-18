package core;

import application.AdvanceGameUseCase;
import application.PauseGameUseCase;
import application.ResumeGameUseCase;
import application.ShowGameUseCase;
import application.StartGameUseCase;
import application.TurnDownUseCase;
import application.TurnLeftUseCase;
import application.TurnRightUseCase;
import application.TurnUpUseCase;
import domain.Food;
import domain.GameListener;
import domain.PlayArea;
import domain.Snake;
import infrastructure.SwingClock;

public final class Gameplay {
    private final Food food;
    private final Snake snake;
    private final SwingClock clock;

    public Gameplay(int columns, int rows, int tickDelay) {
        PlayArea area = new PlayArea(columns, rows);
        this.food = new Food(area);
        this.snake = new Snake(area, food);
        this.clock = new SwingClock(tickDelay);
    }

    public void announce(GameListener screen) {
        clock.bind(new AdvanceGameUseCase(snake, clock, screen));
    }

    public StartGameUseCase createStartGameUseCase() {
        return new StartGameUseCase(snake, food, clock);
    }

    public PauseGameUseCase createPauseGameUseCase() {
        return new PauseGameUseCase(clock);
    }

    public ResumeGameUseCase createResumeGameUseCase() {
        return new ResumeGameUseCase(clock);
    }

    public ShowGameUseCase createShowGameUseCase() {
        return new ShowGameUseCase(snake, food);
    }

    public TurnUpUseCase createTurnUpUseCase() {
        return new TurnUpUseCase(snake);
    }

    public TurnDownUseCase createTurnDownUseCase() {
        return new TurnDownUseCase(snake);
    }

    public TurnLeftUseCase createTurnLeftUseCase() {
        return new TurnLeftUseCase(snake);
    }

    public TurnRightUseCase createTurnRightUseCase() {
        return new TurnRightUseCase(snake);
    }
}