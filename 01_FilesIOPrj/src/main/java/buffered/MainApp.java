package buffered;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;

/** Demonstrates the complete file -> books -> report workflow. */
public class MainApp {
    public static void main(String[] args) throws IOException {
        Files.createDirectories(Paths.get("target"));
        // Happy day: use the parsed objects to produce the report.
        processInputFile("src/main/resources/Books.txt", "\\|", "target/ReportOfBooks.txt");
        // Rainy day: demonstrate a missing input file.
        processInputFile("ThisFileDoesNotExist.txt", "\\|", "target/MissingBooksReport.txt");
    }

    private static void processInputFile(String inputPath, String delimiter, String reportPath) {
        Parser parser = new Parser();
        Reporter reporter = new Reporter();
        try {
            List<Book> books = parser.parse(inputPath, delimiter);
            reporter.reportToTabbedTextFile(reportPath, books);
            System.out.println("Read " + books.size() + " books from " + inputPath);
            if (!books.isEmpty()) {
                System.out.println("Report written to " + reportPath);
            }
        } catch (FileNotFoundException e) {
            System.err.println("File not found: " + e.getMessage());
        } catch (IOException e) {
            System.err.println("Could not process books: " + e.getMessage());
        }
    }
}
