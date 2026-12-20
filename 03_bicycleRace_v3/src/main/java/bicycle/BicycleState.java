package bicycle;

/** Immutable snapshot of velocity and accumulated travel time. */
public final class BicycleState {
    private final double velocity;
    private final double timeRun;

    BicycleState(double velocity, double timeRun) {
        this.velocity = velocity;
        this.timeRun = timeRun;
    }

    public double getVelocity() { return velocity; }
    public double getTimeRun() { return timeRun; }
}
