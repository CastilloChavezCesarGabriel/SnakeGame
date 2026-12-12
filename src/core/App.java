package core;

import javax.swing.SwingUtilities;
import presentation.SwingBoard;
import presentation.SwingGrid;
import presentation.SwingWindow;

public final class App {
    private static final String TITLE = "Snake Game";
    private static final int COLUMNS = 30;
    private static final int ROWS = 20;
    private static final int CELL_SIZE = 20;
    private static final int TICK_DELAY = 100;

    public static void main(String[] args) {
        SwingUtilities.invokeLater(App::start);
    }

    private static void start() {
        Gameplay gameplay = new Gameplay(COLUMNS, ROWS, TICK_DELAY);
        GameScreen screen = new GameScreen(TITLE, new SwingGrid(CELL_SIZE), gameplay);
        SwingBoard board = screen.createBoard();
        gameplay.announce(board);
        ArrowKey keys = new ArrowKey(gameplay);
        board.addKeyListener(keys.createUpArrowKey());
        board.addKeyListener(keys.createDownArrowKey());
        board.addKeyListener(keys.createLeftArrowKey());
        board.addKeyListener(keys.createRightArrowKey());
        SwingWindow window = screen.createWindow(COLUMNS, ROWS);
        window.open(screen.createTitleScreen(window, board));
    }
}