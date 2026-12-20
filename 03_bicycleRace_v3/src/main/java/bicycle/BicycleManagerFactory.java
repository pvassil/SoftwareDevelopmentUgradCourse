package bicycle;

import brakes.BrakeFactory;
import pedals.PedalFactory;
import dice.IDice;
import dice.RandomDice;
import java.util.Objects;

/** Composition point: assembles a bicycle manager and its component strategies. */
public class BicycleManagerFactory {
    private final PedalFactory pedalFactory;
    private final BrakeFactory brakeFactory;

    /** Wires ordinary random operation. */
    public BicycleManagerFactory() {
        this(new RandomDice());
    }

    /** Wires an externally supplied dice (e.g., deterministic values for testing). */
    public BicycleManagerFactory(IDice dice) {
        Objects.requireNonNull(dice, "dice");
        pedalFactory = new PedalFactory(dice);
        brakeFactory = new BrakeFactory(dice);
    }

    /**
     * Assembles a bicycle manager without exposing its concrete class.
     * @param pedalType SimplePedal or ZuperPedal
     * @param brakeType NiceBrakes or DuperBrakes
     * @param name contestant name
     * @param initialVelocity finite, nonnegative initial velocity
     * @return the constructed business abstraction
     * @throws IllegalArgumentException for invalid arguments
     */
    public IBicycleManager createBicycleManager(String pedalType, String brakeType,
                                                 String name, double initialVelocity) {
        return new BicycleManager(name, initialVelocity,
                pedalFactory.constructPedal(pedalType),
                brakeFactory.constructBrake(brakeType));
    }
}
