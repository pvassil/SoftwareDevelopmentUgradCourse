package dom2app;

/**
 * Read-only view of a report entry for a single pizza type.
 * Exposes aggregate values without requiring clients to depend on the
 * concrete summary class.
 */
public interface PizzaTypeSummaryInterface {
    /** @return the pizza type represented by this summary */
    String getTypeName();

    /** @return the number of accepted orders for this pizza type */
    int getNumberOfOrders();

    /** @return the total number of pizzas ordered for this pizza type */
    int getNumberOfPizzas();

    /** @return the total revenue, in euros, for this pizza type */
    int getTotalRevenue();

    /** @return a textual representation of the summary values */
    String toString();
}
