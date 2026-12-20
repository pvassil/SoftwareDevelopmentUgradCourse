package bicycle;

import brakes.IBrakes;
import pedals.IPedal;
import java.util.Objects;

/** Implements bicycle-level business rules; owns the internal bicycle entity. */
public final class BicycleManager implements IBicycleManager {
    private static final double BRAKE_FAILURE_THRESHOLD = 0.7;
    private final Bicycle bicycle;

    // Creation is controlled by BicycleManagerFactory.
    BicycleManager(String name, double initialVelocity, IPedal pedal, IBrakes brakes) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Contestant name must not be blank.");
        }
        requireNonnegativeFinite(initialVelocity, "Initial velocity");
        bicycle = new Bicycle(name, initialVelocity,
                Objects.requireNonNull(pedal, "pedal"),
                Objects.requireNonNull(brakes, "brakes"));
    }

    @Override
    public String getName() { return bicycle.getName(); }

    @Override
    public double getVelocity() { return bicycle.getVelocity(); }

    @Override
    public double getTimeRun() { return bicycle.getTimeRun(); }

    @Override
    public BicycleState reset() {
        bicycle.setVelocity(bicycle.getInitialVelocity());
        bicycle.setTimeRun(0.0);
        return new BicycleState(getVelocity(), getTimeRun());
    }

    @Override
    public double setPedaling(double rate) {
        requireNonnegativeFinite(rate, "Pedaling rate");
        double updatedVelocity = getVelocity() + bicycle.getPedal().getSpeed(rate);
        requireNonnegativeFinite(updatedVelocity, "Updated velocity");
        bicycle.setVelocity(updatedVelocity);
        return getVelocity();
    }

    @Override
    public double setBraking(double force) {
        requireNonnegativeFinite(force, "Braking force");
        bicycle.setVelocity(Math.max(0, getVelocity() - bicycle.getBrakes().getSpeedReduction(force)));
        return getVelocity();
    }

    @Override
    public double computeTime(double distance) {
        requireNonnegativeFinite(distance, "Distance");
        if (distance > 0) {
            bicycle.setTimeRun(getTimeRun() + distance / getVelocity());
        }
        return getTimeRun();
    }

    @Override
    public DamageStatus checkDamage() {
        boolean brakesBroken = bicycle.getBrakes().reportIfBroken(BRAKE_FAILURE_THRESHOLD);
        boolean pedalBroken = bicycle.getPedal().reportIfBroken();
        if (brakesBroken && pedalBroken) {
            return DamageStatus.BOTH_BROKEN;
        }
        if (brakesBroken) {
            return DamageStatus.BRAKES_BROKEN;
        }
        if (pedalBroken) {
            return DamageStatus.PEDAL_BROKEN;
        }
        return DamageStatus.OK;
    }

    private static void requireNonnegativeFinite(double value, String parameter) {
        if (!Double.isFinite(value) || value < 0) {
            throw new IllegalArgumentException(parameter + " must be finite and nonnegative.");
        }
    }
}
