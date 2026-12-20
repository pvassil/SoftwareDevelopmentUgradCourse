package race.dto;

/** Accepted configuration and contestant count at the time of registration. */
public final class RegistrationResult {
    private final String name;
    private final String pedalType;
    private final String brakeType;
    private final double initialVelocity;
    private final int totalContestants;

    public RegistrationResult(String name, String pedalType, String brakeType,
            double initialVelocity, int totalContestants) {
        this.name = name;
        this.pedalType = pedalType;
        this.brakeType = brakeType;
        this.initialVelocity = initialVelocity;
        this.totalContestants = totalContestants;
    }

    public String getName() { return name; }
    public String getPedalType() { return pedalType; }
    public String getBrakeType() { return brakeType; }
    public double getInitialVelocity() { return initialVelocity; }
    public int getTotalContestants() { return totalContestants; }
}
