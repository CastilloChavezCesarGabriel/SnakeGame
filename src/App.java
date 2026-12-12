import application.AdvanceGameUseCase;
import application.RestartGameUseCase;
import application.ShowGameUseCase;
import application.StartGameUseCase;
import application.TurnDownUseCase;
import application.TurnLeftUseCase;
import application.TurnRightUseCase;
import application.TurnUpUseCase;
import domain.Food;
import domain.PlayArea;
import domain.Snake;
import infrastructure.SwingClock;
import java.awt.Dimension;
import presentation.SwingBoard;
import presentation.SwingDownArrowKey;
import presentation.SwingGameOverDialog;
import presentation.SwingGrid;
import presentation.SwingLeftArrowKey;
import presentation.SwingRightArrowKey;
import presentation.SwingStartButton;
import presentation.SwingTitleScreen;
import presentation.SwingUpArrowKey;
import presentation.SwingWindow;

public final class App {
    public static void main(String[] args) {
        String title = "Snake Game";
        int width = 600;
        int height = 400;
        int cellSize = 20;
        int tickDelay = 100;

        PlayArea area = new PlayArea(width / cellSize, height / cellSize);
        Food food = new Food(area);
        Snake snake = new Snake(area, food);
        SwingClock clock = new SwingClock(tickDelay);

        SwingWindow window = new SwingWindow(title, new Dimension(width, height));
        SwingGameOverDialog dialog = new SwingGameOverDialog(title, new RestartGameUseCase(snake, food, clock));
        SwingBoard board = new SwingBoard(new ShowGameUseCase(snake, food), new SwingGrid(cellSize), dialog);
        clock.bind(new AdvanceGameUseCase(snake, clock, board));

        board.addKeyListener(new SwingUpArrowKey(new TurnUpUseCase(snake)));
        board.addKeyListener(new SwingDownArrowKey(new TurnDownUseCase(snake)));
        board.addKeyListener(new SwingLeftArrowKey(new TurnLeftUseCase(snake)));
        board.addKeyListener(new SwingRightArrowKey(new TurnRightUseCase(snake)));

        SwingStartButton button = new SwingStartButton(new StartGameUseCase(clock), window, board);
        window.open(new SwingTitleScreen(title, button));
    }
}
