package pedals;

import dice.IDice;
import java.util.Objects;

/** Ordinary pedals, with the original 0.6 failure threshold. */
public class SimplePedal implements IPedal {
    private final IDice dice;

    public SimplePedal(IDice dice) {
        this.dice = Objects.requireNonNull(dice, "dice");
    }

    @Override
    public double getSpeed(double rate) {
        return 35 * rate;
    }

    @Override
    public boolean reportIfBroken() {
        return dice.roll() <= 0.6;
    }
}
