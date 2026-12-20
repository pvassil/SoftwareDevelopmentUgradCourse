package app.swing.controller;

import dice.FixedDice;
import org.junit.jupiter.api.Test;
import race.init.RaceTypeFactory;

import static org.junit.jupiter.api.Assertions.*;

class AppControllerTest {
    @Test
    void rejectedInputsLeaveRosterUnchanged() {
        AppController controller = new AppController(new RaceTypeFactory().createRaceWithStages(new FixedDice()));
        for (String velocity : new String[]{"", "fast", "-1", "NaN", "Infinity"}) {
            assertThrows(IllegalArgumentException.class,
                    () -> controller.registerBicycle("Alex", "SimplePedal", "NiceBrakes", velocity));
        }
        assertThrows(IllegalArgumentException.class,
                () -> controller.registerBicycle(" ", "SimplePedal", "NiceBrakes", "50"));
        assertEquals(0, controller.getRegisteredBicycleCount());
        assertTrue(controller.runRace().contains("no winner"));
    }

    @Test
    void canAddAnotherContestantBetweenRaces() {
        FixedDice dice = new FixedDice(new double[24]);
        AppController controller = new AppController(new RaceTypeFactory().createRaceWithStages(dice));
        assertEquals("1. Alex | ZuperPedal | DuperBrakes | 50.50",
                controller.registerBicycle(" Alex ", "ZuperPedal", "DuperBrakes", "50.5"));
        assertTrue(controller.runRace().contains("Alex: velocity"));
        controller.registerBicycle("Zoe", "ZuperPedal", "DuperBrakes", "60");
        String report = controller.runRace();
        assertTrue(report.contains("Contestant Alex"));
        assertTrue(report.contains("Contestant Zoe"));
        assertEquals(2, controller.getRegisteredBicycleCount());
        dice.assertExhausted();
    }
}
