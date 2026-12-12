package userViews.swing;

import dataModel.Dish;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class DishTableView extends JPanel {

    /**
	 * 
	 */
	private static final long serialVersionUID = 5609690078025774364L;
	private JTable table;
    private DefaultTableModel tableModel;

    public DishTableView(List<Dish> data) {
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JLabel label = new JLabel("Dishes");
        label.setFont(new Font("Calibri", Font.BOLD, 20));

        // Define column names
        String[] columnNames = {"Name", "Gain", "Construction Time", "Stars"};
        tableModel = new DefaultTableModel(columnNames, 0);

        // Create JTable
        table = new JTable(tableModel);
        table.setEnabled(false); // not editable
        table.setRowHeight(22);

        // Add rows from data
        for (Dish dish : data) {
            Object[] row = {
                dish.getDishName(),
                dish.getGain(),
                dish.getAvgTimeToMake(),
                dish.getEvaluation()
            };
            tableModel.addRow(row);
        }

        // Wrap table inside a scroll pane
        JScrollPane scrollPane = new JScrollPane(table);

        // Layout: label on top, table below
        add(label, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
    }
}
