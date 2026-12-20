package brakes;

import dice.FixedDice;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

class BrakesTest {
    @Test
    void factoryCreatesBothTypesBehindInterface() {
        BrakeFactory factory = new BrakeFactory(new FixedDice());
        assertInstanceOf(NiceBrakes.class, factory.constructBrake("NiceBrakes"));
        assertInstanceOf(DuperBrakes.class, factory.constructBrake("DuperBrakes"));
        assertInstanceOf(NiceBrakes.class, new BrakeFactory().constructBrake("NiceBrakes"));
    }

    @Test
    void factoryRejectsUnknownAndNullTypes() {
        BrakeFactory factory = new BrakeFactory(new FixedDice());
        assertThrows(IllegalArgumentException.class, () -> factory.constructBrake("wrong type"));
        assertThrows(IllegalArgumentException.class, () -> factory.constructBrake(null));
    }

    @Test
    void brakingFormulas() {
        BrakeFactory factory = new BrakeFactory(new FixedDice());
        IBrakes nice = factory.constructBrake("NiceBrakes");
        IBrakes duper = factory.constructBrake("DuperBrakes");
        assertEquals(350.0, nice.getSpeedReduction(10), 1e-9);
        assertEquals(450.0, duper.getSpeedReduction(10), 1e-9);
        assertEquals(0.0, nice.getSpeedReduction(0), 1e-9);
        assertEquals(0.0, duper.getSpeedReduction(0), 1e-9);
    }

    @Test
    void niceBrakesFailBelowAndAtThresholdButNotAbove() {
        FixedDice dice = new FixedDice(0.69, 0.7, 0.71);
        IBrakes brakes = new BrakeFactory(dice).constructBrake("NiceBrakes");
        assertTrue(brakes.reportIfBroken(0.7));
        assertTrue(brakes.reportIfBroken(0.7));
        assertFalse(brakes.reportIfBroken(0.7));
        dice.assertExhausted();
    }

    @Test
    void thresholdLimitsRetainOriginalInclusiveComparison() {
        FixedDice dice = new FixedDice(0, 0.001, 0.999);
        IBrakes brakes = new NiceBrakes(dice);
        assertTrue(brakes.reportIfBroken(0));
        assertFalse(brakes.reportIfBroken(0));
        assertTrue(brakes.reportIfBroken(1));
        dice.assertExhausted();
    }

    @ParameterizedTest
    @ValueSource(doubles = {-0.01, 1.01, Double.NaN, Double.NEGATIVE_INFINITY, Double.POSITIVE_INFINITY})
    void invalidThresholdThrowsWithoutRolling(double threshold) {
        NiceBrakes brakes = new NiceBrakes(new FixedDice());
        assertThrows(IllegalArgumentException.class, () -> brakes.reportIfBroken(threshold));
    }

    @Test
    void duperBrakesNeverFailOrRoll() {
        FixedDice dice = new FixedDice();
        IBrakes brakes = new BrakeFactory(dice).constructBrake("DuperBrakes");
        assertFalse(brakes.reportIfBroken(0));
        assertFalse(brakes.reportIfBroken(1));
        dice.assertExhausted();
    }
}
