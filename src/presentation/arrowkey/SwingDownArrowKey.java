package presentation.arrowkey;

import application.TurnDownUseCase;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public final class SwingDownArrowKey extends KeyAdapter {
    private final TurnDownUseCase turnDown;

    public SwingDownArrowKey(TurnDownUseCase turnDown) {
        this.turnDown = turnDown;
    }

    @Override
    public void keyPressed(KeyEvent event) {
        if (event.getKeyCode() == KeyEvent.VK_DOWN) {
            turnDown.execute();
        }
    }
}