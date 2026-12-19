package domain;

import static org.junit.Assert.*;

import org.junit.Test;

public class TimeSeriesTest {

	@Test
	public final void testAddValueHappy() {
		TimeSeries timeseries = new TimeSeries();
		ValuePair vp1 = new ValuePair(1,1,1); timeseries.addValue(vp1);
		ValuePair vp2 = new ValuePair(2,2,2); timeseries.addValue(vp2);
		
		int expectedValue = 2;
		int actualValue = timeseries.getValues().size();
		assertEquals(expectedValue, actualValue);
	}

	@Test
	public final void testAddValueNullPair() {
		TimeSeries timeseries = new TimeSeries();
		ValuePair vp1 = new ValuePair(1,1,1); timeseries.addValue(vp1);
		ValuePair vp2 = null; timeseries.addValue(vp2);
		
		int expectedValue = 1;
		int actualValue = timeseries.getValues().size();
		assertEquals(expectedValue, actualValue);
	}

	@Test
	public void addValueReturnsSizeOrMinusOne() {
		TimeSeries timeseries = new TimeSeries();
		assertEquals(1, timeseries.addValue(new ValuePair(1, 2, 3)));
		assertEquals(-1, timeseries.addValue(null));
		assertEquals(2, timeseries.addValue(new ValuePair(2, 4, 6)));
	}

	@Test
	public void reportListsMeasurementsInOrder() {
		TimeSeries timeseries = new TimeSeries();
		timeseries.addValue(new ValuePair(1, 2.5, 3));
		timeseries.addValue(new ValuePair(2, 4, -6));
		assertTrue(timeseries.consoleVerticalReport().contains("1\t2.5\t3.0\n2\t4.0\t-6.0\n"));
	}
}
