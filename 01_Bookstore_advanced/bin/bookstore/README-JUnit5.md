# JUnit 5 copies

The four `*JUnit5Test.java` files copy the original JUnit 4 tests. Run
`AllTestsFullJUnit5` to execute only these copies, or run each new class separately.
All original files and the Eclipse configuration have been preserved.

The copies use Jupiter assertions and `@Test`, replace `@Before` with
`@BeforeEach` and `@BeforeClass` with `@BeforeAll`, and move assertion messages
to the last argument. Expected values and numeric tolerances are unchanged.
The suite uses the JUnit Platform `@Suite` and `@SelectClasses` annotations.

## Setup

The checked-in `.classpath` currently provides only JUnit 4. In Eclipse, add
the JUnit 5 library through Project Properties > Java Build Path > Libraries >
Add Library > JUnit. Keep JUnit 4 available so the original sources still compile.
The new tests require `junit-jupiter-api` for compilation and
`junit-jupiter-engine` at runtime. The suite additionally requires
`junit-platform-suite-api` and `junit-platform-suite-engine` with their
transitive dependencies. Use matching JUnit 5 / Platform versions (for example,
Jupiter 5.10.2 and Platform 1.10.2). If the Eclipse library lacks the suite
modules, add those dependencies separately.

Run the new suite with the JUnit 5 runner. A broad package run may execute both
generations of tests when the Vintage engine is present.

## Expected results

There are 14 tests, including three intentional failures preserved from the
teaching examples:

- `BookJUnit5Test.testBookNoTitle`: construction still produces an object.
- `BookJUnit5Test.testBookNegativePrice`: construction still produces an object.
- `ShoppingCartJUnit5Test.testRemoveItem`: removes ID 0 after adding ID 9.

These examples remain enabled; a successful migration does not make them pass.

Reference: [JUnit 5 user guide](https://docs.junit.org/5.10.2/user-guide/).
