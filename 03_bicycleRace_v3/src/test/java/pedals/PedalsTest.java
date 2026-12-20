package pedals;

import dice.FixedDice;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PedalsTest {
    @Test
    void factoryCreatesBothTypesBehindInterface() {
        PedalFactory factory = new PedalFactory(new FixedDice());
        assertInstanceOf(SimplePedal.class, factory.constructPedal("SimplePedal"));
        assertInstanceOf(ZuperPedal.class, factory.constructPedal("ZuperPedal"));
        assertInstanceOf(SimplePedal.class, new PedalFactory().constructPedal("SimplePedal"));
    }

    @Test
    void factoryRejectsUnknownAndNullTypes() {
        PedalFactory factory = new PedalFactory(new FixedDice());
        assertThrows(IllegalArgumentException.class, () -> factory.constructPedal("wrong type"));
        assertThrows(IllegalArgumentException.class, () -> factory.constructPedal(null));
    }

    @Test
    void speedFormulasIncludingZeroRate() {
        PedalFactory factory = new PedalFactory(new FixedDice());
        IPedal simple = factory.constructPedal("SimplePedal");
        IPedal zuper = factory.constructPedal("ZuperPedal");
        assertEquals(350.0, simple.getSpeed(10), 1e-9);
        assertEquals(1100.0, zuper.getSpeed(10), 1e-9);
        assertEquals(0.0, simple.getSpeed(0), 1e-9);
        assertEquals(650.0, zuper.getSpeed(0), 1e-9);
    }

    @Test
    void simplePedalsFailBelowAndAtThresholdButNotAbove() {
        FixedDice dice = new FixedDice(0.59, 0.6, 0.61);
        IPedal pedal = new PedalFactory(dice).constructPedal("SimplePedal");
        assertTrue(pedal.reportIfBroken());
        assertTrue(pedal.reportIfBroken());
        assertFalse(pedal.reportIfBroken());
        dice.assertExhausted();
    }

    @Test
    void zuperPedalsNeverFailOrRoll() {
        FixedDice dice = new FixedDice();
        IPedal pedal = new PedalFactory(dice).constructPedal("ZuperPedal");
        assertFalse(pedal.reportIfBroken());
        dice.assertExhausted();
    }
}
