package presentation;

import java.awt.Dimension;
import javax.swing.JFrame;
import javax.swing.JPanel;

public final class SwingWindow {
    private final JFrame frame;
    private final Dimension size;

    public SwingWindow(String title, Dimension size) {
        this.frame = new JFrame(title);
        this.size = size;
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setResizable(false);
    }

    public void open(JPanel screen) {
        screen.setPreferredSize(size);
        frame.setContentPane(screen);
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    public void show(JPanel screen) {
        frame.setContentPane(screen);
        frame.revalidate();
        screen.requestFocusInWindow();
    }
}