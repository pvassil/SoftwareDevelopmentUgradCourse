package race;

import dice.FixedDice;
import org.junit.jupiter.api.Test;
import race.dto.RaceResult;
import race.dto.RegistrationResult;
import race.dto.StageDamage;
import race.dto.StageResult;
import race.init.RaceTypeFactory;
import race.parameters.VehicleRegistrationParameters;
import race.port.IRace;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class RaceWithStagesTest {
    private static final double DELTA = 1e-9;

    @Test
    void registrationReportsAcceptedConfigurationAndCount() {
        IRace race = new RaceTypeFactory().createRaceWithStages(new FixedDice());
        RegistrationResult first = race.registerVehicle(
                new VehicleRegistrationParameters("Alex", "SimplePedal", "DuperBrakes", 42));
        RegistrationResult second = race.registerVehicle(
                new VehicleRegistrationParameters("Zoe", "ZuperPedal", "NiceBrakes", 60));

        assertEquals("Alex", first.getName());
        assertEquals("SimplePedal", first.getPedalType());
        assertEquals("DuperBrakes", first.getBrakeType());
        assertEquals(42, first.getInitialVelocity(), DELTA);
        assertEquals(1, first.getTotalContestants());
        assertEquals(2, second.getTotalContestants());
    }

    @Test
    void pedalFailureIsReportedThroughThePort() {
        FixedDice dice = new FixedDice(.5, .5, .9, .1);
        IRace race = new RaceTypeFactory().createRaceWithStages(dice);
        race.registerVehicle(new VehicleRegistrationParameters("Alex", "SimplePedal", "NiceBrakes", 50));
        RaceResult result = race.runRace();
        assertEquals(StageDamage.PEDAL_BROKEN, result.getStageResults().get(0).getDamageStatus());
        assertFalse(result.getWinner().isPresent());
        dice.assertExhausted();
    }

    @Test
    void emptyRaceHasNoWinnerAndDoesNotRoll() {
        FixedDice dice = new FixedDice();
        RaceResult result = new RaceTypeFactory().createRaceWithStages(dice).runRace();
        assertTrue(result.getStageResults().isEmpty());
        assertFalse(result.getWinner().isPresent());
        dice.assertExhausted();
    }

    @Test
    void completeRaceComputesRatesForcesVelocityTimeAndWinner() {
        // Per part: (pedal, brake) for Alex, then (pedal, brake) for Zoe.
        // Both have failure-proof equipment, so there are no damage rolls.
        FixedDice dice = new FixedDice(
                0.25, 0.10, 0.50, 0.10,
                0.25, 0.10, 0.50, 0.10,
                0.25, 0.10, 0.50, 0.10,
                0.25, 0.10, 0.50, 0.10);
        IRace race = new RaceTypeFactory().createRaceWithStages(dice);
        race.registerVehicle(new VehicleRegistrationParameters("Alex", "ZuperPedal", "DuperBrakes", 50));
        race.registerVehicle(new VehicleRegistrationParameters("Zoe", "ZuperPedal", "DuperBrakes", 50));
        RaceResult result = race.runRace();

        List<StageResult> stages = result.getStageResults();
        assertEquals(8, stages.size());
        double alexTime = 0;
        double zoeTime = 0;
        for (int part = 1; part <= 4; part++) {
            StageResult alex = stages.get((part - 1) * 2);
            StageResult zoe = stages.get((part - 1) * 2 + 1);
            // Alex + (45*10+650) - 45*3 = +965 per part.
            // Zoe  + (45*20+650) - 45*3 = +1415 per part.
            double alexVelocity = 50 + 965 * part;
            double zoeVelocity = 50 + 1415 * part;
            alexTime += 2000 / alexVelocity;
            zoeTime += 2000 / zoeVelocity;
            assertStage(alex, part, "Alex", 10, 3, alexVelocity, alexTime, StageDamage.OK);
            assertStage(zoe, part, "Zoe", 20, 3, zoeVelocity, zoeTime, StageDamage.OK);
        }
        assertSame(stages.get(7), result.getWinner().orElseThrow(AssertionError::new));
        assertEquals("Zoe", result.getWinner().get().getName());
        assertThrows(UnsupportedOperationException.class, () -> stages.clear());
        dice.assertExhausted();
    }

    @Test
    void damageEliminatesContestantAndReportsTheSameCheck() {
        // One vulnerable rider (4 rolls), then one failure-proof rider (2 rolls).
        // Only the latter should get rolls in the remaining three parts.
        FixedDice dice = new FixedDice(
                0.25, 0.1, 0.5, 0.2,   0.25, 0.1,
                0.25, 0.1, 0.25, 0.1, 0.25, 0.1);
        IRace race = new RaceTypeFactory().createRaceWithStages(dice);
        race.registerVehicle(new VehicleRegistrationParameters("Eliminated", "SimplePedal", "NiceBrakes", 50));
        race.registerVehicle(new VehicleRegistrationParameters("Survivor", "ZuperPedal", "DuperBrakes", 50));
        RaceResult result = race.runRace();
        assertEquals(5, result.getStageResults().size());
        StageResult first = result.getStageResults().get(0);
        assertStage(first, 1, "Eliminated", 10, 3, 295, 2000.0 / 295, StageDamage.BOTH_BROKEN);
        assertEquals(1L, result.getStageResults().stream()
                .filter(s -> s.getName().equals("Eliminated")).count());
        assertEquals("Survivor", result.getWinner().get().getName());
        dice.assertExhausted();
    }

    @Test
    void allContestantsBrokenNoWinner() {
        FixedDice dice = new FixedDice(0.25, 0.1, 0.5, 0.9);
        IRace race = new RaceTypeFactory().createRaceWithStages(dice);
        race.registerVehicle(new VehicleRegistrationParameters("Rider", "SimplePedal", "NiceBrakes", 50));
        RaceResult result = race.runRace();
        assertEquals(1, result.getStageResults().size());
        assertEquals(StageDamage.BRAKES_BROKEN, result.getStageResults().get(0).getDamageStatus());
        assertFalse(result.getWinner().isPresent());
        dice.assertExhausted();
    }

    @Test
    void finalPartDamageDisqualifiesOtherwiseFastestContestant() {
        // Fast: high rate / no braking / nice-brakes damage roll.
        // Slow: zero rate / no braking / premium components.
        FixedDice dice = new FixedDice(
                0.9, 0, 0.9, 0, 0,
                0.9, 0, 0.9, 0, 0,
                0.9, 0, 0.9, 0, 0,
                0.9, 0, 0.1, 0, 0);
        IRace race = new RaceTypeFactory().createRaceWithStages(dice);
        race.registerVehicle(new VehicleRegistrationParameters("Fast", "ZuperPedal", "NiceBrakes", 50));
        race.registerVehicle(new VehicleRegistrationParameters("Slow", "ZuperPedal", "DuperBrakes", 50));
        RaceResult result = race.runRace();
        StageResult fast = result.getStageResults().get(6);
        StageResult slow = result.getWinner().get();
        assertTrue(fast.getTotalTime() < slow.getTotalTime());
        assertEquals(4, fast.getPart());
        assertEquals(StageDamage.BRAKES_BROKEN, fast.getDamageStatus());
        assertEquals("Slow", slow.getName());
        dice.assertExhausted();
    }

    @Test
    void allInfiniteTimesProduceNoWinner() {
        // Zuper acceleration is 650; 45 * 27 = 1215 braking force reduction.
        FixedDice dice = new FixedDice(0, .9, 0, .9, 0, .9, 0, .9);
        IRace race = new RaceTypeFactory().createRaceWithStages(dice);
        race.registerVehicle(new VehicleRegistrationParameters("Stalled", "ZuperPedal", "DuperBrakes", 0));
        RaceResult result = race.runRace();
        assertEquals(4, result.getStageResults().size());
        assertEquals(Double.POSITIVE_INFINITY, result.getStageResults().get(3).getTotalTime());
        assertFalse(result.getWinner().isPresent());
        dice.assertExhausted();
    }

    @Test
    void tieSelectsEarlierRegisteredContestant() {
        double[] rolls = new double[16]; // identical zero-rate, zero-force rolls
        FixedDice dice = new FixedDice(rolls);
        IRace race = new RaceTypeFactory().createRaceWithStages(dice);
        race.registerVehicle(new VehicleRegistrationParameters("First", "ZuperPedal", "DuperBrakes", 50));
        race.registerVehicle(new VehicleRegistrationParameters("Second", "ZuperPedal", "DuperBrakes", 50));
        assertEquals("First", race.runRace().getWinner().get().getName());
        dice.assertExhausted();
    }

    @Test
    void secondRaceStartsFreshAndRestoresPreviouslyEliminatedContestant() {
        // Race 1: the only vulnerable rider fails immediately.
        // Race 2: four parts; each consists of rate, force, brake failure check, pedal check.
        FixedDice dice = new FixedDice(
                .25, .1, .2, .9,
                .25, .1, .9, .9,
                .25, .1, .9, .9,
                .25, .1, .9, .9,
                .25, .1, .9, .9);
        IRace race = new RaceTypeFactory().createRaceWithStages(dice);
        race.registerVehicle(new VehicleRegistrationParameters("Rider", "SimplePedal", "NiceBrakes", 50));
        RaceResult first = race.runRace();
        RaceResult second = race.runRace();
        assertFalse(first.getWinner().isPresent());
        assertEquals(1, first.getStageResults().size());  // first result is still immutable
        assertEquals(4, second.getStageResults().size());
        assertEquals(295.0, second.getStageResults().get(0).getVelocity(), DELTA);
        assertEquals(2000.0 / 295, second.getStageResults().get(0).getTotalTime(), DELTA);
        assertEquals("Rider", second.getWinner().get().getName());
        dice.assertExhausted();
    }

    @Test
    void invalidRegistrationDoesNotAddContestant() {
        FixedDice dice = new FixedDice();
        IRace race = new RaceTypeFactory().createRaceWithStages(dice);
        assertThrows(IllegalArgumentException.class,
                () -> race.registerVehicle(new VehicleRegistrationParameters("Rider", "Invalid", "NiceBrakes", 50)));
        assertTrue(race.runRace().getStageResults().isEmpty());
        dice.assertExhausted();
    }

    @Test
    void demoConfigurationRegistersThreeBicycles() {
        // Each part: A (4 rolls), B (3 rolls), C (2 rolls). All survive.
        double[] rolls = new double[4 * 9];
        Arrays.fill(rolls, .9);
        FixedDice dice = new FixedDice(rolls);
        IRace race = new RaceTypeFactory().createRaceWithStages(dice);
        race.registerVehicle(new VehicleRegistrationParameters("Hsuxi Roda", "SimplePedal", "NiceBrakes", 50));
        race.registerVehicle(new VehicleRegistrationParameters("Afoni Roda", "ZuperPedal", "NiceBrakes", 40));
        race.registerVehicle(new VehicleRegistrationParameters("Plousia Roda", "ZuperPedal", "DuperBrakes", 70));

        RaceResult result = race.runRace();
        assertEquals(12, result.getStageResults().size());
        assertEquals("Hsuxi Roda", result.getStageResults().get(0).getName());
        assertEquals("Afoni Roda", result.getStageResults().get(1).getName());
        assertEquals("Plousia Roda", result.getStageResults().get(2).getName());
        dice.assertExhausted();
    }

    @Test
    void defaultRaceFactoryCreatesRace() {
        assertNotNull(new RaceTypeFactory().createRaceWithStages());
    }

    private static void assertStage(StageResult s, int part, String name, double rate,
                                    double force, double velocity, double time, StageDamage status) {
        assertEquals(part, s.getPart());
        assertEquals(name, s.getName());
        assertEquals(rate, s.getPedalingRate(), DELTA);
        assertEquals(force, s.getBrakingForce(), DELTA);
        assertEquals(velocity, s.getVelocity(), DELTA);
        assertEquals(time, s.getTotalTime(), DELTA);
        assertEquals(status, s.getDamageStatus());
    }
}
