package pedals;

/** Models the behavior of a bicycle's pedals. */
public interface IPedal {
    /**
     * Computes the increase in velocity for the given pedaling rate.
     * @param rate nonnegative pedaling rate
     * @return velocity increase
     */
    double getSpeed(double rate);

    /**
     * Performs one damage check.
     * @return whether the pedals fail this check
     */
    boolean reportIfBroken();
}
