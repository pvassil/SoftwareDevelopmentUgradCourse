package gui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import bookstore.Item;


public class CartViewerSwing {
    private JDialog dialog;
    private JTable cartTable;
    private DefaultTableModel tableModel;
    private JLabel totalCostLabel;
    private CartController cartController;

    public CartViewerSwing(JFrame owner, CartController cartController) {
        this.cartController = cartController;
        init(owner);
    }

	private void init(JFrame owner) {
        dialog = new JDialog(owner, "Cart", true); // true = modal
        dialog.setSize(640, 400);
        dialog.setResizable(false);

        // Title label
        JLabel titleLabel = new JLabel("Cart Items", SwingConstants.CENTER);
        titleLabel.setFont(new Font("SansSerif", Font.BOLD, 18));

        // Table setup
        tableModel = new DefaultTableModel(new Object[]{"ID", "Item", "Price"}, 0);
//        refreshTable();
        
        
        cartTable = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(cartTable);

        // Load items into table
        refreshTable();

        // Total cost label
        totalCostLabel = new JLabel("Total cost: " + calculateTotal());
        totalCostLabel.setFont(new Font("SansSerif", Font.PLAIN, 14));

        // Remove button
        JButton removeButton = new JButton("Remove");
        removeButton.addActionListener((ActionEvent e) -> removeSelectedItem());

        // Bottom panel with cost + button
        JPanel bottomPanel = new JPanel(new BorderLayout());
        bottomPanel.add(totalCostLabel, BorderLayout.WEST);
        bottomPanel.add(removeButton, BorderLayout.EAST);

        // Layout
        dialog.setLayout(new BorderLayout());
        dialog.add(titleLabel, BorderLayout.NORTH);
        dialog.add(scrollPane, BorderLayout.CENTER);
        dialog.add(bottomPanel, BorderLayout.SOUTH);

        dialog.setLocationRelativeTo(owner);
        dialog.setVisible(true);
    }

    private void refreshTable() {
        tableModel.setRowCount(0); // clear table
        for (Item item : cartController.getItems()) {
            tableModel.addRow(new Object[]{item.getId(), item.getTitle(), item.getFinalPrice()});
        }
        if(null != totalCostLabel)
        	totalCostLabel.setText("Total cost: " + cartController.getTotalCost());
    }

    

    private void removeSelectedItem() {
        int selectedRow = cartTable.getSelectedRow();
        if (selectedRow >= 0) {
            int itemId = (int) tableModel.getValueAt(selectedRow, 0); // get item ID from table
            cartController.removeItemById(itemId);                  // remove from cart
            refreshTable();                                        // refresh table + total
        } else {
            JOptionPane.showMessageDialog(dialog, "Please select an item to remove.");
        }
    }

    private double calculateTotal() {
        return cartController.getTotalCost();
    }

}
