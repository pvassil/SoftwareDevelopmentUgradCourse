package race.dto;

/** Component failures observed during one stage of the race. */
public enum StageDamage {
    OK, BRAKES_BROKEN, PEDAL_BROKEN, BOTH_BROKEN;

    public boolean isBroken() {
        return this != OK;
    }
}
