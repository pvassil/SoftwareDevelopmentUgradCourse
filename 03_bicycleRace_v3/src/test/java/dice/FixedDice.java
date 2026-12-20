package dice;

import java.util.Arrays;

/**
 * Test double: returns explicitly supplied values in order.
 * Fails immediately if the code requests an unexpected extra roll.
 * The test can also assert that all expected rolls were consumed.
 */
public final class FixedDice implements IDice {
    private final double[] values;
    private int next;

    public FixedDice(double... values) {
        this.values = Arrays.copyOf(values, values.length);
        for (double value : this.values) {
            if (!Double.isFinite(value) || value < 0 || value >= 1) {
                throw new IllegalArgumentException("Fixed dice values must be in [0, 1).");
            }
        }
    }

    @Override
    public double roll() {
        if (next == values.length) {
            throw new AssertionError("Unexpected dice roll #" + (next + 1));
        }
        return values[next++];
    }

    public int getRollCount() {
        return next;
    }

    public void assertExhausted() {
        if (next != values.length) {
            throw new AssertionError("Expected " + values.length + " rolls, but got " + next);
        }
    }
}
