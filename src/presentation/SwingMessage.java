package presentation;

import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import javax.swing.BorderFactory;
import javax.swing.JPanel;
import presentation.design.Ink;
import presentation.design.Typeface;

public final class SwingMessage extends JPanel {
    private static final int WIDTH = 300;
    private static final int HEIGHT = 130;
    private static final int FONT_SIZE = 24;
    private static final int BASELINE = 50;
    private static final int BUTTON_ROW = 72;
    private static final int GAP = 16;
    private final String text;

    public SwingMessage(String text) {
        this.text = text;
        setLayout(new FlowLayout(FlowLayout.CENTER, GAP, 0));
        setBorder(BorderFactory.createEmptyBorder(BUTTON_ROW, 0, 0, 0));
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
    }

    @Override
    protected void paintComponent(Graphics graphics) {
        super.paintComponent(graphics);
        Graphics2D surface = (Graphics2D) graphics;
        surface.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        surface.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_LCD_HRGB);
        fill(surface);
        outline(surface);
        write(surface);
    }

    private void fill(Graphics2D surface) {
        Ink.DARK.tint(surface);
        surface.fillRect(0, 0, getWidth(), getHeight());
    }

    private void outline(Graphics2D surface) {
        Ink.GREEN.tint(surface);
        surface.drawRect(0, 0, getWidth() - 1, getHeight() - 1);
    }

    private void write(Graphics2D surface) {
        Ink.GREEN.tint(surface);
        Typeface.BOLD.apply(surface, FONT_SIZE);
        FontMetrics metrics = surface.getFontMetrics();
        int column = (getWidth() - metrics.stringWidth(text)) / 2;
        surface.drawString(text, column, BASELINE);
    }
}