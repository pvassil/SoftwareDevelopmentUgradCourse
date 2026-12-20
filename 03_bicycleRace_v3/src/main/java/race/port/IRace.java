package race.port;

import race.dto.RaceResult;
import race.dto.RegistrationResult;
import race.parameters.VehicleRegistrationParameters;

/** Inbound port for a race with a persistent roster of contestants. */
public interface IRace {
    /**
     * Registers a bicycle for subsequent races.
     * @param parameters name, pedal type, brake type and initial velocity
     * @return accepted configuration and new contestant count
     * @throws IllegalArgumentException if the configuration is invalid
     */
    RegistrationResult registerVehicle(VehicleRegistrationParameters parameters);

    /**
     * Runs a fresh four-part race using all registered contestants.
     * @return the immutable diagnostics and optional winner
     */
    RaceResult runRace();
}
