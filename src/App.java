import model.PlayArea;
import model.SnakeGame;
import observer.GameStateNotifier;
import view.IViewImplementation;
import adapters.swing.SwingView;
import controller.Controller;

public final class App {
    public static void main(String[] args) {
        int width = 600;
        int height = 400;
        int cellSize = 20;
        PlayArea area = new PlayArea(width / cellSize, height / cellSize);
        SnakeGame model = new SnakeGame(area, new GameStateNotifier());
        IViewImplementation view = new SwingView(cellSize);
        view.setup(width, height);
        Controller controller = new Controller(model, view);
    }
}
