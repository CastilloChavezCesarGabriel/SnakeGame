package presentation.pause;

import application.ResumeGameUseCase;
import presentation.dialog.SwingDialog;
import presentation.dialog.SwingStillHeadline;
import presentation.title.SwingTitleScreenOption;
import presentation.window.SwingWindow;
import java.awt.Component;

public final class SwingPauseDialog {
    private static final String MESSAGE = "Paused";
    private final SwingResumeOption resume;
    private final SwingTitleScreenOption titleScreen;

    public SwingPauseDialog(ResumeGameUseCase resumeGame, SwingWindow window) {
        this.resume = new SwingResumeOption(resumeGame);
        this.titleScreen = new SwingTitleScreenOption(window);
    }

    public void ask(Component screen) {
        SwingDialog dialog = new SwingDialog(new SwingStillHeadline(MESSAGE));
        dialog.offer(resume);
        dialog.offer(titleScreen);
        dialog.ask(screen);
    }
}