package core;

import java.awt.Dimension;
import presentation.SwingBoard;
import presentation.SwingEnterKey;
import presentation.SwingGameOverDialog;
import presentation.SwingGrid;
import presentation.SwingOverlay;
import presentation.SwingPauseDialog;
import presentation.SwingStartButton;
import presentation.SwingTitleScreen;
import presentation.SwingWindow;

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
        int width = grid.measure(columns);
        int height = grid.measure(rows);
        return new SwingWindow(title, new Dimension(width, height), overlay);
    }

    public SwingBoard createBoard(SwingWindow window) {
        SwingGameOverDialog dialog = new SwingGameOverDialog(gameplay.createStartGameUseCase(), window, overlay);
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