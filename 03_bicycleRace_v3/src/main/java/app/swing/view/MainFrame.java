package app.swing.view;

import app.swing.controller.AppController;

import javax.swing.*;
import java.awt.BorderLayout;

/** Both panels share the same controller. */
public final class MainFrame extends JFrame {
    private static final long serialVersionUID = 1L;

	public MainFrame(AppController controller) {
        super("Bicycle Race");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        JPanel content = new JPanel(new BorderLayout(0, 12));
        content.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));
        content.add(new RegistrationPanel(controller), BorderLayout.NORTH);
        content.add(new RaceResultsPanel(controller), BorderLayout.CENTER);
        setContentPane(content);
        pack();
        setLocationRelativeTo(null);
    }
}
