package domain;

import static org.junit.Assert.assertEquals;
import org.junit.Test;

public class ValuePairTest {
	@Test
	public void keepsPositionTimeAndMeasurementSeparate() {
		ValuePair point = new ValuePair(3, 10.5, -2.25);
		assertEquals(3, point.getPos());
		assertEquals(10.5, point.getX(), 0.0);
		assertEquals(-2.25, point.getY(), 0.0);
	}
}
