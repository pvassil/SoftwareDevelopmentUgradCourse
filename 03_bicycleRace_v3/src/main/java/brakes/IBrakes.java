package brakes;

/** Models the behavior of a bicycle's brakes. */
public interface IBrakes {
    /**
     * Computes the reduction in velocity for the given braking force.
     * @param force nonnegative braking force
     * @return velocity reduction
     */
    double getSpeedReduction(double force);

    /**
     * Performs one damage check.
     * @param threshold failure threshold in [0, 1]; ignored by failure-proof brakes
     * @return whether the brakes fail this check
     */
    boolean reportIfBroken(double threshold);
}
