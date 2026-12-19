package domain;

import static org.junit.Assert.*;
import org.junit.Test;

public class PhaseTest {
	@Test
	public void flatPhaseCanBreakInEitherDirection() {
		Phase phase = new Phase(new ValuePair(1, 1, 10), "NoTrend");
		ValuePair equal = new ValuePair(2, 2, 10);
		assertTrue(phase.checkIfAppendable(equal));
		phase.appendValuePair(equal);

		ValuePair higher = new ValuePair(3, 3, 11);
		ValuePair lower = new ValuePair(3, 3, 9);
		assertFalse(phase.checkIfAppendable(higher));
		assertEquals("Up", phase.decideNewTrend(higher));
		assertFalse(phase.checkIfAppendable(lower));
		assertEquals("Down", phase.decideNewTrend(lower));
	}

	@Test
	public void risingPhaseComparesWithLastMeasurement() {
		Phase phase = new Phase(new ValuePair(1, 1, 5), "NoTrend");
		ValuePair peak = new ValuePair(2, 2, 10);
		assertTrue(phase.checkIfAppendable(peak));
		phase.appendValuePair(peak);
		assertTrue(phase.checkIfAppendable(new ValuePair(3, 3, 10)));
		ValuePair lower = new ValuePair(3, 3, 8);
		assertFalse(phase.checkIfAppendable(lower));
		assertEquals("Down", phase.decideNewTrend(lower));
	}

	@Test
	public void fallingPhaseAcceptsEqualValuesAndRejectsRises() {
		Phase phase = new Phase(new ValuePair(1, 1, 10), "NoTrend");
		ValuePair low = new ValuePair(2, 2, 5);
		assertTrue(phase.checkIfAppendable(low));
		phase.appendValuePair(low);
		assertTrue(phase.checkIfAppendable(new ValuePair(3, 3, 5)));
		ValuePair higher = new ValuePair(3, 3, 8);
		assertFalse(phase.checkIfAppendable(higher));
		assertEquals("Up", phase.decideNewTrend(higher));
	}

	@Test
	public void nullPointIsNotAppendable() {
		Phase phase = new Phase(new ValuePair(1, 1, 10), "NoTrend");
		assertFalse(phase.checkIfAppendable(null));
	}

	@Test(expected = IllegalArgumentException.class)
	public void cannotAppendNullPoint() {
		Phase phase = new Phase(new ValuePair(1, 1, 10), "NoTrend");
		phase.appendValuePair(null);
	}
}