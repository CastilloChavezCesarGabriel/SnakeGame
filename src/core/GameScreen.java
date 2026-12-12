package core;

import java.awt.Dimension;
import presentation.SwingBoard;
import presentation.SwingGameOverDialog;
import presentation.SwingGrid;
import presentation.SwingStartButton;
import presentation.SwingTitleScreen;
import presentation.SwingWindow;

public final class GameScreen {
    private final String title;
    private final SwingGrid grid;
    private final Gameplay gameplay;

    public GameScreen(String title, SwingGrid grid, Gameplay gameplay) {
        this.title = title;
        this.grid = grid;
        this.gameplay = gameplay;
    }

    public SwingWindow createWindow(int columns, int rows) {
        int width = grid.measure(columns);
        int height = grid.measure(rows);
        return new SwingWindow(title, new Dimension(width, height));
    }

    public SwingBoard createBoard() {
        SwingGameOverDialog dialog = new SwingGameOverDialog(title, gameplay.createRestartGameUseCase());
        return new SwingBoard(gameplay.createShowGameUseCase(), grid, dialog);
    }

    public SwingTitleScreen createTitleScreen(SwingWindow window, SwingBoard board) {
        SwingStartButton button = new SwingStartButton(gameplay.createStartGameUseCase(), window, board);
        return new SwingTitleScreen(title, button);
    }
}