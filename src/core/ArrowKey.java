package core;

import presentation.arrowkey.SwingDownArrowKey;
import presentation.arrowkey.SwingLeftArrowKey;
import presentation.arrowkey.SwingRightArrowKey;
import presentation.arrowkey.SwingUpArrowKey;

public final class ArrowKey {
    private final Gameplay gameplay;

    public ArrowKey(Gameplay gameplay) {
        this.gameplay = gameplay;
    }

    public SwingUpArrowKey createUpArrowKey() {
        return new SwingUpArrowKey(gameplay.createTurnUpUseCase());
    }

    public SwingDownArrowKey createDownArrowKey() {
        return new SwingDownArrowKey(gameplay.createTurnDownUseCase());
    }

    public SwingLeftArrowKey createLeftArrowKey() {
        return new SwingLeftArrowKey(gameplay.createTurnLeftUseCase());
    }

    public SwingRightArrowKey createRightArrowKey() {
        return new SwingRightArrowKey(gameplay.createTurnRightUseCase());
    }
}