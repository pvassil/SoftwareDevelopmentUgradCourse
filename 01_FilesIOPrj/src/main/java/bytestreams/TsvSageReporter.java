package bytestreams;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.util.List;

public class TsvSageReporter {
    public void report(Path output, List<Sage> sages, IoMode mode) throws IOException {
        //pass all objects once and validate their contents
    	for (Sage sage : sages) {
            toValidatedString(sage);
        }
    	//output objects to target file
        try (OutputStream writer = mode.openOutput(output)) {
            writeLine(writer, "id\tname\tcity\tbirthDate\tdeathDate\tfamousQuote");
            for (Sage sage : sages) {
                writeLine(writer, toValidatedString(sage));
            }
        }
    }

    private String toValidatedString(Sage sage) throws IOException {
        return sage.getId() + "\t" + validateField(sage.getName()) + "\t" + validateField(sage.getCity()) + "\t"
                + validateField(sage.getBirthDate()) + "\t" + validateField(sage.getDeathDate()) + "\t"
                + validateField(sage.getFamousQuote());
    }

    private String validateField(String value) throws IOException {
        if (value == null || value.contains("\t") || value.contains("\n") || value.contains("\r")) {
            throw new IOException("TSV fields must be non-null and contain no tabs or line breaks");
        }
        return value;
    }

    /** Intentionally small writes to demonstrate what the buffering wrapper changes. */
    private void writeLine(OutputStream writer, String line) throws IOException {
        for (byte value : line.getBytes(StandardCharsets.UTF_8)) {
            writer.write(value & 0xff);
        }
        writer.write('\n');
    }
}
