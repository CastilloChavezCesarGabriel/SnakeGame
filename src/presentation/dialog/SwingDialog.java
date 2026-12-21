package presentation.dialog;

import java.awt.Component;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.Action;
import javax.swing.JButton;
import javax.swing.JDialog;

public final class SwingDialog extends JDialog implements ActionListener {
    public SwingDialog(Headline headline) {
        build(headline);
    }

    @Override
    public void actionPerformed(ActionEvent event) {
        dispose();
    }

    public void offer(Action option) {
        JButton button = new JButton(option);
        button.setFocusable(false);
        button.addActionListener(this);
        add(button);
    }

    public void ask(Component screen) {
        pack();
        setLocationRelativeTo(screen);
        setVisible(true);
    }

    private void build(Headline headline) {
        setModalityType(ModalityType.APPLICATION_MODAL);
        setUndecorated(true);
        setDefaultCloseOperation(DO_NOTHING_ON_CLOSE);
        setContentPane(new SwingMessage(headline));
    }
}