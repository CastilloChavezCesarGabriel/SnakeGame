package presentation;

import application.RestartGameUseCase;
import java.awt.Component;
import javax.swing.JOptionPane;

public final class SwingGameOverDialog {
    private final String title;
    private final RestartGameUseCase restartGame;

    public SwingGameOverDialog(String title, RestartGameUseCase restartGame) {
        this.title = title;
        this.restartGame = restartGame;
    }

    public void ask(Component parent) {
        int answer = JOptionPane.showConfirmDialog(
            parent, "Game Over! Try again?", title, JOptionPane.YES_NO_OPTION);

        if (answer == JOptionPane.YES_OPTION) {
            restartGame.execute();
        } else {
            System.exit(0);
        }
    }
}