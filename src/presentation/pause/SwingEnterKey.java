package presentation.pause;

import application.PauseGameUseCase;
import java.awt.Component;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public final class SwingEnterKey extends KeyAdapter {
    private final PauseGameUseCase pauseGame;
    private final SwingPauseDialog dialog;

    public SwingEnterKey(PauseGameUseCase pauseGame, SwingPauseDialog dialog) {
        this.pauseGame = pauseGame;
        this.dialog = dialog;
    }

    @Override
    public void keyPressed(KeyEvent event) {
        if (event.getKeyCode() == KeyEvent.VK_ENTER) {
            Component screen = event.getComponent();
            pauseGame.execute();
            dialog.ask(screen);
        }
    }
}