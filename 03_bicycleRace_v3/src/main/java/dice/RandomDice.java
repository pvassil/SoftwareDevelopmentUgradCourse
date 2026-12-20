package dice;

import java.util.Random;

/** The regular-operation implementation of the dice abstraction. */
public class RandomDice implements IDice {
    private final Random random = new Random();

    @Override
    public double roll() {
        return random.nextDouble();
    }
}
