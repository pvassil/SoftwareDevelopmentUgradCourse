package userViews.swing;

import dataModel.Dish;
import dataModel.Employee;
import mainEngine.IMainEngine;
import mainEngine.MainEngineFactory;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class ApplicationMainGUI extends JFrame {

    /**
	 * 
	 */
	private static final long serialVersionUID = -99447496913181451L;
	private final IMainEngine mainEngine;

    public ApplicationMainGUI() {
        // Initialize engine
        MainEngineFactory mainEngineFactory = new MainEngineFactory();
        mainEngine = mainEngineFactory.createMainEngine();

        int _loadFlag = mainEngine.loadAllData();
        mainEngine.computeAllStats();
        System.out.println("Loading returned: " + _loadFlag + "\n");

        mainEngine.createReports("ReportGeneratorForFiles");
        mainEngine.createReports("ReportGeneratorForHTML");

        // --- GUI setup ---
        setTitle("Main control");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(300, 250);
        setLocationRelativeTo(null);

        // Buttons
        JButton btnEmps = new JButton("Employees");
        btnEmps.setPreferredSize(new Dimension(120, 40));
        btnEmps.addActionListener(e -> showEmployees());

        JButton btnDish = new JButton("Dishes");
        btnDish.setPreferredSize(new Dimension(120, 40));
        btnDish.addActionListener(e -> showDishes());

        JButton btnExit = new JButton("Exit");
        btnExit.setPreferredSize(new Dimension(120, 40));
        btnExit.addActionListener(e -> System.exit(0));

        // Layout
        JPanel vbox = new JPanel();
        vbox.setLayout(new BoxLayout(vbox, BoxLayout.Y_AXIS));
        vbox.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        vbox.add(btnEmps);
        vbox.add(Box.createVerticalStrut(10));
        vbox.add(btnDish);
        vbox.add(Box.createVerticalStrut(10));
        vbox.add(btnExit);

        add(vbox, BorderLayout.CENTER);
    }

    private void showEmployees() {
        List<Employee> data = new ArrayList<>();
        mainEngine.getEmployees(data);

        EmpTableView empView = new EmpTableView(data);

        JFrame empFrame = new JFrame("Emp Report");
        empFrame.setSize(800, 600);
        empFrame.add(empView);
        empFrame.setLocationRelativeTo(this);
        empFrame.setVisible(true);
    }

    private void showDishes() {
        List<Dish> dataDish = new ArrayList<>();
        mainEngine.getDishes(dataDish);

        DishTableView dishView = new DishTableView(dataDish);

        JFrame dishFrame = new JFrame("Dish Report");
        dishFrame.setSize(800, 600);
        dishFrame.add(dishView);
        dishFrame.setLocationRelativeTo(this);
        dishFrame.setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            ApplicationMainGUI gui = new ApplicationMainGUI();
            gui.setVisible(true);
        });
    }
}
