package presentation.victory;

import presentation.dialog.Headline;
import presentation.dialog.SwingStillHeadline;

import java.awt.Component;
import java.awt.Graphics2D;
import java.awt.geom.AffineTransform;

public final class SwingCheeringHeadline implements Headline {
    private static final double DURATION = 3_000;
    private static final double SPEED = 0.012;
    private static final double BOUNCE_HEIGHT = 8;
    private static final double SCALE_RANGE = 0.08;
    private final SwingStillHeadline headline;
    private final SwingTimeline timeline;

    public SwingCheeringHeadline(String text) {
        this.headline = new SwingStillHeadline(text);
        this.timeline = new SwingTimeline(DURATION);
    }

    @Override
    public void write(Graphics2D surface, Component card) {
        double elapsedTime = timeline.measure();
        AffineTransform rest = surface.getTransform();
        move(surface, card, elapsedTime);
        headline.write(surface, card);
        surface.setTransform(rest);
        timeline.schedule(card, elapsedTime);
    }

    private void move(Graphics2D surface, Component card, double elapsedTime) {
        double amplitude = timeline.remain(elapsedTime);
        double oscillation = Math.sin(elapsedTime * SPEED);
        double bounce = Math.abs(oscillation) * BOUNCE_HEIGHT * amplitude;
        double scale = 1 + oscillation * SCALE_RANGE * amplitude;
        double column = card.getWidth() / 2.0;
        double row = card.getHeight() / 2.0;
        surface.translate(column, row - bounce);
        surface.scale(scale, scale);
        surface.translate(-column, -row);
    }
}