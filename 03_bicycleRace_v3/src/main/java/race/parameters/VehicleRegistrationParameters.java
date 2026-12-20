package race.parameters;

/** Requested contestant and equipment. Registration validates the configuration. */
public final class VehicleRegistrationParameters {
    private final String name;
    private final String pedalType;
    private final String brakeType;
    private final double initialVelocity;

    public VehicleRegistrationParameters(String name, String pedalType, String brakeType,
            double initialVelocity) {
        this.name = name;
        this.pedalType = pedalType;
        this.brakeType = brakeType;
        this.initialVelocity = initialVelocity;
    }

    public String getName() { return name; }
    public String getPedalType() { return pedalType; }
    public String getBrakeType() { return brakeType; }
    public double getInitialVelocity() { return initialVelocity; }
}
