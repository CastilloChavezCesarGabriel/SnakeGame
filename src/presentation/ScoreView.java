package presentation;

import domain.visitor.ScoreVisitor;
import java.awt.Color;
import java.awt.Graphics2D;
import presentation.design.Typeface;

public final class ScoreView implements ScoreVisitor {
    private static final Color LABEL = new Color(226, 232, 240);
    private static final int FONT_SIZE = 14;
    private static final int LEFT = 12;
    private static final int BASELINE = 20;
    private final Graphics2D surface;

    public ScoreView(Graphics2D surface) {
        this.surface = surface;
    }

    @Override
    public void visitScore(int score) {
        surface.setColor(LABEL);
        Typeface.BOLD.apply(surface, FONT_SIZE);
        surface.drawString("SCORE  " + score, LEFT, BASELINE);
    }
}