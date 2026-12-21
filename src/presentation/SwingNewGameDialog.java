package presentation;

import application.StartGameUseCase;
import java.awt.Component;

public final class SwingNewGameDialog {
    private final SwingTryAgainOption tryAgain;
    private final SwingTitleScreenOption titleScreen;

    public SwingNewGameDialog(StartGameUseCase startGame, SwingWindow window, SwingOverlay overlay) {
        this.tryAgain = new SwingTryAgainOption(startGame, overlay);
        this.titleScreen = new SwingTitleScreenOption(window);
    }

    public void ask(Component screen, Headline headline) {
        SwingDialog dialog = new SwingDialog(headline);
        offer(dialog);
        dialog.ask(screen);
    }

    public void celebrate(Component screen, Headline headline) {
        SwingDialog dialog = new SwingDialog(headline);
        dialog.setGlassPane(new SwingConfetti());
        offer(dialog);
        dialog.ask(screen);
    }

    private void offer(SwingDialog dialog) {
        dialog.offer(tryAgain);
        dialog.offer(titleScreen);
    }
}