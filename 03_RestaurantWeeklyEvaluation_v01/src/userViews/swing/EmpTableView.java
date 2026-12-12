package userViews.swing;

import dataModel.Employee;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.List;
import java.util.Locale;

public class EmpTableView extends JPanel {

    /**
	 * 
	 */
	private static final long serialVersionUID = -4532368629378512221L;
	private JTable table;
    private DefaultTableModel tableModel;

    public EmpTableView(List<Employee> data) {
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JLabel label = new JLabel("Employees");
        label.setFont(new Font("Calibri", Font.BOLD, 20));

        // Define column names
        String[] columnNames = {"Name", "NumOrders", "Stars", "Salary"};
        tableModel = new DefaultTableModel(columnNames, 0);

        // Create JTable
        table = new JTable(tableModel);
        table.setEnabled(false);
        table.setRowHeight(22);

        DecimalFormat formatter = new DecimalFormat("#.##", DecimalFormatSymbols.getInstance(Locale.ENGLISH));
        formatter.setRoundingMode(RoundingMode.UP);

        // Add rows from Employee data
        for (Employee emp : data) {
            Object[] row = {
                emp.getName(),
                emp.getNumberOfOrders(),
                Double.parseDouble(formatter.format(emp.getEvaluation())),
                Double.parseDouble(formatter.format(emp.getSalary()))
            };
            tableModel.addRow(row);
        }

        JScrollPane scrollPane = new JScrollPane(table);

        add(label, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
    }
}
