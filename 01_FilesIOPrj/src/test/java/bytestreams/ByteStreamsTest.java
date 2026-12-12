package bytestreams;

import static org.junit.Assert.*;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import org.junit.Rule;
import org.junit.Test;
import org.junit.rules.TemporaryFolder;

public class ByteStreamsTest {
    @Rule public TemporaryFolder temporary = new TemporaryFolder();

    @Test public void modesProduceIdenticalReportsWithSequentialIds() throws Exception {
        Path input = Paths.get(getClass().getResource("/ancient_greek_sages.tsv").toURI());
        List<String> expected = new ArrayList<String>();
        List<String> source = Files.readAllLines(input, StandardCharsets.UTF_8);
        expected.add("id\t" + source.get(0));
        for (int i = 1; i < source.size(); i++) {
            expected.add(i + "\t" + source.get(i));
        }
        byte[] previous = null;
        for (IoMode mode : IoMode.values()) {
            List<Sage> sages = new TsvSageParser().parse(input, mode);
            assertEquals(7, sages.size());
            assertEquals("Chilon", sages.get(0).getName());
            assertEquals("Nothing in excess.", sages.get(6).getFamousQuote());
            for (int i = 0; i < sages.size(); i++) {
                assertEquals(i + 1, sages.get(i).getId());
            }
            Path output = temporary.newFile().toPath();
            new TsvSageReporter().report(output, sages, mode);
            assertEquals(expected, Files.readAllLines(output, StandardCharsets.UTF_8));
            byte[] actual = Files.readAllBytes(output);
            if (previous != null) { assertArrayEquals(previous, actual); }
            previous = actual;
        }
    }

    @Test public void modesUseActualByteStreamWrappers() throws Exception {
        Path file = temporary.newFile().toPath();
        for (IoMode mode : IoMode.values()) {
            try (InputStream input = mode.openInput(file);
                    OutputStream output = mode.openOutput(file)) {
                assertEquals(mode == IoMode.BUFFERED ? BufferedInputStream.class : FileInputStream.class,
                        input.getClass());
                assertEquals(mode == IoMode.BUFFERED ? BufferedOutputStream.class : FileOutputStream.class,
                        output.getClass());
            }
        }
    }

    @Test public void handlesUtf8CrLfAndFinalLineWithoutNewline() throws Exception {
        Path input = temporary.newFile().toPath();
        Files.write(input, ("\uFEFFname\tcity\tbirthDate\tdeathDate\tfamousQuote"
                + "\r\nΣόλων\tΑθήνα\tc. 630 BCE\tc. 560 BCE\tΜηδέν άγαν.").getBytes(StandardCharsets.UTF_8));
        for (IoMode mode : IoMode.values()) {
            List<Sage> sages = new TsvSageParser().parse(input, mode);
            assertEquals(1, sages.size());
            assertEquals("Σόλων", sages.get(0).getName());
            Path output = temporary.newFile().toPath();
            new TsvSageReporter().report(output, sages, mode);
            assertTrue(new String(Files.readAllBytes(output), StandardCharsets.UTF_8).contains("Μηδέν άγαν."));
        }
    }

    @Test public void rejectsBadHeadersAndRows() throws Exception {
        for (IoMode mode : IoMode.values()) {
            for (String invalid : new String[] {"", "wrong header",
                    "name\tcity\tbirthDate\tdeathDate\tfamousQuote\nOnly a name",
                    "name\tcity\tbirthDate\tdeathDate\tfamousQuote\nName\t\tdate\tdate\tquote"}) {
                Path input = temporary.newFile().toPath();
                Files.write(input, invalid.getBytes(StandardCharsets.UTF_8));
                try {
                    new TsvSageParser().parse(input, mode);
                    fail("Accepted malformed TSV");
                } catch (IOException expected) {
                    assertTrue(expected.getMessage().contains("line"));
                }
            }
        }
    }

    @Test public void headerOnlyInputProducesHeaderOnlyOutput() throws Exception {
        Path input = temporary.newFile().toPath();
        Files.write(input, "name\tcity\tbirthDate\tdeathDate\tfamousQuote".getBytes(StandardCharsets.UTF_8));
        for (IoMode mode : IoMode.values()) {
            List<Sage> sages = new TsvSageParser().parse(input, mode);
            assertTrue(sages.isEmpty());
            Path output = temporary.newFile().toPath();
            new TsvSageReporter().report(output, sages, mode);
            assertEquals(java.util.Collections.singletonList("id\tname\tcity\tbirthDate\tdeathDate\tfamousQuote"),
                    Files.readAllLines(output, StandardCharsets.UTF_8));
        }
    }
}
