package app.swing.view;

import app.swing.controller.AppController;

import javax.swing.*;
import java.awt.BorderLayout;
import java.awt.Font;

/** Displays the most recent race. */
final class RaceResultsPanel extends JPanel {
    private static final long serialVersionUID = 1L;

	RaceResultsPanel(AppController controller) {
        super(new BorderLayout(0, 6));
        JTextArea results = new JTextArea(20, 84);
        results.setEditable(false);
        results.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 13));
        JButton run = new JButton("Run Race");
        run.addActionListener(event -> {
            results.setText(controller.runRace());
            results.setCaretPosition(0);
        });
        JPanel header = new JPanel(new BorderLayout());
        header.add(new JLabel("Race results"), BorderLayout.WEST);
        header.add(run, BorderLayout.EAST);
        add(header, BorderLayout.NORTH);
        add(new JScrollPane(results), BorderLayout.CENTER);
    }
}
