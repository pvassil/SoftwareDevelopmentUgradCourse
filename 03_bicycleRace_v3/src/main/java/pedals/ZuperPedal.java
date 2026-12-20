package pedals;

/** High-performance, failure-proof pedals. They never roll a die. */
public class ZuperPedal implements IPedal {
    @Override
    public double getSpeed(double rate) {
        return 45 * rate + 650;
    }

    @Override
    public boolean reportIfBroken() {
        return false;
    }
}
