package bicycle;

import brakes.IBrakes;
import pedals.IPedal;

/** Internal state of a single bicycle. Not part of the public business API. */
final class Bicycle {
    private final String name;
    private final double initialVelocity;
    private final IPedal pedal;
    private final IBrakes brakes;
    private double velocity;
    private double timeRun;

    Bicycle(String name, double initialVelocity, IPedal pedal, IBrakes brakes) {
        this.name = name;
        this.initialVelocity = Math.max(0.0, initialVelocity);
        this.pedal = pedal;
        this.brakes = brakes;
        this.velocity = this.initialVelocity;
        this.timeRun = 0.0;
    }

    String getName() { return name; }
    double getInitialVelocity() { return initialVelocity; }
    IPedal getPedal() { return pedal; }
    IBrakes getBrakes() { return brakes; }
    double getVelocity() { return velocity; }
    double getTimeRun() { return timeRun; }
    void setVelocity(double velocity) { this.velocity = velocity; }
    void setTimeRun(double timeRun) { this.timeRun = timeRun; }
}
