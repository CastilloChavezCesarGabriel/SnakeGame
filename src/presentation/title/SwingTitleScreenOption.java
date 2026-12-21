package presentation.title;

import presentation.window.SwingWindow;

import java.awt.event.ActionEvent;
import javax.swing.AbstractAction;

public final class SwingTitleScreenOption extends AbstractAction {
    private static final String LABEL = "Title screen";
    private final SwingWindow window;

    public SwingTitleScreenOption(SwingWindow window) {
        super(LABEL);
        this.window = window;
    }

    @Override
    public void actionPerformed(ActionEvent event) {
        window.goBack();
    }
}