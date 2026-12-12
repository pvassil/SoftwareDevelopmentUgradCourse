# Restaurant Weekly Evaluation

A Java 17 teaching project for undergraduate software development. The application reads a restaurant's staff roster, menu and orders for one week. It calculates dish ratings, preparation times and employee salaries, then writes employee and dish reports in plain text and HTML.

The central design question is **how can the application request a report without knowing how to write HTML?** Follow one order through the program, then compare the two implementations of the reporting interface.

## Build and run

Install a JDK (Java 17 or later) and Apache Maven. Open a terminal in the project root, alongside [pom.xml](pom.xml). The application resolves input and output paths from this working directory.

```sh
mvn test
java -cp target/classes app.simpleTryUserMain
```

Maven compiles the application and runs the JUnit 4 tests. The second command runs the console application. With the supplied data, look for this summary (spacing simplified).

```text
Emps: 4    Dishes: 7    Orders: 10    TotalGain: 21.0    AvgStars: 3.9285714285714284
```

For the Swing desktop application, run the following command after compilation.

```sh
java -cp target/classes app.ApplicationMainGUI
```

**In Eclipse**, import the project via **File → Import → Maven → Existing Maven Projects**. Select the folder containing `pom.xml`, configure a Java 17 JDK and run either main class as a **Java Application**. Keep the project root as the working directory.

### Find the reports

Both entry points write to [src/main/resources/output/](src/main/resources/output/). Each run replaces the four files with the same names. Open the HTML files in a browser.

| Report | Plain text | HTML |
| --- | --- | --- |
| Employees | `empReport.txt` | `Emps.html` |
| Dishes | `dishReport.txt` | `Dishes.html` |

If input files cannot be opened, check the working directory printed at the start of the console run. If reports are missing, check that the destination folder exists and is writable.

## Trace one dish from input to output

The files in [src/main/resources/input/](src/main/resources/input/) use **tab-separated fields** with a header row. When editing the samples, preserve the tabs and match names exactly, including case.

| File | Columns in order | How the records connect |
| --- | --- | --- |
| [employees.txt](src/main/resources/input/employees.txt) | Name, Middle, FullName, role | An order's ChefName matches Name. |
| [dishes.txt](src/main/resources/input/dishes.txt) | Id, Name, Cost, Price | An order's DishName matches Name. |
| [orders.txt](src/main/resources/input/orders.txt) | Id, DishName, ChefName, TimeToMake, Stars | Each row links one dish to the employee who prepared it. |

Find **Ribs** in the menu and orders 1 and 8 in the order file.

| Order | Employee | TimeToMake | Stars |
| --- | --- | ---: | ---: |
| 1 | Tony | 2.5 | 3 |
| 8 | Geezer | 1.5 | 5 |

The menu lists a cost of 2.50 and a price of 5.00. The gain per serving is therefore 2.50. The two orders give an average preparation time of (2.5 + 1.5) / 2 = 2.0 and an average rating of (3 + 5) / 2 = 4.0. Compare your calculation with the first line of `dishReport.txt`.

```text
Ribs    Gain: 2.5    avgTime: 2.0    stars:4.0
```

**How to read the weekly totals.** The engine adds each menu dish's gain once, so Ribs contributes 2.50 even though it was ordered twice. The engine also averages the seven dish ratings, giving every dish equal weight. A dish ordered twice has the same influence on the weekly rating as a dish ordered once.

## Read the code by package

Start in [simpleTryUserMain.java](src/main/java/app/simpleTryUserMain.java). The console application asks a factory for a controller and calls one method on the returned interface.

```java
IMainController controller = new MainControllerFactory().createMainController();
controller.performRestaurantAssessment();
```

| Package | Responsibility | Start reading here |
| --- | --- | --- |
| [app](src/main/java/app/) | Start the console or Swing application | [ApplicationMainGUI](src/main/java/app/ApplicationMainGUI.java) |
| [controller](src/main/java/controller/) | Coordinate loading, calculation and reporting | [IMainController](src/main/java/controller/IMainController.java), [MainControllerFactory](src/main/java/controller/MainControllerFactory.java) |
| [load](src/main/java/load/) | Read the three files and connect orders to employees and dishes | [IFullDataLoader](src/main/java/load/IFullDataLoader.java), [FullDataLoaderFactory](src/main/java/load/FullDataLoaderFactory.java) |
| [model](src/main/java/model/) | Represent the restaurant and implement its calculation rules | [MenuDish](src/main/java/model/MenuDish.java), [Employee](src/main/java/model/Employee.java), [WeeklyStats](src/main/java/model/WeeklyStats.java) |
| [reporting](src/main/java/reporting/) | Write the calculated results in the requested format | [IReportGenerator](src/main/java/reporting/IReportGenerator.java), [ReporterFactory](src/main/java/reporting/ReporterFactory.java) |

### Why does the order of operations matter?

Follow `performRestaurantAssessment` in [MainEngine](src/main/java/controller/MainEngine.java).

1. `loadAllData` uses the loader to build the lists and associate each order with its dish and employee.
2. `computeAllStats` calculates dish statistics, updates `WeeklyStats` and then calculates employee statistics. The [chef de cuisine's bonus](src/main/java/model/ChefDeCuisine.java) depends on the weekly rating and gain, so those values must be ready first.
3. `createReports` runs once for text and once for HTML. Both reporters receive the same calculated data.

### What does the interface hide?

The **interface** specifies the operations available to callers. The **factory** selects and constructs an implementation. The concrete reporters have **package-private** visibility, so code in `controller` cannot construct them directly.

Here is the essential interaction inside `MainEngine.createReports`, with the return-code checks omitted.

```java
IReportGenerator reporter = new ReporterFactory().createReporter(mode);
reporter.reportOnDishes(menu, targetFolder);
reporter.reportOnEmps(personnel, targetFolder);
```

The engine selects a format by passing `"ReportGeneratorForFiles"` or `"ReportGeneratorForHTML"`. The method calls stay the same. Compare [the text writer](src/main/java/reporting/ReportGeneratorForFiles.java) with [the HTML writer](src/main/java/reporting/ReportGeneratorForHTML.java) to see where the formatting decisions live.

### Choose a different output folder

Create a writable folder such as `reports/week-01` first. In the console example, replace the no-argument assessment call with the following call.

```java
mainEngine.performRestaurantAssessment("reports/week-01");
```

The controller passes the folder to both reporters. The filenames stay the same. The supplied entry points use the default folder and do not read a folder from command-line arguments.

## Test and extend the example

The [test sources](src/test/java/) mirror the production packages. The [test inputs](src/test/resources/input/) include a smaller example with two employees, four dishes and four orders. Run just the reporting and controller tests with the following command.

```sh
mvn "-Dtest=ReportGeneratorTest,MainEngineTest" test
```

- [ReportGeneratorTest](src/test/java/reporting/ReportGeneratorTest.java) sends employee and dish reports to separate temporary folders. It checks both implementations through the same interface.
- [MainEngineTest](src/test/java/controller/MainEngineTest.java) runs the full assessment and checks that all four files contain data in the requested folder.

**Practice exercise — add CSV reports.** Start by writing a test that asks the factory for a CSV reporter and checks a header and one data row. Implement `IReportGenerator` in a package-private class, add the new choice to `ReporterFactory` and request the format in `MainEngine`. Run the full suite. Which classes needed to know about CSV? Which parts of the program could you leave untouched?

## Course materials

- [Requirements](docs/00_requirements/01_WeeklyEvaluationRestaurant.pdf) and [use case](docs/00_requirements/03_WeeklyEvaluationRestaurant_UseCase.pdf)
- [Test design](docs/01_testDesign/testDesign.docx)
- [Architectural highlights](docs/02_design/ArchitecturalHighlights.pdf), [package diagram](docs/02_design/plantuml/pkg_plantUML.png) and [class diagram](docs/02_design/plantuml/class_plantUML.png)
- [Change log](ChangeLog.md)

## License

[MIT License](LICENCE) © 2017 Panos Vassiliadis.
