package presentation.victory;

import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import javax.swing.JComponent;

public final class SwingConfetti extends JComponent {
    private static final int COUNT = 60;
    private static final double DURATION = 3_000;
    private final List<SwingConfettiParticle> particles;
    private final SwingTimeline timeline;

    public SwingConfetti() {
        this.particles = new ArrayList<>();
        this.timeline = new SwingTimeline(DURATION);
        build();
    }

    @Override
    protected void paintComponent(Graphics graphics) {
        Graphics2D surface = (Graphics2D) graphics;
        surface.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        double elapsedTime = timeline.measure();
        double progress = timeline.normalize(elapsedTime);
        Dimension card = getSize();
        for (SwingConfettiParticle particle : particles) {
            particle.paint(surface, progress, card);
        }

        timeline.schedule(this, elapsedTime);
    }

    private void build() {
        Random random = new Random();
        for (int count = 0; count < COUNT; count++) {
            particles.add(new SwingConfettiParticle(random));
        }

        setVisible(true);
    }
}