# Test traceability (JUnit 5)

The original requirements and use cases are preserved under
`original/requirements/`. The matrix below replaces the historical matrix.

| Test class | UC 1: Construct bicycle | UC 2: Simulate race | Purpose |
|---|:---:|:---:|---|
| BrakesTest | X | X | Construction, both formulas, damage decisions, thresholds |
| PedalsTest | X | X | Construction, both formulas, damage decisions |
| BicycleManagerTest | X | X | Initial state, all combinations, acceleration, braking, time, damage, reset, invalid configuration |
| RaceWithStagesTest | X | X | Registration, four-part integration scenarios, elimination, winner, edge cases, repeated execution |
| BicycleSimpleApplicationTest | X | X | Menu interaction, input validation, user-visible reporting |
| DiceTest | | X | Contract of random dice and deterministic test double |

## Coverage by requirement and rule

| Requirement or clarification | Relevant tests |
|---|---|
| UC 1: each component type constructed correctly | BrakesTest.factoryCreatesBothTypesBehindInterface; PedalsTest.factoryCreatesBothTypesBehindInterface |
| UC 1: assembly with name and initial velocity | BicycleManagerTest.initialState, allFourConfigurations |
| UC 1: registration snapshot and roster size | RaceWithStagesTest.registrationReportsAcceptedConfigurationAndCount |
| UC 2: time and reset results | BicycleManagerTest.computeTimeReturnsAccumulatedTime, resettingRestoresInitialState |
| UC 2: pedal failure through the race port | RaceWithStagesTest.pedalFailureIsReportedThroughThePort |
| UC 1: invalid registration rejected | BicycleManagerTest.invalidAssemblyRejected, invalidNumericInputsRejectedWithoutModifyingState; RaceWithStagesTest.invalidRegistrationDoesNotAddContestant |
| UC 1: original demonstration bicycles | RaceWithStagesTest.demoConfigurationRegistersThreeBicycles |
| UC 2: both pedal and brake formulas | BrakesTest.brakingFormulas; PedalsTest.speedFormulasIncludingZeroRate; BicycleManagerTest.allFourConfigurations |
| UC 2: velocity update, lower bound and elapsed time | BicycleManagerTest.excessiveBrakingClampsVelocityToZero, timeAccumulatesAcrossPartsUsingCurrentVelocity, zeroVelocityAndZeroDistanceHaveDefinedBehavior |
| UC 2: damage checks below, equal to and above threshold | BrakesTest.niceBrakesFailBelowAndAtThresholdButNotAbove; PedalsTest.simplePedalsFailBelowAndAtThresholdButNotAbove |
| UC 2: invalid threshold and bounds | BrakesTest.invalidThresholdThrowsWithoutRolling, thresholdLimitsRetainOriginalInclusiveComparison |
| UC 2: premium parts do not fail and do not roll | BrakesTest.duperBrakesNeverFailOrRoll; PedalsTest.zuperPedalsNeverFailOrRoll; BicycleManagerTest.failureProofComponentsDoNotRollTheDice |
| UC 2: all four damage status outcomes | BicycleManagerTest.damageChecksBothComponentsExactlyOnce |
| UC 2: four-part simulation, correct factors, accumulated time and minimum-time winner | RaceWithStagesTest.completeRaceComputesRatesForcesVelocityTimeAndWinner |
| UC 2: damage causes elimination and exactly one sampled status is reported | RaceWithStagesTest.damageEliminatesContestantAndReportsTheSameCheck, finalPartDamageDisqualifiesOtherwiseFastestContestant; BicycleSimpleApplicationTest.reportsDamageAndWinnerWithoutRollingAgain |
| UC 2: no winner when empty, everyone fails or all times are infinite | RaceWithStagesTest.emptyRaceHasNoWinnerAndDoesNotRoll, allContestantsBrokenNoWinner, allInfiniteTimesProduceNoWinner |
| UC 2: deterministic tie rule | RaceWithStagesTest.tieSelectsEarlierRegisteredContestant |
| UC 2: reruns reset state and restore removed contestants | BicycleManagerTest.resettingRestoresInitialState; RaceWithStagesTest.secondRaceStartsFreshAndRestoresPreviouslyEliminatedContestant |
| UC 1 & UC 2: console messages and invalid inputs | BicycleSimpleApplicationTest.reportsDamageAndWinnerWithoutRollingAgain, acceptsInvalidMenuInputAndEmptyRace, retriesInvalidConfigurationInput |
| UC 1 & UC 2: registration errors, adding riders between races | AppControllerTest (all tests) |
| UC 2: shared stage, damage and winner text | RaceReportFormatterTest (all tests) |
| Test infrastructure: dice contract and exact consumption | DiceTest (all tests); FixedDice.assertExhausted throughout |

The purpose is functional and regression testing, not to claim exhaustive path
coverage. The parameterized tests cover multiple concrete cases. No probabilistic
assertion about the frequency of random failures is used.
