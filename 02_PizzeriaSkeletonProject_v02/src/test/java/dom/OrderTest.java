package dom;

import static org.junit.Assert.*;

import org.junit.Test;

public class OrderTest {

	@Test
	public final void testGetOrderPrice() {
		Order newOrder = new Order("testType", 10);
		int actualPrice = newOrder.getOrderPrice();
		int expectedPrice = 100;
		assertEquals(expectedPrice, actualPrice);
	}

}
