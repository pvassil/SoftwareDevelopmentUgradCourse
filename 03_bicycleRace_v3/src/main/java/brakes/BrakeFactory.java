package brakes;

import dice.IDice;
import dice.RandomDice;
import java.util.Objects;

/** Creates brakes behind their interface; the dice is passed only where needed. */
public class BrakeFactory {
    private final IDice dice;

    public BrakeFactory() {
        this(new RandomDice());
    }

    public BrakeFactory(IDice dice) {
        this.dice = Objects.requireNonNull(dice, "dice");
    }

    /** @throws IllegalArgumentException for an unknown brake type */
    public IBrakes constructBrake(String type) {
        if ("NiceBrakes".equals(type)) {
            return new NiceBrakes(dice);
        }
        if ("DuperBrakes".equals(type)) {
            return new DuperBrakes();
        }
        throw new IllegalArgumentException("Unknown brake type: " + type);
    }
}
