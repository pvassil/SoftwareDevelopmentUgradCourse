package dice;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class DiceTest {
    @Test
    void fixedDiceReturnsValuesInOrderAndRejectsExtraRoll() {
        FixedDice dice = new FixedDice(0.0, 0.9);
        assertEquals(0.0, dice.roll());
        assertEquals(0.9, dice.roll());
        assertEquals(2, dice.getRollCount());
        dice.assertExhausted();
        assertThrows(AssertionError.class, dice::roll);
    }

    @Test
    void fixedDiceDetectsMissingRolls() {
        FixedDice dice = new FixedDice(0.2, 0.4);
        dice.roll();
        assertThrows(AssertionError.class, dice::assertExhausted);
    }

    @Test
    void fixedDiceRejectsInvalidValues() {
        for (double value : new double[]{-0.1, 1.0, Double.NaN, Double.POSITIVE_INFINITY}) {
            assertThrows(IllegalArgumentException.class, () -> new FixedDice(value));
        }
    }

    @Test
    void randomDiceAlwaysReturnsAUnitIntervalValue() {
        IDice dice = new RandomDice();
        for (int i = 0; i < 100; i++) {
            double value = dice.roll();
            assertTrue(value >= 0.0 && value < 1.0);
        }
    }
}
