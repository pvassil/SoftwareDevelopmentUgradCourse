package pedals;

import dice.IDice;
import dice.RandomDice;
import java.util.Objects;

/** Creates pedals behind their interface; the dice is passed only where needed. */
public class PedalFactory {
    private final IDice dice;

    public PedalFactory() {
        this(new RandomDice());
    }

    public PedalFactory(IDice dice) {
        this.dice = Objects.requireNonNull(dice, "dice");
    }

    /** @throws IllegalArgumentException for an unknown pedal type */
    public IPedal constructPedal(String type) {
        if ("SimplePedal".equals(type)) {
            return new SimplePedal(dice);
        }
        if ("ZuperPedal".equals(type)) {
            return new ZuperPedal();
        }
        throw new IllegalArgumentException("Unknown pedal type: " + type);
    }
}
