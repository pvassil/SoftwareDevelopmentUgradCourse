package dice;

/** Source of unit-interval values, independent of how those values are generated. */
@FunctionalInterface
public interface IDice {
    /**
     * Supplies the next value in the interval [0, 1).
     * @return the next unit-interval value
     */
    double roll();
}
