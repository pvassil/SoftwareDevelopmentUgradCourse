package race.service;

import bicycle.BicycleManagerFactory;
import bicycle.DamageStatus;
import bicycle.IBicycleManager;
import dice.IDice;
import race.dto.RaceResult;
import race.dto.RegistrationResult;
import race.dto.StageDamage;
import race.dto.StageResult;
import race.parameters.VehicleRegistrationParameters;
import race.port.IRace;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/** Orchestrates the four-part race, delegating bicycle rules to IBicycleManager. */
public final class RaceWithStagesService implements IRace {
    private static final int TOTAL_PARTS = 4;
    private static final double PART_DISTANCE = 2000;
    private static final double MAX_PEDALING_RATE = 40;
    private static final double MAX_BRAKING_FORCE = 30;

    private final IDice dice;
    private final BicycleManagerFactory bicycleFactory;
    private final List<IBicycleManager> contestants = new ArrayList<>();

    public RaceWithStagesService(IDice dice) {
        this.dice = Objects.requireNonNull(dice, "dice");
        this.bicycleFactory = new BicycleManagerFactory(dice);
    }

    @Override
    public RegistrationResult registerVehicle(VehicleRegistrationParameters parameters) {
        if (parameters == null) {
            throw new IllegalArgumentException("Registration parameters are required.");
        }
        IBicycleManager contestant = bicycleFactory.createBicycleManager(
                parameters.getPedalType(), parameters.getBrakeType(),
                parameters.getName(), parameters.getInitialVelocity());
        contestants.add(contestant);
        return new RegistrationResult(contestant.getName(), parameters.getPedalType(),
                parameters.getBrakeType(), contestant.getVelocity(), contestants.size());
    }

    @Override
    public RaceResult runRace() {
        // Registered bicycles survive between races; damage eliminates them only
        // from the active contestants of the current race.
        List<IBicycleManager> active = new ArrayList<>(contestants);
        for (IBicycleManager contestant : active) {
            contestant.reset();
        }

        List<StageResult> observations = new ArrayList<>();
        StageResult winner = null;

        for (int part = 1; part <= TOTAL_PARTS; part++) {
            List<IBicycleManager> survivors = new ArrayList<>();
            for (IBicycleManager contestant : active) {
                StageResult result = runPart(part, contestant);
                observations.add(result);

                if (!result.getDamageStatus().isBroken()) {
                    survivors.add(contestant);
                    // Only finite-time finishers are eligible. On an exact tie,
                    // the earlier registered contestant wins (strict comparison).
                    if (part == TOTAL_PARTS && Double.isFinite(result.getTotalTime())
                            && (winner == null || result.getTotalTime() < winner.getTotalTime())) {
                        winner = result;
                    }
                }
            }
            active = survivors;
        }
        return new RaceResult(observations, winner);
    }

    private StageResult runPart(int part, IBicycleManager contestant) {
        double rate = MAX_PEDALING_RATE * dice.roll();
        contestant.setPedaling(rate);
        double force = MAX_BRAKING_FORCE * dice.roll();
        double velocity = contestant.setBraking(force);
        double totalTime = contestant.computeTime(PART_DISTANCE);
        // Exactly one damage check per component. The result is reused by both
        // the elimination rule and the diagnostic output.
        DamageStatus damage = contestant.checkDamage();
        return new StageResult(part, contestant.getName(), rate, force,
                velocity, totalTime, toStageDamage(damage));
    }

    private static StageDamage toStageDamage(DamageStatus damage) {
        switch (damage) {
            case OK: return StageDamage.OK;
            case BRAKES_BROKEN: return StageDamage.BRAKES_BROKEN;
            case PEDAL_BROKEN: return StageDamage.PEDAL_BROKEN;
            case BOTH_BROKEN: return StageDamage.BOTH_BROKEN;
            default: throw new IllegalStateException("Unmapped damage status: " + damage);
        }
    }
}
