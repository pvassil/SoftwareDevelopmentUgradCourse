package gui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;

import bookstore.Item;
import bookstore.ItemFactory;
import bookstore.ItemManager;


public class GuiSwing {

    private ItemManager bookshopItemManager = new ItemManager(); 
    private ItemFactory itemFactory = new ItemFactory();
    private CartController cartController = new CartController(); 
    private JFrame frame;
    private JTable table;
    private DefaultTableModel tableModel;

    public GuiSwing() {
        populateCatalog();
        initUI();
    }

    private void populateCatalog() {
        // Hardcoded catalog, not user-editable
        Item item = itemFactory.createBook("Discours de la methode", 50.00, "Rene Descartes", 1637, 0, 0);
        bookshopItemManager.addItem(item);

        item = itemFactory.createBook("The Meditations", 30.00, "Marcus Aurelius", 180, 1, 1);
        bookshopItemManager.addItem(item);

        item = itemFactory.createBook("The Bacchae", 30.00, "Euripides", -405, 1, 2);
        bookshopItemManager.addItem(item);

        item = itemFactory.createBook("The Trojan Women", 40.00, "Euripides", -415, 0, 3);
        bookshopItemManager.addItem(item);

        item = itemFactory.createCD("Piece of Mind", 10.0, "Iron Maiden", 4.0, 4);
        bookshopItemManager.addItem(item);

        item = itemFactory.createCD("Matter of Life and Death", 12.0, "Iron Maiden", 2.0, 5);
        bookshopItemManager.addItem(item);

        item = itemFactory.createCD("Perfect Strangers", 12.00, "Deep Purple", 1.0, 6);
        bookshopItemManager.addItem(item);
    }

    private void initUI() {
        frame = new JFrame("BooksAndMusic");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(640, 400);
        frame.setResizable(false);

        // Table for catalog items
        tableModel = new DefaultTableModel(new Object[]{"ID", "Item", "Price"}, 0);
        for (Item item : bookshopItemManager.getAllItems()) {
            tableModel.addRow(new Object[]{item.getId(), item.getTitle(), item.getFinalPrice()});
        }

        table = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(table);

        // Buttons
        JButton addItemButton = new JButton("Add Item to Cart");
        addItemButton.addActionListener((ActionEvent e) -> addSelectedToCart());

        JButton cartButton = new JButton("Cart");
        cartButton.addActionListener((ActionEvent e) -> showCart());

        // Bottom panel
        JPanel buttonPanel = new JPanel(new BorderLayout());
        buttonPanel.add(addItemButton, BorderLayout.WEST);
        buttonPanel.add(cartButton, BorderLayout.EAST);

        // Layout
        frame.setLayout(new BorderLayout());
        frame.add(scrollPane, BorderLayout.CENTER);
        frame.add(buttonPanel, BorderLayout.SOUTH);

        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    private void addSelectedToCart() {
        int selectedRow = table.getSelectedRow();
        if (selectedRow >= 0) {
            Item selectedItem = bookshopItemManager.getAllItems().get(selectedRow);
            cartController.addItem(selectedItem); // now through controller
            JOptionPane.showMessageDialog(frame, selectedItem.getTitle() + " added to cart!");
        } else {
            JOptionPane.showMessageDialog(frame, "Please select an item first.");
        }
    }

    private void showCart() {
        new CartViewerSwing(frame, cartController);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(GuiSwing::new);
    }
}
