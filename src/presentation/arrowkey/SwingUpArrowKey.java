package presentation.arrowkey;

import application.TurnUpUseCase;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public final class SwingUpArrowKey extends KeyAdapter {
    private final TurnUpUseCase turnUp;

    public SwingUpArrowKey(TurnUpUseCase turnUp) {
        this.turnUp = turnUp;
    }

    @Override
    public void keyPressed(KeyEvent event) {
        if (event.getKeyCode() == KeyEvent.VK_UP) {
            turnUp.execute();
        }
    }
}