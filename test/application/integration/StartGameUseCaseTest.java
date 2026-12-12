package application.integration;

import application.ClockEvent;
import application.MockGameClock;
import application.StartGameUseCase;
import org.junit.jupiter.api.Test;

class StartGameUseCaseTest {
    @Test
    void execute_startsTheClock() {
        MockGameClock clock = new MockGameClock(ClockEvent.START);
        StartGameUseCase startGame = new StartGameUseCase(clock);
        startGame.execute();
        clock.verify();
    }
}