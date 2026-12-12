package buffered;

import static org.junit.Assert.*;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.util.List;
import org.junit.Rule;
import org.junit.Test;
import org.junit.rules.TemporaryFolder;

public class ParserTest {
    @Rule public TemporaryFolder temporaryFolder = new TemporaryFolder();

    @Test public void parsesBookFieldsInOrder() throws Exception {
        File input = new File(getClass().getResource("/Books.txt").toURI());
        List<Book> books = new Parser().parse(input.getPath(), "\\|");
        assertEquals(4, books.size());
        assertEquals("Discours de la methode", books.get(0).getTitle());
        assertEquals("Rene Descartes", books.get(0).getAuthor());
        assertEquals(1637, books.get(0).getPublicationYear());
        assertEquals("The Trojan Women", books.get(3).getTitle());
        assertEquals("Euripides", books.get(3).getAuthor());
        assertEquals(-415, books.get(3).getPublicationYear());
    }

    @Test(expected = FileNotFoundException.class)
    public void missingFileFails() throws IOException {
        new Parser().parse(new File(temporaryFolder.getRoot(), "missing.txt").getPath(), "\\|");
    }

    @Test public void emptyFileProducesEmptyList() throws IOException {
        assertTrue(new Parser().parse(temporaryFolder.newFile().getPath(), "\\|").isEmpty());
    }

    @Test public void malformedRecordsIdentifyTheirLine() throws IOException {
        for (String invalid : new String[] {"Only a title", "Title|Author|oops",
                "Title|Author|", "Title||2000", "Title|Author|2000|extra"}) {
            File input = temporaryFolder.newFile();
            Files.write(input.toPath(), ("Valid|Author|100\n" + invalid).getBytes(StandardCharsets.UTF_8));
            try {
                new Parser().parse(input.getPath(), "\\|");
                fail("Expected malformed record to fail: " + invalid);
            } catch (IOException e) {
                assertTrue(e.getMessage(), e.getMessage().contains("line 2"));
            }
        }
    }
}
