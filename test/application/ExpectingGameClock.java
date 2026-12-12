package application;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.List;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public final class ExpectingGameClock implements GameClock {
    private final Deque<ClockEvent> events;

    public ExpectingGameClock(ClockEvent... events) {
        this.events = new ArrayDeque<>(List.of(events));
    }

    @Override
    public void start() {
        expect(ClockEvent.START);
    }

    @Override
    public void stop() {
        expect(ClockEvent.STOP);
    }

    public void verify() {
        assertTrue(events.isEmpty(), "An expected clock event never arrived");
    }

    private void expect(ClockEvent event) {
        assertFalse(events.isEmpty(), "An unexpected clock event arrived");
        assertEquals(events.removeFirst(), event);
    }
}