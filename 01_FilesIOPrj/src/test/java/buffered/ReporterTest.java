package buffered;

import static org.junit.Assert.*;
import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import org.junit.Rule;
import org.junit.Test;
import org.junit.rules.TemporaryFolder;

public class ReporterTest {
    @Rule public TemporaryFolder temporaryFolder = new TemporaryFolder();

    @Test public void reportsParsedBooks() throws Exception {
        File input = new File(getClass().getResource("/Books.txt").toURI());
        List<Book> books = new Parser().parse(input.getPath(), "\\|");
        File output = temporaryFolder.newFile();
        Files.write(output.toPath(), "Old contents must be replaced".getBytes(StandardCharsets.UTF_8));
        new Reporter().reportToTabbedTextFile(output.getPath(), books);
        assertEquals(Arrays.asList(
                "1.\tDiscours de la methode\tRene Descartes\t1637",
                "2.\tThe Meditations\tMarcus Aurelius\t180",
                "3.\tThe Bacchae\tEuripides\t-405",
                "4.\tThe Trojan Women\tEuripides\t-415",
                "--End--"), Files.readAllLines(output.toPath(), StandardCharsets.UTF_8));
    }

    @Test public void emptyListLeavesFileUntouched() throws IOException {
        File output = new File(temporaryFolder.getRoot(), "report.txt");
        Reporter reporter = new Reporter();
        reporter.reportToTabbedTextFile(output.getPath(), Collections.<Book>emptyList());
        assertFalse(output.exists());
        Files.write(output.toPath(), "Existing report".getBytes(StandardCharsets.UTF_8));
        reporter.reportToTabbedTextFile(output.getPath(), Collections.<Book>emptyList());
        assertEquals("Existing report", new String(Files.readAllBytes(output.toPath()), StandardCharsets.UTF_8));
    }

    @Test(expected = IOException.class)
    public void unwritableOutputFails() throws IOException {
        new Reporter().reportToTabbedTextFile(temporaryFolder.getRoot().getPath(),
                Arrays.asList(new Book("Title", "Author", 2000)));
    }
}
