package json;

import static org.junit.Assert.*;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Collections;
import java.util.List;
import org.junit.Rule;
import org.junit.Test;
import org.junit.rules.TemporaryFolder;

public class JsonSagesTest {
    @Rule public TemporaryFolder temporary = new TemporaryFolder();

    @Test public void convertsFixtureToExpectedTsv() throws Exception {
        Path input = Paths.get(getClass().getResource("/ancient_greek_sages.json").toURI());
        List<Sage> sages = new JsonSageParser().parse(input);
        assertEquals(7, sages.size());
        assertEquals("Chilon", sages.get(0).getName());
        assertEquals("Sparta", sages.get(0).getCity());
        assertEquals("c. 600 BCE", sages.get(0).getBirthDate());
        assertEquals("c. 520 BCE", sages.get(0).getDeathDate());
        assertEquals("Nothing in excess.", sages.get(6).getFamousQuote());
        Path output = temporary.newFile().toPath();
        new TsvSageReporter().report(output, sages);
        Path expected = Paths.get(getClass().getResource("/ancient_greek_sages.tsv").toURI());
        assertEquals(Files.readAllLines(expected, StandardCharsets.UTF_8),
                Files.readAllLines(output, StandardCharsets.UTF_8));
    }

    @Test public void rejectsMalformedAndIncompleteJson() throws Exception {
        for (String invalid : new String[] {"{", "null", "{}", "[null]", "[{}]",
                "[{\"name\":42}]", "[] trailing"}) {
            Path input = temporary.newFile().toPath();
            Files.write(input, invalid.getBytes(StandardCharsets.UTF_8));
            try {
                new JsonSageParser().parse(input);
                fail("Accepted invalid JSON: " + invalid);
            } catch (IOException expected) {
                assertNotNull(expected.getMessage());
            }
        }
    }

    @Test public void emptyArrayProducesHeaderOnly() throws Exception {
        Path input = temporary.newFile().toPath();
        Files.write(input, "[]".getBytes(StandardCharsets.UTF_8));
        Path output = temporary.newFile().toPath();
        new TsvSageReporter().report(output, new JsonSageParser().parse(input));
        assertEquals(Collections.singletonList("name\tcity\tbirthDate\tdeathDate\tfamousQuote"),
                Files.readAllLines(output, StandardCharsets.UTF_8));
    }

    @Test public void preservesUnicodeAndRejectsTabsBeforeOverwriting() throws Exception {
        Path output = temporary.newFile().toPath();
        new TsvSageReporter().report(output, Collections.singletonList(
                new Sage("Σόλων", "Αθήνα", "630 BCE", "560 BCE", "Μηδέν άγαν.")));
        assertTrue(new String(Files.readAllBytes(output), StandardCharsets.UTF_8).contains("Σόλων"));
        byte[] before = Files.readAllBytes(output);
        try {
            new TsvSageReporter().report(output, Collections.singletonList(
                    new Sage("Solon", "Athens", "630 BCE", "560 BCE", "a\tb")));
            fail("Embedded tabs must not create extra columns");
        } catch (IOException expected) {
            assertArrayEquals(before, Files.readAllBytes(output));
        }
    }
}
