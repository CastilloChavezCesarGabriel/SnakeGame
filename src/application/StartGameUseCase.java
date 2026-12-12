package application;

public final class StartGameUseCase {
    private final GameClock clock;

    public StartGameUseCase(GameClock clock) {
        this.clock = clock;
    }

    public void execute() {
        clock.start();
    }
}