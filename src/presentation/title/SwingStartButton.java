package presentation.title;

import application.StartGameUseCase;
import java.awt.Component;
import java.awt.FontMetrics;
import java.awt.Graphics2D;
import java.awt.Point;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import presentation.window.SwingWindow;
import presentation.design.Ink;
import presentation.design.Typeface;

public final class SwingStartButton extends MouseAdapter {
    private static final int WIDTH = 160;
    private static final int HEIGHT = 48;
    private static final int ARC = 12;
    private static final int OFFSET = 20;
    private static final int FONT_SIZE = 18;
    private static final String LABEL = "START";
    private final StartGameUseCase startGame;
    private final SwingWindow window;
    private final Component board;

    public SwingStartButton(StartGameUseCase startGame, SwingWindow window, Component board) {
        this.startGame = startGame;
        this.window = window;
        this.board = board;
    }

    @Override
    public void mouseClicked(MouseEvent event) {
        if (contains(event)) {
            window.show(board);
            startGame.execute();
        }
    }

    public void paint(Graphics2D surface, int width, int height) {
        Point corner = locate(width, height);
        Ink.GREEN.tint(surface);
        surface.fillRoundRect(corner.x, corner.y, WIDTH, HEIGHT, ARC, ARC);
        Ink.DARK.tint(surface);
        Typeface.BOLD.apply(surface, FONT_SIZE);
        FontMetrics metrics = surface.getFontMetrics();
        int labelColumn = corner.x + (WIDTH - metrics.stringWidth(LABEL)) / 2;
        int labelRow = corner.y + (HEIGHT + metrics.getAscent() - metrics.getDescent()) / 2;
        surface.drawString(LABEL, labelColumn, labelRow);
    }

    private boolean contains(MouseEvent event) {
        Component screen = event.getComponent();
        int width = screen.getWidth();
        int height = screen.getHeight();
        Point corner = locate(width, height);
        return event.getX() >= corner.x && event.getX() <= corner.x + WIDTH
            && event.getY() >= corner.y && event.getY() <= corner.y + HEIGHT;
    }

    private Point locate(int width, int height) {
        return new Point((width - WIDTH) / 2, height / 2 + OFFSET);
    }
}