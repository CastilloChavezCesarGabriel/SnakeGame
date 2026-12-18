package presentation;

import application.StartGameUseCase;
import java.awt.Component;

public final class SwingGameOverDialog {
    private static final String MESSAGE = "Game over!";
    private final SwingTryAgainOption tryAgain;
    private final SwingTitleScreenOption titleScreen;

    public SwingGameOverDialog(StartGameUseCase startGame, SwingWindow window, SwingOverlay overlay) {
        this.tryAgain = new SwingTryAgainOption(startGame, overlay);
        this.titleScreen = new SwingTitleScreenOption(window);
    }

    public void ask(Component screen) {
        SwingDialog dialog = new SwingDialog(MESSAGE);
        dialog.offer(tryAgain);
        dialog.offer(titleScreen);
        dialog.ask(screen);
    }
}