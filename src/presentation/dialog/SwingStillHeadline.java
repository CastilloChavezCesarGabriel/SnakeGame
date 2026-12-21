package presentation.dialog;

import java.awt.Component;
import java.awt.FontMetrics;
import java.awt.Graphics2D;
import presentation.design.Ink;
import presentation.design.Typeface;

public final class SwingStillHeadline implements Headline {
    private static final int FONT_SIZE = 24;
    private static final int BASELINE = 50;
    private final String text;

    public SwingStillHeadline(String text) {
        this.text = text;
    }

    @Override
    public void write(Graphics2D surface, Component card) {
        Ink.GREEN.tint(surface);
        Typeface.BOLD.apply(surface, FONT_SIZE);
        FontMetrics metrics = surface.getFontMetrics();
        int column = (card.getWidth() - metrics.stringWidth(text)) / 2;
        surface.drawString(text, column, BASELINE);
    }
}