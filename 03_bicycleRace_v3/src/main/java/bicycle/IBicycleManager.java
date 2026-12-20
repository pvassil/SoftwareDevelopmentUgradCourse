package bicycle;

/** Business boundary for managing one assembled bicycle during a race. */
public interface IBicycleManager {
    /** @return the contestant's name */
    String getName();

    /** @return current velocity */
    double getVelocity();

    /** @return accumulated travel time (infinite if a part could not be completed) */
    double getTimeRun();

    /**
     * Restores the initial velocity and clears accumulated time.
     * @return a snapshot of the restored state
     */
    BicycleState reset();

    /**
     * Increases velocity according to the installed pedals.
     * @param rate finite, nonnegative pedaling rate
     * @return updated velocity
     */
    double setPedaling(double rate);

    /**
     * Decreases velocity according to the installed brakes, with a lower bound of zero.
     * @param force finite, nonnegative braking force
     * @return updated velocity
     */
    double setBraking(double force);

    /**
     * Adds distance / velocity to total travel time. A positive distance at zero
     * velocity results in infinite travel time; a zero distance adds nothing.
     * @param distance finite, nonnegative distance
     * @return updated accumulated travel time
     */
    double computeTime(double distance);

    /**
     * Checks each installed component once (brakes first, then pedals).
     * @return the observed damage status
     */
    DamageStatus checkDamage();
}
