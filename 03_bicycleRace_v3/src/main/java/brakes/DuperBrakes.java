package brakes;

/** Stronger, failure-proof brakes. They never roll a die. */
public class DuperBrakes implements IBrakes {
    @Override
    public double getSpeedReduction(double force) {
        return 45 * force;
    }

    @Override
    public boolean reportIfBroken(double threshold) {
        return false;
    }
}
