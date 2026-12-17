package engine;

import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import dom.Order;
import dom.PizzaTypeSummary;
import dom2app.PizzaTypeSummaryInterface;

// Package-private: clients must use the factory and interface.
class PizzariaEngine implements PizzariaEngineInterface {
    private final List<Order> allOrders;

    public PizzariaEngine() {
        this.allOrders = new ArrayList<Order>();
    }

    @Override
    public boolean addOrder(String type, int qty) {
        Order order;
        try {
            order = new Order(type, qty);
        } catch (IllegalArgumentException e) {
            return false;
        }
        return this.allOrders.add(order);
    }

    /** Computes the common report, in order of first appearance of each type. */
    private Collection<PizzaTypeSummary> computeSummaries() {
        Map<String, PizzaTypeSummary> map = new LinkedHashMap<String, PizzaTypeSummary>();

        for (Order o : this.allOrders) {
            String type = o.getType();
            PizzaTypeSummary pts = map.get(type);
            if (pts == null) {
                pts = new PizzaTypeSummary(type, 1, o.getQuantity(), o.getOrderPrice());
                map.put(type, pts);
            } else {
                pts.setNumberOfOrders(Math.addExact(pts.getNumberOfOrders(), 1));
                pts.setNumberOfPizzas(Math.addExact(pts.getNumberOfPizzas(), o.getQuantity()));
                pts.setTotalRevenue(Math.addExact(pts.getTotalRevenue(), o.getOrderPrice()));
            }
        }
        return map.values();
    }

    @Override
    public List<String> produceConciseReport() {
        List<String> results = new ArrayList<String>();
        for (PizzaTypeSummary pts : computeSummaries()) {
            results.add(pts.toString());
        }
        return results;
    }

    @Override
    public Collection<PizzaTypeSummaryInterface> produceStructuredReport() {
        Collection<PizzaTypeSummaryInterface> results = new ArrayList<PizzaTypeSummaryInterface>();
        results.addAll(computeSummaries());
        return results;
    }

    /**
     * Package-private access for tests.
     * @return a defensive copy of the orders of the engine
     */
    List<Order> getAllOrders() {
        return new ArrayList<Order>(this.allOrders);
    }
}
