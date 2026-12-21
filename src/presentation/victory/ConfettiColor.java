package presentation.victory;

import java.awt.Color;
import java.awt.Graphics2D;

public enum ConfettiColor {
    YELLOW(new Color(250, 204, 21)),
    RED(new Color(248, 113, 113)),
    BLUE(new Color(96, 165, 250)),
    GREEN(new Color(74, 222, 128)),
    PINK(new Color(232, 121, 249));
    private final Color color;

    ConfettiColor(Color color) {
        this.color = color;
    }

    public void tint(Graphics2D surface) {
        surface.setColor(color);
    }
}