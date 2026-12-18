package application;

public final class ResumeGameUseCase {
    private final GameClock clock;

    public ResumeGameUseCase(GameClock clock) {
        this.clock = clock;
    }

    public void execute() {
        clock.start();
    }
}