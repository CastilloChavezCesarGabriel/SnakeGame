package presentation.design;

import java.awt.Graphics2D;
import java.awt.RenderingHints;

public enum Smoothness {
    HIGH(RenderingHints.VALUE_ANTIALIAS_ON, RenderingHints.VALUE_TEXT_ANTIALIAS_LCD_HRGB);
    private final Object shapes;
    private final Object text;

    Smoothness(Object shapes, Object text) {
        this.shapes = shapes;
        this.text = text;
    }

    public void apply(Graphics2D surface) {
        surface.setRenderingHint(RenderingHints.KEY_ANTIALIASING, shapes);
        surface.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, text);
    }
}