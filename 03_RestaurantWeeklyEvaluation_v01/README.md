# Weekly Restaurant Evaluation — v01

The application reads [dish, employee, and order data](input/), calculates weekly statistics, and generates [reports](output/). This version includes both Swing and JavaFX interfaces.

## Running in Eclipse

Import the project with JDK 17 and JUnit 4. Keep the JavaFX JARs in [lib](lib/) on the build path. Run `userViews.swing.ApplicationMainGUI` as a Java application from the project directory. Run `tests.AllTests` as a JUnit test suite.

To try JavaFX, launch `userViews.javafx.ApplicationMainGUI` with the following VM arguments, replacing the path with your JavaFX SDK’s `lib` directory.

```text
--module-path "/path/to/javafx-sdk/lib" --add-modules javafx.controls,javafx.fxml
```

## Project materials

Follow the [requirements and use cases](requirements/) through the [design](design/) and [Java source](src/). The project also includes [API documentation](doc/) and [test design materials](testDesign/).
