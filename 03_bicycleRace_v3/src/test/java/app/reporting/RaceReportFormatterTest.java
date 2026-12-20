package app.reporting;

import org.junit.jupiter.api.Test;
import race.dto.RaceResult;
import race.dto.StageDamage;
import race.dto.StageResult;

import java.util.Arrays;
import java.util.Collections;

import static org.junit.jupiter.api.Assertions.*;

class RaceReportFormatterTest {
    private final RaceReportFormatter formatter = new RaceReportFormatter();

    @Test
    void groupsByPartAndReportsDamageAndWinner() {
        StageResult failed = new StageResult(4, "Alex", 10, 3, 50, 40, StageDamage.BOTH_BROKEN);
        StageResult winner = new StageResult(4, "Zoe", 20, 1, 100, 20, StageDamage.OK);
        String report = formatter.format(new RaceResult(Arrays.asList(failed, winner), winner));
        assertTrue(report.contains("Part: 4"));
        assertEquals(report.indexOf("Part: 4"), report.lastIndexOf("Part: 4"));
        assertTrue(report.contains("Brakes are broken"));
        assertTrue(report.contains("Pedals are broken"));
        assertTrue(report.contains("Winner Details" + System.lineSeparator() + "Zoe: velocity is: 100.00"));
    }

    @Test
    void emptyRaceHasNoWinner() {
        String report = formatter.format(new RaceResult(Collections.emptyList(), null));
        assertTrue(report.contains("no winner"));
        assertFalse(report.contains("Winner Details"));
    }
}
