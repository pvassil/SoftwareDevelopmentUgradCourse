# Advanced Bookstore

This Java teaching project builds on the Acceptable Bookstore version.

- `ItemFactory` demonstrates factory methods through `createBook()` and `createCD()`.
- A simple Swing GUI and a console client use the same catalog and shopping cart logic, showing how different front ends can share a back end.
- The project includes JUnit 4 and JUnit 5 test suites. See the [JUnit 5 setup notes](src/test/java/bookstore/README-JUnit5.md).

Two book tests intentionally fail in each suite to demonstrate what a failed assertion looks like and why quality assurance matters. They cover a missing title and a negative price. Each suite also includes a failing cart test that uses the wrong item ID. When reading the failures, check the expected and actual results, the input validation, and the test data.
