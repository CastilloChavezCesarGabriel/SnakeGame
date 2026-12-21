package presentation.victory;

import java.awt.Component;

public final class SwingTimeline {
    private static final int FRAME_DELAY = 15;
    private static final double NANOS_PER_MILLI = 1_000_000;
    private final double duration;
    private final long start;

    public SwingTimeline(double duration) {
        this.duration = duration;
        this.start = System.nanoTime();
    }

    public double measure() {
        return (System.nanoTime() - start) / NANOS_PER_MILLI;
    }

    public double normalize(double elapsedTime) {
        return Math.min(1, elapsedTime / duration);
    }

    public double remain(double elapsedTime) {
        return 1 - normalize(elapsedTime);
    }

    public void schedule(Component component, double elapsedTime) {
        if (elapsedTime < duration) {
            component.repaint(FRAME_DELAY);
        }
    }
}