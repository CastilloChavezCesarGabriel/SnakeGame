package application;

import domain.GameListener;
import domain.Snake;

public final class AdvanceGameUseCase implements ClockListener, GameListener {
    private final Snake snake;
    private final GameClock clock;
    private final GameListener screen;

    public AdvanceGameUseCase(Snake snake, GameClock clock, GameListener screen) {
        this.snake = snake;
        this.clock = clock;
        this.screen = screen;
    }

    public void execute() {
        snake.move();
        snake.bite();
        snake.report(this);
    }

    @Override
    public void onTick() {
        execute();
    }

    @Override
    public void onAdvance() {
        screen.onAdvance();
    }

    @Override
    public void onEnd() {
        clock.stop();
        screen.onEnd();
    }

    @Override
    public void onWin() {
        clock.stop();
        screen.onWin();
    }
}