# Pizzeria Skeleton v03

Compared with v02, v03 keeps the public method signatures and tightens the
rules for accepting orders. Both report formats now guarantee the same order
of pizza types.

## Order validation

- `Order` accepts only `super` and `duper` (case-sensitive). At the unchanged
  unit price of 10, valid quantities range from 1 to 214,748,364 inclusive.
  The upper bound keeps the order price within the Java `int` range.
- Invalid constructor arguments throw `IllegalArgumentException`.
  `PizzariaEngine.addOrder(...)` catches this exception and returns `false`
  without storing the order. In v02 the engine checked only that the
  quantity was positive.
- `PizzaTypeSummary` now rejects null names and names that are empty after
  trimming whitespace.

## Reports and implementation

- Extracted the duplicated aggregation logic into `computeSummaries()`.
  Both report methods use it to calculate counts and revenue.
- Replaced `HashMap` with `LinkedHashMap` to preserve first appearance.
  Orders for `duper`, `super`, then `duper` yield two summaries, with
  `duper` first.
- Used `Math.addExact` for order counts, pizza counts and revenue. Even when
  each order is valid, a per-type total can exceed the `int` range. Both
  report methods now throw `ArithmeticException` in that case.
- Made the order fields and the engine's list reference `final`. The engine
  can still append orders and continues to return a defensive copy from
  `getAllOrders()`.
- Expanded the interface and factory documentation. Removed extra blank
  lines after the report headings in `ClientApp`.

## Tests

The JUnit 4 suite grew from 7 to 19 tests.

| Test class | Added | Coverage added |
| --- | ---: | --- |
| `OrderTest` | 6 | Empty, null and unknown types, zero and negative quantities, price overflow |
| `PizzaTypeSummaryTest` | 2 | Null and blank names |
| `PizzariaEngineTest` | 4 | Rejected orders leave state unchanged, structured totals and ordering agree with concise output, empty reports, aggregate overflow |
