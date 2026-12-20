# Bicycle Race — refactored teaching example (v2.0)

A small Java application for the Software Development course, based on the
original bicycle race exercise. The emphasis is on interfaces, factories,
dependency injection, separation of concerns and deterministic testing.

## 1. Running the project

Prerequisites: a JDK (Java 8 or later) and Maven 3.6.3 or later. The source and
target level are Java 8; JUnit Jupiter 5.11.4 is used only in the test scope.

From the directory containing `pom.xml`:

```sh
mvn clean test
mvn package
java -jar target/bicycle-race-2.0.jar
```

To launch the Swing window after packaging, run

```sh
java -cp target/bicycle-race-2.0.jar app.swing.BicycleSwingApplication
```

In Eclipse, run `app.swing.BicycleSwingApplication` as a Java application.
Enter a name, select equipment and enter a starting velocity. Click **Add Bicycle**
to append the accepted entry to the roster. **Run Race** replaces the report.
You can add more riders and race again. Closing the window ends the session.

For the console in Eclipse: choose **File > Import > Maven > Existing Maven Projects**, select
this directory, and finish the import. Run
`app.BicycleSimpleApplication` as a Java application. Run an individual test
class as a JUnit test or run the entire suite with Maven. Select JUnit 5 if
Eclipse asks which runner to use. There is no need to add JARs to the build
path manually; Maven resolves the dependencies. A modern Eclipse with JUnit 5
support is required.

Try adding two bicycles with Zuper pedals and Duper brakes, then selecting Race.
The console now also accepts multi-word contestant names.

## 2. Source organization

```text
bicycle-race/
  pom.xml
  README.md
  src/
    main/java/
      app/           console front end
        reporting/   shared plain-text race formatter
        swing/       Swing startup, controller and view panels
      race/
        init/        RaceTypeFactory wires the service and dice
        port/        IRace inbound port
        parameters/  immutable registration input
        dto/         registration and race results, including StageDamage
        service/     RaceWithStagesService implements IRace
      bicycle/       bicycle entity, business interface, manager and factory
      brakes/        interface, implementations and factory
      pedals/        interface, implementations and factory
      dice/          random-value abstraction and production implementation
    test/java/
      app/           console, controller and report tests
      race/          deterministic integration tests of the race
      bicycle/       tests of the bicycle manager
      brakes/        tests of both brake implementations and factory
      pedals/        tests of both pedal implementations and factory
      dice/          FixedDice test double and dice tests
  docs/
    plantuml/        package, class and dice diagrams with PNG previews
    Traceability.md
    requirements/    original requirements and use cases
```

## 3. Main design changes

### Two business boundaries

- The console calls the inbound port `race.port.IRace`. Its two use cases are
  `registerVehicle(parameters)` and `runRace()`. The factory returns this port
  so callers can use it without knowing the implementation.
- `RaceWithStagesService` validates registrations through the bicycle factory
  before adding a contestant. The immutable `RegistrationResult` records the
  accepted configuration and roster size at that moment. Invalid configurations
  throw `IllegalArgumentException` and leave the roster unchanged.
- The service translates `bicycle.DamageStatus` into `race.dto.StageDamage`.
  The console and the port contracts have no dependency on the bicycle package.
  The three demonstration bicycles are local to the integration test.
- `IBicycleManager` is the boundary for one assembled bicycle: access its
  current state, pedal, brake, accumulate time, check damage and reset.
  `computeTime(distance)` returns accumulated time. `reset()` returns an immutable
  `BicycleState` with the restored velocity and zero elapsed time.
- `Bicycle` is now an internal state-holding entity, not an application
  service. `BicycleManager` owns the calculation and damage-check rules.
  Race logic never accesses it or its components directly.
- `BicycleManagerFactory` constructs the concrete manager with the appropriate
  pedal and brake instances. Callers receive only `IBicycleManager`.
  The concrete factories, like the original, have no factory interfaces.
- `IBrakes` and `IPedal` remain the component strategy abstractions. Their
  factories now reject unknown types with an exception rather than return null.

### Dependency injection of dice

`IDice` has just one method: `double roll()`, returning a value in [0,1).
`RandomDice` uses one `java.util.Random` instance. It is the only production
class importing Random. `FixedDice`, located in the test source tree, returns a
specified sequence in order, and detects unexpected extra or missing rolls.

The choice is made at the composition point (RaceTypeFactory or
BicycleManagerFactory). The same dice object is passed to the race, the brake
and pedal factories, and consequently the vulnerable components. There are no
global flags or test-mode conditionals in production classes.

Regular operation:

```java
IRace race = new RaceTypeFactory().createRaceWithStages();
RegistrationResult registration = race.registerVehicle(
        new VehicleRegistrationParameters("Rider", "ZuperPedal", "DuperBrakes", 50));
RaceResult result = race.runRace();
```

Deterministic operation, in a JUnit 5 test:

```java
FixedDice dice = new FixedDice(0.69, 0.70, 0.71);
IBrakes brakes = new BrakeFactory(dice).constructBrake("NiceBrakes");
assertTrue(brakes.reportIfBroken(0.7));  // below threshold
assertTrue(brakes.reportIfBroken(0.7));  // exactly at threshold
assertFalse(brakes.reportIfBroken(0.7)); // above threshold
dice.assertExhausted();
```

Example of wiring the entire race for testing:

```java
FixedDice dice = new FixedDice(
    .25, .10,  // part 1: rate, force
    .25, .10,  // part 2
    .25, .10,  // part 3
    .25, .10); // part 4
IRace race = new RaceTypeFactory().createRaceWithStages(dice);
RegistrationResult registration = race.registerVehicle(
        new VehicleRegistrationParameters("Rider", "ZuperPedal", "DuperBrakes", 50));
RaceResult result = race.runRace();
assertEquals(4, result.getStageResults().size());
assertEquals(1015.0, result.getStageResults().get(0).getVelocity(), 1e-9);
assertEquals("Rider", result.getWinner().get().getName());
dice.assertExhausted();
```

For each active contestant in each part, rolls occur in this exact order:

1. Pedaling rate: 40 × roll.
2. Braking force: 30 × roll.
3. Nice brakes damage check (only if installed).
4. Simple pedal damage check (only if installed).

No damage roll is needed for either premium component. Both vulnerable
components are checked even if the first already failed. No rolls are made by
printing diagnostics or deciding the winner. This is intentionally a single
stream of values, making the execution order visible to students.

### Two driving adapters

The console and Swing both use `IRace` and `RaceReportFormatter`. The Swing
entry point creates a fresh race and passes it to `AppController`. The panels
exchange strings and a count with that controller. Only the controller converts
form values into registration parameters and reads the returned registration.
It has no Swing or AWT imports, so its tests run without a display.

### Business logic does not print

`RaceResult` contains an immutable list of `StageResult` observations, and
an optional winner. Each observation contains the part, name, rate, force,
resulting velocity, accumulated time and damage status. The console renders
those values. This makes the domain testable without inspecting console text
and avoids the original issue of performing another random damage check while
printing or reporting the winner.

## 4. Rules and behavioral clarifications

The original numeric rules are kept:

| Item | Rule |
|---|---|
| SimplePedal | velocity increase = 35 × rate |
| ZuperPedal | velocity increase = 45 × rate + 650 |
| NiceBrakes | velocity reduction = 35 × force |
| DuperBrakes | velocity reduction = 45 × force |
| NiceBrakes damage | roll ≤ 0.7 (threshold configurable at component level) |
| SimplePedal damage | roll ≤ 0.6 |
| DuperBrakes and ZuperPedal | no failure |
| Race | 4 parts, each of distance 2000 |
| Part execution | pedal, brake, compute time, check damage |
| Part time | distance / current velocity |
| Winner | surviving contestant with smallest finite accumulated time |

As in the old implementation, the upper limit of the randomly generated rate
or force is exclusive in Java; the failure test includes equality. For example,
the premium pedals add 650 even at rate zero. This is a deliberately simplified
simulation, not a physical bicycle model.

The following clarifications are intentional changes from the legacy example:

- A damage check is made only once per component per part and its result is
  reused in diagnostics and elimination. This fixes contradictory reports.
- Velocity is clamped at zero after braking. A positive distance at zero
  velocity gives infinite accumulated time; zero distance adds nothing.
  Infinite-time contestants cannot win, even if they encounter no damage.
  They may appear in later simulated parts, as in the original loop.
- No winner is returned for an empty race, a race in which everyone is
  eliminated, or a race with no finite-time finisher. In an exact time tie the
  earlier-registered finisher is selected, preserving the old strict comparison.
- A new run resets each registered bicycle to its initial velocity and zero
  time, including those eliminated in previous runs. Registrations are
  retained; new contestants can be added between runs. This deliberately
  fixes the one-run-only behavior of the original.
- Part numbers are displayed as 1–4 (previously 0–3).
- Invalid type names, blank names and negative/nonfinite inputs are rejected.
  Invalid NiceBrakes thresholds throw an exception rather than exit the
  entire application. Inputs to the lower-level numeric strategy formulas
  are assumed valid; the bicycle manager guards the externally used operations.
  Names are labels and do not have to be unique.
- The console uses a decimal point for velocity input and formats numeric
  output with a locale-independent decimal point.
- The old method `Bicycle.equals(Bicycle)` was not an override of Object.equals
  and is omitted. The race works with explicitly registered manager objects,
  not a name-based equality relation.

## 5. Reading sequence for students

1. Start with `BicycleSimpleApplication`, `IRace` and `RaceTypeFactory`.
2. Read `IBicycleManager`, `BicycleManagerFactory`, `BicycleManager` and
   the state class `Bicycle`.
3. Compare the strategies in `brakes` and `pedals`.
4. Trace constructor injection of `IDice` using `docs/plantuml/DiceInjection.puml`.
5. Read `FixedDice`, `BrakesTest` and `BicycleManagerTest`, then trace a
   full scenario in `RaceWithStagesTest`.
6. Compare the new and historical designs. In particular, consider why returning
   data instead of printing it helps separate UI from business logic; why all
   random calls must go through the same abstraction; and why testing a factory
   alone does not establish that the products behave correctly.

See `docs/Traceability.md` for the use-case and behavioral test mapping.

