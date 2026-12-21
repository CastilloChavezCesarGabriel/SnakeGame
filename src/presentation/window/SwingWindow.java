package presentation.window;

import java.awt.CardLayout;
import java.awt.Component;
import java.awt.Dimension;
import javax.swing.JFrame;
import javax.swing.JPanel;

public final class SwingWindow {
    private final JFrame frame;
    private final CardLayout cards;
    private final JPanel screens;
    private final SwingOverlay overlay;

    public SwingWindow(String title, Dimension size, SwingOverlay overlay) {
        this.frame = new JFrame(title);
        this.cards = new CardLayout();
        this.screens = new JPanel(cards);
        this.overlay = overlay;
        build(size);
    }

    public void open(Component screen) {
        screens.add(screen);
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    public void show(Component screen) {
        screens.add(screen);
        cards.last(screens);
        screens.revalidate();
        screen.requestFocusInWindow();
        overlay.fade();
    }

    public void goBack() {
        int top = screens.getComponentCount() - 1;
        screens.remove(top);
        cards.last(screens);
        screens.revalidate();
        screens.repaint();
        overlay.fade();
    }

    private void build(Dimension size) {
        screens.setPreferredSize(size);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setResizable(false);
        frame.setContentPane(screens);
        frame.setGlassPane(overlay);
    }
}