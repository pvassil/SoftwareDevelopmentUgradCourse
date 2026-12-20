package bicycle;

/** Result of one damage check; reporting this value performs no further checks. */
public enum DamageStatus {
    OK,
    BRAKES_BROKEN,
    PEDAL_BROKEN,
    BOTH_BROKEN;

    /** @return whether at least one component failed */
    public boolean isBroken() {
        return this != OK;
    }
}
