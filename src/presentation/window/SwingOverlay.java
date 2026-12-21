package presentation.window;

import java.awt.AlphaComposite;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JComponent;
import javax.swing.Timer;
import presentation.design.Ink;

public final class SwingOverlay extends JComponent implements ActionListener {
    private static final int FRAME_DELAY = 15;
    private static final float STEP = 0.06f;
    private final Timer timer;
    private float opacity;

    public SwingOverlay() {
        this.timer = new Timer(FRAME_DELAY, this);
        this.opacity = 0;
    }

    public void fade() {
        opacity = 1;
        setVisible(true);
        timer.restart();
    }

    @Override
    public void actionPerformed(ActionEvent event) {
        opacity = Math.max(0, opacity - STEP);
        repaint();
        if (opacity == 0) {
            timer.stop();
            setVisible(false);
        }
    }

    @Override
    protected void paintComponent(Graphics graphics) {
        Graphics2D surface = (Graphics2D) graphics;
        surface.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, opacity));
        Ink.DARK.tint(surface);
        surface.fillRect(0, 0, getWidth(), getHeight());
    }
}