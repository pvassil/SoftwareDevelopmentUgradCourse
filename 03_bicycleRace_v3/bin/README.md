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

In Eclipse: choose **File > Import > Maven > Existing Maven Projects**, select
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
      race/          race service, business interface, factory and result types
      bicycle/       bicycle entity, business interface, manager and factory
      brakes/        interface, implementations and factory
      pedals/        interface, implementations and factory
      dice/          random-value abstraction and production implementation
    test/java/
      app/           tests of the console interaction
      race/          deterministic integration tests of the race
      bicycle/       tests of the bicycle manager
      brakes/        tests of both brake implementations and factory
      pedals/        tests of both pedal implementations and factory
      dice/          FixedDice test double and dice tests
  docs/
    PackageDiagram.puml
    ClassDiagram.puml
    DiceInjection.puml
    Traceability.md
    Verification.md
    original/        historical requirements, use cases, diagrams and matrix
```

The previous `bicycleBody`, `bicycleBreaks`, and `bicyclePedal` packages
are now `bicycle`, `brakes`, and `pedals`. The current UML source files are
in `docs/` with rendered PNG previews. The artifacts in `docs/original/` describe the old design and
are included for comparison, not as the specification of the refactored code.

## 3. Main design changes

### Two business boundaries

- `IRace` is the use-case-level boundary: register a bicycle, set up the demo,
  execute the race. `RaceWithStages` orchestrates the four-part simulation.
- `IBicycleManager` is the boundary for one assembled bicycle: access its
  current state, pedal, brake, accumulate time, check damage and reset.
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
race.setupVehicle("ZuperPedal", "DuperBrakes", "Rider", 50);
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
race.setupVehicle("ZuperPedal", "DuperBrakes", "Rider", 50);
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
4. Trace constructor injection of `IDice` using `docs/DiceInjection.puml`.
5. Read `FixedDice`, `BrakesTest` and `BicycleManagerTest`, then trace a
   full scenario in `RaceWithStagesTest`.
6. Compare the new and historical designs. In particular, consider why returning
   data instead of printing it helps separate UI from business logic; why all
   random calls must go through the same abstraction; and why testing a factory
   alone does not establish that the products behave correctly.

See `docs/Traceability.md` for the use-case and behavioral test mapping.

See `docs/Verification.md` for the actual verification results and Maven environment limitation.
