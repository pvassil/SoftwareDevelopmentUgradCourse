package app.swing.view;

import app.swing.controller.AppController;

import javax.swing.*;
import java.awt.BorderLayout;
import java.awt.GridLayout;

/** Displays only accepted registrations. */
final class RegistrationPanel extends JPanel {
    private static final long serialVersionUID = 1L;
	private final JTextField name = new JTextField(13);
    private final JComboBox<String> pedals = new JComboBox<>(new String[]{"SimplePedal", "ZuperPedal"});
    private final JComboBox<String> brakes = new JComboBox<>(new String[]{"NiceBrakes", "DuperBrakes"});
    private final JTextField velocity = new JTextField("50");
    private final JTextArea roster = new JTextArea(4, 38);
    private final JLabel count = new JLabel("Registered bicycles (0)");

    RegistrationPanel(AppController controller) {
        super(new BorderLayout(12, 0));
        JPanel form = new JPanel(new GridLayout(5, 2, 6, 5));
        form.add(new JLabel("Name"));
        form.add(name);
        form.add(new JLabel("Pedals"));
        form.add(pedals);
        form.add(new JLabel("Brakes"));
        form.add(brakes);
        form.add(new JLabel("Initial velocity"));
        form.add(velocity);
        JButton submit = new JButton("Add Bicycle");
        submit.addActionListener(event -> register(controller));
        form.add(new JLabel());
        form.add(submit);
        add(form, BorderLayout.WEST);

        roster.setEditable(false);
        JPanel list = new JPanel(new BorderLayout(0, 5));
        list.add(count, BorderLayout.NORTH);
        list.add(new JScrollPane(roster), BorderLayout.CENTER);
        add(list, BorderLayout.CENTER);
    }

    private void register(AppController controller) {
        try {
            String entry = controller.registerBicycle(name.getText(), (String) pedals.getSelectedItem(),
                    (String) brakes.getSelectedItem(), velocity.getText());
            roster.append(entry + "\n");
            roster.setCaretPosition(roster.getDocument().getLength());
            count.setText("Registered bicycles (" + controller.getRegisteredBicycleCount() + ")");
            name.setText("");
            name.requestFocusInWindow();
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Invalid bicycle", JOptionPane.ERROR_MESSAGE);
        }
    }
}
