package app.cli;

import app.reporting.RaceReportFormatter;
import race.dto.RegistrationResult;
import race.init.RaceTypeFactory;
import race.parameters.VehicleRegistrationParameters;
import race.port.IRace;

import java.io.PrintStream;
import java.util.Locale;
import java.util.NoSuchElementException;
import java.util.Scanner;

/** Console front end; delegates all simulation and component creation to IRace. */
public class BicycleSimpleApplication {
    private final IRace race;
    private final RaceReportFormatter formatter = new RaceReportFormatter();
    private final Scanner reader;
    private final PrintStream out;

    public BicycleSimpleApplication(IRace race, Scanner reader, PrintStream out) {
        this.race = race;
        this.reader = reader;
        this.out = out;
    }

    public static void main(String[] args) {
        IRace race = new RaceTypeFactory().createRaceWithStages();
        try (Scanner reader = new Scanner(System.in)) {
            new BicycleSimpleApplication(race, reader, System.out).run();
        }
    }

    /** Reads commands until Exit is selected or the input stream ends. */
    public void run() {
        try {
            while (true) {
                int choice = choose("Choose (1-3)\n1. Add vehicle\n2. Race\n3. Exit", 3);
                if (choice == 1) {
                    registerBicycle();
                } else if (choice == 2) {
                    out.print(formatter.format(race.runRace()));
                } else {
                    return;
                }
            }
        } catch (NoSuchElementException endOfInput) {
            // Console input ended, e.g. Ctrl+D or Ctrl+Z.
        }
    }

    private void registerBicycle() {
        String name;
        do {
            out.println("Choose a name for your bicycle:");
            name = reader.nextLine().trim();
        } while (name.isEmpty());
        int brake = choose("Choose brake type (1/2)\n1. Nice brakes\n2. Duper brakes", 2);
        int pedal = choose("Choose pedal type (1/2)\n1. Simple pedal\n2. Zuper pedal", 2);
        double velocity = readVelocity();
        VehicleRegistrationParameters parameters = new VehicleRegistrationParameters(
                name, pedal == 1 ? "SimplePedal" : "ZuperPedal",
                brake == 1 ? "NiceBrakes" : "DuperBrakes", velocity);
        RegistrationResult result = race.registerVehicle(parameters);
        out.printf(Locale.ROOT, "%s: velocity at start is: %.2f%n",
                result.getName(), result.getInitialVelocity());
    }

    private int choose(String message, int max) {
        while (true) {
            out.println(message);
            String line = reader.nextLine().trim();
            try {
                int answer = Integer.parseInt(line);
                if (answer >= 1 && answer <= max) {
                    return answer;
                }
            } catch (NumberFormatException ignored) {
                // Invalid input: prompt again.
            }
            out.println("Wrong answer! Try again...");
        }
    }

    private double readVelocity() {
        while (true) {
            out.println("Select the initial velocity for your bicycle:");
            String line = reader.nextLine().trim();
            try {
                double velocity = Double.parseDouble(line);
                if (Double.isFinite(velocity) && velocity >= 0) {
                    return velocity;
                }
            } catch (NumberFormatException ignored) {
                // Invalid input: prompt again.
            }
            out.println("Velocity must be finite and nonnegative. Try again...");
        }
    }
}
