package json;

import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class TsvSageReporter {
    /** Writes a header and one row per sage, preserving text and input order. */
    public void report(Path output, List<Sage> sages) throws IOException {
        // Validate before opening/truncating the output file.
        for (Sage sage : sages) {
            row(sage);
        }
        try (BufferedWriter writer = Files.newBufferedWriter(output, StandardCharsets.UTF_8)) {
            writer.write("name\tcity\tbirthDate\tdeathDate\tfamousQuote");
            writer.newLine();
            for (Sage sage : sages) {
                writer.write(row(sage));
                writer.newLine();
            }
        }
    }

    private String row(Sage sage) throws IOException {
        return validateField(sage.getName()) + "\t" + validateField(sage.getCity()) + "\t"
                + validateField(sage.getBirthDate()) + "\t" + validateField(sage.getDeathDate()) + "\t"
                + validateField(sage.getFamousQuote());
    }

    private String validateField(String value) throws IOException {
        if (value == null || value.contains("\t") || value.contains("\n") || value.contains("\r")) {
            throw new IOException("TSV fields must be non-null and contain no tabs or line breaks");
        }
        return value;
    }
}
