package core;

import java.awt.Dimension;
import presentation.board.SwingBoard;
import presentation.pause.SwingEnterKey;
import presentation.board.SwingGrid;
import presentation.newgame.SwingNewGameDialog;
import presentation.window.SwingOverlay;
import presentation.pause.SwingPauseDialog;
import presentation.title.SwingStartButton;
import presentation.title.SwingTitleScreen;
import presentation.window.SwingWindow;

public final class GameScreen {
    private final String title;
    private final SwingGrid grid;
    private final Gameplay gameplay;
    private final SwingOverlay overlay;

    public GameScreen(String title, SwingGrid grid, Gameplay gameplay) {
        this.title = title;
        this.grid = grid;
        this.gameplay = gameplay;
        this.overlay = new SwingOverlay();
    }

    public SwingWindow createWindow(int columns, int rows) {
        Dimension size = grid.span(columns, rows);
        return new SwingWindow(title, size, overlay);
    }

    public SwingBoard createBoard(SwingWindow window) {
        SwingNewGameDialog dialog = new SwingNewGameDialog(gameplay.createStartGameUseCase(), window, overlay);
        return new SwingBoard(gameplay.createShowGameUseCase(), grid, dialog);
    }

    public SwingEnterKey createEnterKey(SwingWindow window) {
        SwingPauseDialog dialog = new SwingPauseDialog(gameplay.createResumeGameUseCase(), window);
        return new SwingEnterKey(gameplay.createPauseGameUseCase(), dialog);
    }

    public SwingTitleScreen createTitleScreen(SwingWindow window, SwingBoard board) {
        SwingStartButton button = new SwingStartButton(gameplay.createStartGameUseCase(), window, board);
        return new SwingTitleScreen(title, button);
    }
}