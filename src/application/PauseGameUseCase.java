package application;

public final class PauseGameUseCase {
    private final GameClock clock;

    public PauseGameUseCase(GameClock clock) {
        this.clock = clock;
    }

    public void execute() {
        clock.stop();
    }
}