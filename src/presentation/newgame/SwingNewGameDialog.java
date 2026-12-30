package presentation.newgame;

import application.StartGameUseCase;
import presentation.victory.SwingCheeringHeadline;
import presentation.victory.SwingConfetti;
import presentation.window.SwingWindow;
import presentation.dialog.SwingDialog;
import presentation.dialog.SwingStillHeadline;
import presentation.window.SwingOverlay;
import presentation.title.SwingTitleScreenOption;

import java.awt.Component;

public final class SwingNewGameDialog {
    private static final String GAME_OVER = "Game over!";
    private static final String WIN = "You win!";
    private final SwingTryAgainOption tryAgain;
    private final SwingTitleScreenOption titleScreen;

    public SwingNewGameDialog(StartGameUseCase startGame, SwingWindow window, SwingOverlay overlay) {
        this.tryAgain = new SwingTryAgainOption(startGame, overlay);
        this.titleScreen = new SwingTitleScreenOption(window);
    }

    public void ask(Component screen) {
        SwingDialog dialog = new SwingDialog(new SwingStillHeadline(GAME_OVER));
        offer(dialog);
        dialog.ask(screen);
    }

    public void celebrate(Component screen) {
        SwingDialog dialog = new SwingDialog(new SwingCheeringHeadline(WIN));
        SwingConfetti confetti = new SwingConfetti();
        dialog.setGlassPane(confetti);
        confetti.setVisible(true);
        offer(dialog);
        dialog.ask(screen);
    }

    private void offer(SwingDialog dialog) {
        dialog.offer(tryAgain);
        dialog.offer(titleScreen);
    }
}