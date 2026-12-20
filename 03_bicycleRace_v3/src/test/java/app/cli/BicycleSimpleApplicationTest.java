package app.cli;

import dice.FixedDice;
import org.junit.jupiter.api.Test;

import race.init.RaceTypeFactory;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.Scanner;

import static org.junit.jupiter.api.Assertions.*;

class BicycleSimpleApplicationTest {
    @Test
    void reportsDamageAndWinnerWithoutRollingAgain() {
        // Vulnerable bicycle: four rolls, then failure-proof bicycle: eight rolls.
        FixedDice dice = new FixedDice(.25, .1, .5, .2, .25, .1, .25, .1, .25, .1, .25, .1);
        String commands = "1\nBroken Rider\n1\n1\n50\n1\nWinner Rider\n2\n2\n50\n2\n3\n";
        ByteArrayOutputStream bytes = new ByteArrayOutputStream();
        try (Scanner input = new Scanner(commands); PrintStream output = new PrintStream(bytes)) {
            new BicycleSimpleApplication(new RaceTypeFactory().createRaceWithStages(dice), input, output).run();
        }
        String report = bytes.toString();
        assertTrue(report.contains("Brakes are broken"));
        assertTrue(report.contains("Pedals are broken"));
        assertTrue(report.contains("Status: Broken"));
        assertTrue(report.contains("Winner Details"));
        assertTrue(report.substring(report.indexOf("Winner Details")).contains("Winner Rider: velocity"));
        assertTrue(report.contains("Part: 4"));
        dice.assertExhausted();
    }

    @Test
    void acceptsInvalidMenuInputAndEmptyRace() {
        FixedDice dice = new FixedDice();
        ByteArrayOutputStream bytes = new ByteArrayOutputStream();
        try (Scanner input = new Scanner("wrong\n5\n2\n3\n"); PrintStream output = new PrintStream(bytes)) {
            new BicycleSimpleApplication(new RaceTypeFactory().createRaceWithStages(dice), input, output).run();
        }
        assertTrue(bytes.toString().contains("Wrong answer"));
        assertTrue(bytes.toString().contains("There is no winner"));
        dice.assertExhausted();
    }

    @Test
    void retriesInvalidConfigurationInput() {
        FixedDice dice = new FixedDice();
        ByteArrayOutputStream bytes = new ByteArrayOutputStream();
        String commands = "1\n\nRider\n3\n2\nunknown\n2\n-1\nNaN\n50\n3\n";
        try (Scanner input = new Scanner(commands); PrintStream output = new PrintStream(bytes)) {
            new BicycleSimpleApplication(new RaceTypeFactory().createRaceWithStages(dice), input, output).run();
        }
        assertTrue(bytes.toString().contains("Velocity must be finite and nonnegative"));
        assertTrue(bytes.toString().contains("Rider: velocity at start is: 50.00"));
        dice.assertExhausted();
    }
}
