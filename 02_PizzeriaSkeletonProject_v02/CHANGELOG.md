# Pizzeria Skeleton v02

Compared with v01, v02 introduces a public engine interface and gives clients
two ways to display the same per-type sales figures.

## Migrating from v01

| v01 | v02 |
| --- | --- |
| `new PizzariaEngine()` | `new PizzariaEngineFactory().createPizzariaEngine()` |
| `PizzariaEngine` as the client variable type | `PizzariaEngineInterface` |
| `produceReport()` | `produceConciseReport()` |
| `getSummaryPrice()` and `setSummaryPrice(...)` | `getTotalRevenue()` and `setTotalRevenue(...)` |
| `getSummaryCost()=` in report text | `getTotalRevenue()=` |

The concrete engine is now package-private. Clients outside `engine` must
use the factory and interface. Order validation and pricing are unchanged.

## Reporting

- Added `produceStructuredReport()`, which returns a
  `Collection<PizzaTypeSummaryInterface>`. Clients can read the type, order
  count, pizza count and total revenue without parsing report strings.
- `PizzaTypeSummary` implements the new `dom2app` interface. The interface
  exposes getters while the concrete class retains its setters.
- `ClientApp` prints both the concise strings and a multiline report built
  from the structured results.
- Each report method independently aggregates orders using a `HashMap`.
  Neither method guarantees the order of pizza types.

## Tests and resources

- The JUnit 4 suite remains at 7 tests. Updated the concise report assertions
  for the renamed method and revenue label. Suppressed unused-variable
  warnings in `PizzaTypeSummaryTest`.
- Added the [revised requirements](src/main/resources/01_PizzeriaSkeletonPrj_ReqsImproved.docx).
