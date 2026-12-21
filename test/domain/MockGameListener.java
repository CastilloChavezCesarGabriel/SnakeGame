package domain;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.List;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public final class MockGameListener implements GameListener {
    private final Deque<GameEvent> events;

    public MockGameListener(GameEvent... events) {
        this.events = new ArrayDeque<>(List.of(events));
    }

    @Override
    public void onAdvance() {
        expect(GameEvent.ADVANCE);
    }

    @Override
    public void onEnd() {
        expect(GameEvent.END);
    }

    @Override
    public void onWin() {
        expect(GameEvent.WIN);
    }

    public void verify() {
        assertTrue(events.isEmpty(), "An expected game event never arrived");
    }

    private void expect(GameEvent event) {
        assertFalse(events.isEmpty(), "An unexpected game event arrived");
        assertEquals(events.removeFirst(), event);
    }
}