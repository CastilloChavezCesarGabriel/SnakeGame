package presentation.victory;

import java.awt.Dimension;
import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.awt.geom.AffineTransform;
import java.awt.geom.Point2D;
import java.util.Random;

public final class SwingConfettiParticle {
    private static final Rectangle SQUARE = new Rectangle(-3, -1, 6, 3);
    private final Point2D.Double origin;
    private final Point2D.Double travel;
    private double rotation;
    private ConfettiColor color;

    public SwingConfettiParticle(Random random) {
        this.origin = new Point2D.Double();
        this.travel = new Point2D.Double();
        build(random);
    }

    public void paint(Graphics2D surface, double progress, Dimension card) {
        double column = (origin.x + travel.x * progress) * card.width;
        double row = (origin.y + travel.y * progress) * card.height;
        AffineTransform rest = surface.getTransform();
        surface.translate(column, row);
        surface.rotate(Math.toRadians(rotation * progress));
        color.tint(surface);
        surface.fill(SQUARE);
        surface.setTransform(rest);
    }

    private void build(Random random) {
        ConfettiColor[] colors = ConfettiColor.values();
        origin.setLocation(ConfettiRange.COLUMN.pick(random), ConfettiRange.ROW.pick(random));
        travel.setLocation(ConfettiRange.DRIFT.pick(random), ConfettiRange.FALL.pick(random));
        rotation = ConfettiRange.ROTATION.pick(random);
        color = colors[random.nextInt(colors.length)];
    }
}