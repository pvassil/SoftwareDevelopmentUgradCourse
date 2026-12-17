package engine;

import java.util.Collection;
import java.util.List;
import dom2app.PizzaTypeSummaryInterface;

/**
 * Public contract of the pizzeria back-end. Manages pizza orders and provides
 * two representations of the same per-type aggregate report.
 * Obtain an instance through {@link PizzariaEngineFactory}.
 */
public interface PizzariaEngineInterface {
    /**
     * Adds an order to the system. Invalid orders do not change its state.
     * @param type pizza type (case-sensitive: super or duper)
     * @param qty positive number of pizzas, with total order price fitting in an int
     * @return true if the order was added; false if its parameters were invalid
     */
    boolean addOrder(String type, int qty);

    /**
     * Produces one textual summary per ordered pizza type, containing its
     * number of orders, number of pizzas and total revenue.
     * @return a new list of summaries, in order of first appearance of each type;
     *         an empty list if no orders exist
     * @throws ArithmeticException if an aggregate exceeds the int range
     */
    List<String> produceConciseReport();

    /**
     * Produces the same aggregates as {@link #produceConciseReport()}, as
     * objects exposed through the summary interface rather than as text.
     * @return a new collection of independent summaries, in order of first
     *         appearance of each type; an empty collection if no orders exist
     * @throws ArithmeticException if an aggregate exceeds the int range
     */
    Collection<PizzaTypeSummaryInterface> produceStructuredReport();
}
