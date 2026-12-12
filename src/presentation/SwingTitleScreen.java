package presentation;

import java.awt.Color;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.Graphics2D;
import javax.swing.JPanel;
import presentation.design.Ink;
import presentation.design.Smoothness;
import presentation.design.Typeface;

public final class SwingTitleScreen extends JPanel {
    private static final Color MUTED = new Color(148, 163, 184);
    private static final int HEADLINE_SIZE = 52;
    private static final int BODY_SIZE = 16;
    private static final String INSTRUCTION = "Use arrow keys to control the snake";
    private static final int OFFSET = 36;
    private final String title;
    private final SwingStartButton button;

    public SwingTitleScreen(String title, SwingStartButton button) {
        this.title = title;
        this.button = button;
        addMouseListener(button);
    }

    @Override
    protected void paintComponent(Graphics graphics) {
        super.paintComponent(graphics);
        Graphics2D surface = (Graphics2D) graphics;
        Smoothness.HIGH.apply(surface);
        Ink.DARK.tint(surface);
        surface.fillRect(0, 0, getWidth(), getHeight());
        announce(surface);
        instruct(surface);
        int width = getWidth();
        int height = getHeight();
        button.paint(surface, width, height);
    }

    private void announce(Graphics2D surface) {
        Ink.GREEN.tint(surface);
        Typeface.BOLD.apply(surface, HEADLINE_SIZE);
        FontMetrics metrics = surface.getFontMetrics();
        int column = (getWidth() - metrics.stringWidth(title)) / 2;
        surface.drawString(title, column, getHeight() / 3);
    }

    private void instruct(Graphics2D surface) {
        surface.setColor(MUTED);
        Typeface.PLAIN.apply(surface, BODY_SIZE);
        FontMetrics metrics = surface.getFontMetrics();
        int column = (getWidth() - metrics.stringWidth(INSTRUCTION)) / 2;
        surface.drawString(INSTRUCTION, column, getHeight() / 3 + OFFSET);
    }
}