package engine;

import static org.junit.Assert.*;

import java.util.List;
import java.util.Iterator;
import dom2app.PizzaTypeSummaryInterface;

import org.junit.Test;

import dom.Order;

public class PizzariaEngineTest {

	@Test
	public final void testAddOrderHappy() {
		PizzariaEngine engine = new PizzariaEngine();
		String type =""; int qty = 0;
		
		type = "super"; qty = 12;
		engine.addOrder(type, qty);
		type = "duper"; qty = 1;
		engine.addOrder(type, qty);
		type = "super"; qty = 1;
		engine.addOrder(type, qty);
		type = "super"; qty = 2;
		engine.addOrder(type, qty);
		type = "duper"; qty = 2;
		engine.addOrder(type, qty);

		List<Order> currentOrders = engine.getAllOrders();
		int expectedSize = 5;
		int actualSize = currentOrders.size();
		assertEquals(expectedSize, actualSize);
		
		Order randomOrder = currentOrders.get(3);
		assertEquals(2, randomOrder.getQuantity());
		assertEquals("super", randomOrder.getType());
	}

	@Test
	public final void testAddOrderRainy() {
		PizzariaEngine engine = new PizzariaEngine();
		String type =""; int qty = 0;
		
		type = "super"; qty = 12;
		engine.addOrder(type, qty);
		type = "duper"; qty = 1;
		engine.addOrder(type, qty);
		type = "super"; qty = 1;
		engine.addOrder(type, qty);
		type = "super"; qty = 2;
		engine.addOrder(type, qty);
		type = "duper"; qty = 2;
		engine.addOrder(type, qty);
		type = "duper"; qty = -2;
		engine.addOrder(type, qty);
		type = ""; qty = 2;
		engine.addOrder(type, qty);
		
		List<Order> currentOrders = engine.getAllOrders();
		// Only the five valid orders should be stored.
		int expectedSize = 5;		
		int actualSize = currentOrders.size();
		assertEquals(expectedSize, actualSize);
		
		Order randomOrder = currentOrders.get(4);
		assertEquals(2, randomOrder.getQuantity());
		assertEquals("duper", randomOrder.getType());
	}
	
	
	@Test
	public final void testProduceReport() {
		PizzariaEngine engine = new PizzariaEngine();
		String type =""; int qty = 0;
		
		type = "super"; qty = 12;
		engine.addOrder(type, qty);
		type = "duper"; qty = 1;
		engine.addOrder(type, qty);
		type = "super"; qty = 1;
		engine.addOrder(type, qty);
		type = "super"; qty = 2;
		engine.addOrder(type, qty);
		type = "duper"; qty = 2;
		engine.addOrder(type, qty);
		
		List<String> results = engine.produceConciseReport();
		assertEquals("PizzaTypeSummary [getTypeName()=super, getNumberOfOrders()=3, getNumberOfPizzas()=15, getTotalRevenue()=150]", results.get(0).trim());
		assertEquals("PizzaTypeSummary [getTypeName()=duper, getNumberOfOrders()=2, getNumberOfPizzas()=3, getTotalRevenue()=30]", results.get(1).trim());
	}

    @Test
    public void testInvalidOrdersAreNotStored() {
        PizzariaEngine engine = new PizzariaEngine();
        assertTrue(engine.addOrder("super", 2));
        assertFalse(engine.addOrder("", 2));
        assertFalse(engine.addOrder(null, 2));
        assertFalse(engine.addOrder("unknown", 2));
        assertFalse(engine.addOrder("super", 0));
        assertFalse(engine.addOrder("duper", -2));
        assertFalse(engine.addOrder("super", Integer.MAX_VALUE));
        assertEquals(1, engine.getAllOrders().size());
        assertEquals(1, engine.produceStructuredReport().size());
    }

    @Test
    public void testStructuredReport() {
        PizzariaEngineInterface engine = new PizzariaEngineFactory().createPizzariaEngine();
        engine.addOrder("duper", 2);
        engine.addOrder("super", 3);
        engine.addOrder("duper", 4);
        assertFalse(engine.addOrder("", 10));
        Iterator<PizzaTypeSummaryInterface> it = engine.produceStructuredReport().iterator();
        PizzaTypeSummaryInterface first = it.next();
        assertEquals("duper", first.getTypeName());
        assertEquals(2, first.getNumberOfOrders());
        assertEquals(6, first.getNumberOfPizzas());
        assertEquals(60, first.getTotalRevenue());
        PizzaTypeSummaryInterface second = it.next();
        assertEquals("super", second.getTypeName());
        assertEquals(1, second.getNumberOfOrders());
        assertEquals(3, second.getNumberOfPizzas());
        assertEquals(30, second.getTotalRevenue());
        assertFalse(it.hasNext());
        assertEquals(first.toString(), engine.produceConciseReport().get(0));
        assertEquals(second.toString(), engine.produceConciseReport().get(1));
    }

    @Test
    public void testEmptyReports() {
        PizzariaEngineInterface engine = new PizzariaEngineFactory().createPizzariaEngine();
        assertTrue(engine.produceConciseReport().isEmpty());
        assertTrue(engine.produceStructuredReport().isEmpty());
    }

    @Test(expected = ArithmeticException.class)
    public void testAggregateOverflow() {
        PizzariaEngine engine = new PizzariaEngine();
        assertTrue(engine.addOrder("super", Integer.MAX_VALUE / Order.UNIT_PRICE));
        assertTrue(engine.addOrder("super", 1));
        engine.produceStructuredReport();
    }
}
