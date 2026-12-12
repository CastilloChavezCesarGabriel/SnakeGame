package presentation.design;

import java.awt.Color;
import java.awt.Graphics2D;

public enum Ink {
    DARK(new Color(26, 26, 46)),
    GREEN(new Color(74, 222, 128));
    private final Color color;

    Ink(Color color) {
        this.color = color;
    }

    public void tint(Graphics2D surface) {
        surface.setColor(color);
    }
}