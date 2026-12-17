package dom;

/** An immutable, valid pizza order. */
public final class Order {
    public static final int UNIT_PRICE = 10;
    private final String type;
    private final int quantity;

    /**
     * Creates an order.
     * @param type pizza type (super or duper)
     * @param quantity strictly positive number of pizzas
     * @throws IllegalArgumentException if the type or quantity is invalid
     */
    public Order(String type, int quantity) {
        if (!"super".equals(type) && !"duper".equals(type)) {
            throw new IllegalArgumentException("Invalid pizza type: " + type);
        }
        if (quantity <= 0 || quantity > Integer.MAX_VALUE / UNIT_PRICE) {
            throw new IllegalArgumentException("Invalid quantity: " + quantity);
        }
        this.type = type;
        this.quantity = quantity;
    }

    public String getType() { return type; }
    public int getQuantity() { return quantity; }
    public int getOrderPrice() { return UNIT_PRICE * quantity; }
}
