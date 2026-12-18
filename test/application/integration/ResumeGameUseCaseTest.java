package application.integration;

import application.ClockEvent;
import application.MockGameClock;
import application.ResumeGameUseCase;
import org.junit.jupiter.api.Test;

class ResumeGameUseCaseTest {
    @Test
    void execute_startsTheClock() {
        MockGameClock clock = new MockGameClock(ClockEvent.START);
        ResumeGameUseCase resumeGame = new ResumeGameUseCase(clock);
        resumeGame.execute();
        clock.verify();
    }
}