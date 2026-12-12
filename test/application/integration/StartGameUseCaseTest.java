package application.integration;

import application.ClockEvent;
import application.ExpectingGameClock;
import application.StartGameUseCase;
import org.junit.jupiter.api.Test;

class StartGameUseCaseTest {
    @Test
    void execute_startsTheClock() {
        ExpectingGameClock clock = new ExpectingGameClock(ClockEvent.START);
        StartGameUseCase startGame = new StartGameUseCase(clock);
        startGame.execute();
        clock.verify();
    }
}