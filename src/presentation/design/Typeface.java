package presentation.design;

import java.awt.Font;
import java.awt.Graphics2D;

public enum Typeface {
    BOLD(Font.BOLD),
    PLAIN(Font.PLAIN);
    private static final String FAMILY = "SansSerif";
    private final int weight;

    Typeface(int weight) {
        this.weight = weight;
    }

    public void apply(Graphics2D surface, int size) {
        surface.setFont(new Font(FAMILY, weight, size));
    }
}