package infrastructure;

import application.ClockListener;
import application.GameClock;
import javax.swing.Timer;

public final class SwingClock implements GameClock {
    private final Timer timer;

    public SwingClock(int delay) {
        this.timer = new Timer(delay, null);
    }

    public void bind(ClockListener listener) {
        timer.addActionListener(event -> listener.onTick());
    }

    @Override
    public void start() {
        timer.start();
    }

    @Override
    public void stop() {
        timer.stop();
    }
}