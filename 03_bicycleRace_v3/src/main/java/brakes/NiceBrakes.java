package brakes;

import dice.IDice;
import java.util.Objects;

/** Ordinary brakes; their damage check depends on the injected dice. */
public class NiceBrakes implements IBrakes {
    private final IDice dice;

    public NiceBrakes(IDice dice) {
        this.dice = Objects.requireNonNull(dice, "dice");
    }

    @Override
    public double getSpeedReduction(double force) {
        return 35 * force;
    }

    @Override
    public boolean reportIfBroken(double threshold) {
        if (!Double.isFinite(threshold) || threshold < 0 || threshold > 1) {
            throw new IllegalArgumentException("Threshold must be between 0 and 1.");
        }
        // Keep the original inclusive failure comparison.
        return dice.roll() <= threshold;
    }
}
