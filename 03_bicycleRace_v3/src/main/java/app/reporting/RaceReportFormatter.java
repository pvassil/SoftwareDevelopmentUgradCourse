package app.reporting;

import race.dto.RaceResult;
import race.dto.StageDamage;
import race.dto.StageResult;

import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.Locale;

/** Plain text shared by the console and Swing adapters. */
public final class RaceReportFormatter {
    public String format(RaceResult result) {
        StringWriter text = new StringWriter();
        PrintWriter out = new PrintWriter(text);
        int previousPart = 0;
        for (StageResult stage : result.getStageResults()) {
            if (stage.getPart() != previousPart) {
                out.printf(Locale.ROOT, "%n====================%nPart: %d%n", stage.getPart());
                previousPart = stage.getPart();
            }
            out.printf(Locale.ROOT, "Contestant %s pedals with rate %.2f and brakes with force %.2f%n",
                    stage.getName(), stage.getPedalingRate(), stage.getBrakingForce());
            reportDetails(out, stage);
        }
        out.println("End of RaceWithStages");
        if (result.getWinner().isPresent()) {
            out.println("Winner Details");
            reportDetails(out, result.getWinner().get());
        } else {
            out.println("There is no winner for this race...");
        }
        return text.toString();
    }

    private void reportDetails(PrintWriter out, StageResult stage) {
        out.printf(Locale.ROOT, "%s: velocity is: %.2f and time run is: %.2f%n",
                stage.getName(), stage.getVelocity(), stage.getTotalTime());
        StageDamage damage = stage.getDamageStatus();
        if (damage == StageDamage.BRAKES_BROKEN || damage == StageDamage.BOTH_BROKEN) {
            out.println("Brakes are broken");
        }
        if (damage == StageDamage.PEDAL_BROKEN || damage == StageDamage.BOTH_BROKEN) {
            out.println("Pedals are broken");
        }
        out.println(damage.isBroken() ? "Status: Broken" : "Status: OK");
        out.println("-------------------");
    }
}
