package gui;

import bookstore.Item;
import bookstore.ShoppingCart;
import java.util.List;

public class CartController {

    private final ShoppingCart cart;

    public CartController() {
        this.cart = new ShoppingCart(); // ensure ShoppingCart initializes its internal list
    }

    // Add item
    public void addItem(Item item) {
        if (item != null) {
            cart.addItem(item);
        }
    }

    // Get items (read-only)
    public List<Item> getItems() {
        return cart.getItems();
    }

    // Get total cost (delegates to ShoppingCart)
    public float getTotalCost() {
        return cart.getTotalCost();
    }

    public void removeItemById(int id) {
        cart.getItems().removeIf(item -> item.getId() == id);
    }
}
