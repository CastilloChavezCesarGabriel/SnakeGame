package core;

import javax.swing.SwingUtilities;
import presentation.board.SwingBoard;
import presentation.board.SwingGrid;
import presentation.window.SwingWindow;

public final class App {
    private static final String TITLE = "Snake Game";
    private static final int COLUMNS = 30;
    private static final int ROWS = 20;

    public static void main(String[] args) {
        SwingUtilities.invokeLater(App::start);
    }

    private static void start() {
        Gameplay gameplay = new Gameplay(COLUMNS, ROWS);
        GameScreen screen = new GameScreen(TITLE, new SwingGrid(), gameplay);
        SwingWindow window = screen.createWindow(COLUMNS, ROWS);
        SwingBoard board = screen.createBoard(window);
        gameplay.announce(board);
        ArrowKey keys = new ArrowKey(gameplay);
        board.addKeyListener(keys.createUpArrowKey());
        board.addKeyListener(keys.createDownArrowKey());
        board.addKeyListener(keys.createLeftArrowKey());
        board.addKeyListener(keys.createRightArrowKey());
        board.addKeyListener(screen.createEnterKey(window));
        window.open(screen.createTitleScreen(window, board));
    }
}