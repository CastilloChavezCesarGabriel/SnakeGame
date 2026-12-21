package presentation.pause;

import application.ResumeGameUseCase;
import java.awt.event.ActionEvent;
import javax.swing.AbstractAction;

public final class SwingResumeOption extends AbstractAction {
    private static final String LABEL = "Resume";
    private final ResumeGameUseCase resumeGame;

    public SwingResumeOption(ResumeGameUseCase resumeGame) {
        super(LABEL);
        this.resumeGame = resumeGame;
    }

    @Override
    public void actionPerformed(ActionEvent event) {
        resumeGame.execute();
    }
}