package dom;

import static org.junit.Assert.*;

import org.junit.Test;

public class OrderTest {

	@Test
	public final void testGetOrderPrice() {
		Order newOrder = new Order("super", 10);
		int actualPrice = newOrder.getOrderPrice();
		int expectedPrice = 100;
		assertEquals(expectedPrice, actualPrice);
	}

    @Test(expected = IllegalArgumentException.class)
    public void testEmptyType() { new Order("", 2); }
    @Test(expected = IllegalArgumentException.class)
    public void testNullType() { new Order(null, 2); }
    @Test(expected = IllegalArgumentException.class)
    public void testUnknownType() { new Order("unknown", 2); }
    @Test(expected = IllegalArgumentException.class)
    public void testZeroQuantity() { new Order("super", 0); }
    @Test(expected = IllegalArgumentException.class)
    public void testNegativeQuantity() { new Order("duper", -2); }
    @Test(expected = IllegalArgumentException.class)
    public void testPriceOverflow() { new Order("super", Integer.MAX_VALUE); }
}
