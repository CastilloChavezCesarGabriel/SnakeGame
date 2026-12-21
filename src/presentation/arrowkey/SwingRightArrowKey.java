package presentation.arrowkey;

import application.TurnRightUseCase;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public final class SwingRightArrowKey extends KeyAdapter {
    private final TurnRightUseCase turnRight;

    public SwingRightArrowKey(TurnRightUseCase turnRight) {
        this.turnRight = turnRight;
    }

    @Override
    public void keyPressed(KeyEvent event) {
        if (event.getKeyCode() == KeyEvent.VK_RIGHT) {
            turnRight.execute();
        }
    }
}