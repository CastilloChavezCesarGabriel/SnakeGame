package presentation.newgame;

import application.StartGameUseCase;
import presentation.window.SwingOverlay;

import java.awt.event.ActionEvent;
import javax.swing.AbstractAction;

public final class SwingTryAgainOption extends AbstractAction {
    private static final String LABEL = "Try again";
    private final StartGameUseCase startGame;
    private final SwingOverlay overlay;

    public SwingTryAgainOption(StartGameUseCase startGame, SwingOverlay overlay) {
        super(LABEL);
        this.startGame = startGame;
        this.overlay = overlay;
    }

    @Override
    public void actionPerformed(ActionEvent event) {
        overlay.fade();
        startGame.execute();
    }
}