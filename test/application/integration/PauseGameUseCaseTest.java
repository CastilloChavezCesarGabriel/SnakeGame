package application.integration;

import application.ClockEvent;
import application.MockGameClock;
import application.PauseGameUseCase;
import org.junit.jupiter.api.Test;

class PauseGameUseCaseTest {
    @Test
    void execute_stopsTheClock() {
        MockGameClock clock = new MockGameClock(ClockEvent.STOP);
        PauseGameUseCase pauseGame = new PauseGameUseCase(clock);
        pauseGame.execute();
        clock.verify();
    }
}