package presentation.board;

import application.ShowGameUseCase;
import domain.GameListener;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import javax.swing.JPanel;

import presentation.victory.SwingCheeringHeadline;
import presentation.newgame.SwingNewGameDialog;
import presentation.dialog.SwingStillHeadline;
import presentation.design.Ink;

public final class SwingBoard extends JPanel implements GameListener {
    private static final Color CHECKER = new Color(30, 30, 52);
    private static final Color BORDER = new Color(55, 55, 85);
    private static final String GAME_OVER = "Game over!";
    private static final String WIN = "You win!";
    private final ShowGameUseCase showGame;
    private final SwingGrid grid;
    private final SwingNewGameDialog newGame;

    public SwingBoard(ShowGameUseCase showGame, SwingGrid grid, SwingNewGameDialog newGame) {
        this.showGame = showGame;
        this.grid = grid;
        this.newGame = newGame;
        setFocusable(true);
    }

    @Override
    public void onAdvance() {
        repaint();
    }

    @Override
    public void onEnd() {
        newGame.ask(this, new SwingStillHeadline(GAME_OVER));
        restore();
    }

    @Override
    public void onWin() {
        newGame.celebrate(this, new SwingCheeringHeadline(WIN));
        restore();
    }

    @Override
    protected void paintComponent(Graphics graphics) {
        super.paintComponent(graphics);
        Graphics2D surface = (Graphics2D) graphics;
        surface.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        surface.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_LCD_HRGB);
        fill(surface);
        tile(surface);
        outline(surface);
        SnakeView snakeView = new SnakeView(surface, grid);
        FoodView foodView = new FoodView(surface, grid);
        ScoreView scoreView = new ScoreView(surface);
        showGame.execute(snakeView, foodView, scoreView);
    }

    private void restore() {
        requestFocusInWindow();
        repaint();
    }

    private void fill(Graphics2D surface) {
        Ink.DARK.tint(surface);
        surface.fillRect(0, 0, getWidth(), getHeight());
    }

    private void tile(Graphics2D surface) {
        int size = grid.measure(1);
        surface.setColor(CHECKER);
        for (int left = 0; left < getWidth(); left += size) {
            for (int top = 0; top < getHeight(); top += size) {
                if ((left / size + top / size) % 2 == 0) {
                    surface.fillRect(left, top, size, size);
                }
            }
        }
    }

    private void outline(Graphics2D surface) {
        surface.setColor(BORDER);
        surface.drawRect(0, 0, getWidth() - 1, getHeight() - 1);
        surface.drawRect(1, 1, getWidth() - 3, getHeight() - 3);
    }
}