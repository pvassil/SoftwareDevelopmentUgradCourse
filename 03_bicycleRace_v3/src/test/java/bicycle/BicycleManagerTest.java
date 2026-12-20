package bicycle;

import dice.FixedDice;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

class BicycleManagerTest {
    private static final double DELTA = 1e-9;
    private IBicycleManager manager;

    @BeforeEach
    void setUp() {
        manager = new BicycleManagerFactory(new FixedDice())
                .createBicycleManager("SimplePedal", "DuperBrakes", "Test1", 50);
    }

    @Test
    void initialState() {
        assertEquals("Test1", manager.getName());
        assertEquals(50.0, manager.getVelocity(), DELTA);
        assertEquals(0.0, manager.getTimeRun(), DELTA);
        assertInstanceOf(IBicycleManager.class, new BicycleManagerFactory()
                .createBicycleManager("ZuperPedal", "DuperBrakes", "Normal", 0));
    }

    @ParameterizedTest
    @CsvSource({
        "SimplePedal, NiceBrakes, 400, 365",
        "SimplePedal, DuperBrakes, 400, 355",
        "ZuperPedal, NiceBrakes, 1150, 1115",
        "ZuperPedal, DuperBrakes, 1150, 1105"
    })
    void allFourConfigurations(String pedal, String brakes, double afterPedaling, double afterBraking) {
        IBicycleManager bike = new BicycleManagerFactory(new FixedDice())
                .createBicycleManager(pedal, brakes, "Rider", 50);
        assertEquals(afterPedaling, bike.setPedaling(10), DELTA);
        assertEquals(afterBraking, bike.setBraking(1), DELTA);
        assertEquals(afterBraking, bike.getVelocity(), DELTA);
    }

    @Test
    void excessiveBrakingClampsVelocityToZero() {
        assertEquals(0, manager.setBraking(20), DELTA);
        assertEquals(0, manager.setBraking(1), DELTA);
    }

    @Test
    void timeAccumulatesAcrossPartsUsingCurrentVelocity() {
        manager.computeTime(1000);  // 1000 / 50 = 20
        manager.setPedaling(10);    // 400
        manager.computeTime(2000);  // 2000 / 400 = 5
        assertEquals(25.0, manager.getTimeRun(), DELTA);
    }

    @Test
    void zeroVelocityAndZeroDistanceHaveDefinedBehavior() {
        manager.setBraking(20);
        manager.computeTime(0);
        assertEquals(0, manager.getTimeRun(), DELTA);  // not NaN
        manager.computeTime(2000);
        assertEquals(Double.POSITIVE_INFINITY, manager.getTimeRun());
        manager.setPedaling(1);
        manager.computeTime(2000);
        assertEquals(Double.POSITIVE_INFINITY, manager.getTimeRun());
    }

    @Test
    void negativeZeroIsTreatedAsZeroVelocity() {
        IBicycleManager bike = new BicycleManagerFactory(new FixedDice())
                .createBicycleManager("ZuperPedal", "DuperBrakes", "Rider", -0.0);
        bike.computeTime(2000);
        assertEquals(Double.POSITIVE_INFINITY, bike.getTimeRun());
    }

    @Test
    void accelerationOverflowIsRejectedWithoutChangingState() {
        assertThrows(IllegalArgumentException.class, () -> manager.setPedaling(Double.MAX_VALUE));
        assertEquals(50.0, manager.getVelocity(), DELTA);
    }

    @Test
    void computeTimeReturnsAccumulatedTime() {
        assertEquals(2.0, manager.computeTime(100), DELTA);
        assertEquals(5.0, manager.computeTime(150), DELTA);
        assertEquals(5.0, manager.computeTime(0), DELTA);
    }

    @Test
    void resettingRestoresInitialState() {
        manager.setPedaling(10);
        manager.computeTime(2000);
        BicycleState restored = manager.reset();
        assertEquals(50.0, restored.getVelocity(), DELTA);
        assertEquals(0.0, restored.getTimeRun(), DELTA);
        assertEquals(50.0, manager.getVelocity(), DELTA);
        assertEquals(0.0, manager.getTimeRun(), DELTA);
    }

    @ParameterizedTest
    @CsvSource({
        "0.9, 0.9, OK",
        "0.5, 0.9, BRAKES_BROKEN",
        "0.9, 0.3, PEDAL_BROKEN",
        "0.5, 0.3, BOTH_BROKEN"
    })
    void damageChecksBothComponentsExactlyOnce(double brakeRoll, double pedalRoll, DamageStatus expected) {
        FixedDice dice = new FixedDice(brakeRoll, pedalRoll);
        IBicycleManager bike = new BicycleManagerFactory(dice)
                .createBicycleManager("SimplePedal", "NiceBrakes", "Rider", 50);
        assertEquals(expected, bike.checkDamage());
        assertEquals(expected != DamageStatus.OK, expected.isBroken());
        dice.assertExhausted();
    }

    @Test
    void failureProofComponentsDoNotRollTheDice() {
        FixedDice dice = new FixedDice();
        IBicycleManager bike = new BicycleManagerFactory(dice)
                .createBicycleManager("ZuperPedal", "DuperBrakes", "Rider", 50);
        assertEquals(DamageStatus.OK, bike.checkDamage());
        dice.assertExhausted();
    }

    @ParameterizedTest
    @ValueSource(doubles = {-1, Double.NaN, Double.POSITIVE_INFINITY, Double.NEGATIVE_INFINITY})
    void invalidNumericInputsRejectedWithoutModifyingState(double invalid) {
        BicycleManagerFactory factory = new BicycleManagerFactory(new FixedDice());
        assertThrows(IllegalArgumentException.class,
                () -> factory.createBicycleManager("SimplePedal", "DuperBrakes", "Rider", invalid));
        assertThrows(IllegalArgumentException.class, () -> manager.setPedaling(invalid));
        assertThrows(IllegalArgumentException.class, () -> manager.setBraking(invalid));
        assertThrows(IllegalArgumentException.class, () -> manager.computeTime(invalid));
        assertEquals(50, manager.getVelocity(), DELTA);
        assertEquals(0, manager.getTimeRun(), DELTA);
    }

    @Test
    void invalidAssemblyRejected() {
        BicycleManagerFactory factory = new BicycleManagerFactory(new FixedDice());
        assertThrows(IllegalArgumentException.class,
                () -> factory.createBicycleManager("Unknown", "DuperBrakes", "Rider", 0));
        assertThrows(IllegalArgumentException.class,
                () -> factory.createBicycleManager("SimplePedal", "Unknown", "Rider", 0));
        assertThrows(IllegalArgumentException.class,
                () -> factory.createBicycleManager("SimplePedal", "DuperBrakes", "  ", 0));
        assertThrows(IllegalArgumentException.class,
                () -> factory.createBicycleManager("SimplePedal", "DuperBrakes", null, 0));
    }
}
