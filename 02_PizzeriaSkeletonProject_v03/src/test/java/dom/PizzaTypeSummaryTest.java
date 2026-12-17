package dom;

import static org.junit.Assert.*;

import org.junit.Test;

public class PizzaTypeSummaryTest {

	@Test
	public final void testPizzaTypeSummaryHappy() {
		PizzaTypeSummary pts = new PizzaTypeSummary("super", 2, 10, 100);
		assertEquals("super", pts.getTypeName());
		assertEquals(2, pts.getNumberOfOrders());
		assertEquals(10, pts.getNumberOfPizzas());
	}

	@SuppressWarnings("unused")
	@Test(expected = IllegalArgumentException.class)
	public final void testPizzaTypeSummaryNoType() {
		PizzaTypeSummary pts = new PizzaTypeSummary("", 2, 10, 100);
	}
	
	@SuppressWarnings("unused")
	@Test(expected = IllegalArgumentException.class)
	public final void testPizzaTypeSummaryNegative() {
		PizzaTypeSummary pts = new PizzaTypeSummary("negative", -2, 10, 100);
	}
	
    @Test(expected = IllegalArgumentException.class)
    public void testNullType() { new PizzaTypeSummary(null, 2, 10, 100); }

    @Test(expected = IllegalArgumentException.class)
    public void testBlankType() { new PizzaTypeSummary("  ", 2, 10, 100); }
}
