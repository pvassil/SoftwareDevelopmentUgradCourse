package app.swing.controller;

import app.reporting.RaceReportFormatter;
import race.dto.RegistrationResult;
import race.parameters.VehicleRegistrationParameters;
import race.port.IRace;

import java.util.Locale;

/** Adapts a fresh race to text operations without a UI toolkit. */
public final class AppController {
    private final IRace race;
    private final RaceReportFormatter formatter = new RaceReportFormatter();
    private int registeredBicycleCount;

    public AppController(IRace race) {
        this.race = race;
    }

    /**
     * @return a roster entry for the accepted registration
     * @throws IllegalArgumentException if the input is invalid
     */
    public String registerBicycle(String name, String pedalType, String brakeType, String initialVelocity) {
        double velocity;
        try {
            velocity = Double.parseDouble(initialVelocity.trim());
        } catch (NumberFormatException ex) {
            throw new IllegalArgumentException("Enter a numeric velocity, for example 50 or 12.5.", ex);
        }
        RegistrationResult result = race.registerVehicle(new VehicleRegistrationParameters(
                name.trim(), pedalType, brakeType, velocity));
        registeredBicycleCount = result.getTotalContestants();
        return String.format(Locale.ROOT, "%d. %s | %s | %s | %.2f",
                registeredBicycleCount, result.getName(), result.getPedalType(),
                result.getBrakeType(), result.getInitialVelocity());
    }

    public int getRegisteredBicycleCount() {
        return registeredBicycleCount;
    }

    public String runRace() {
        return formatter.format(race.runRace());
    }
}
