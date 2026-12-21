package presentation.arrowkey;

import application.TurnLeftUseCase;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public final class SwingLeftArrowKey extends KeyAdapter {
    private final TurnLeftUseCase turnLeft;

    public SwingLeftArrowKey(TurnLeftUseCase turnLeft) {
        this.turnLeft = turnLeft;
    }

    @Override
    public void keyPressed(KeyEvent event) {
        if (event.getKeyCode() == KeyEvent.VK_LEFT) {
            turnLeft.execute();
        }
    }
}