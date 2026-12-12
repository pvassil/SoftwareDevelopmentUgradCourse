package bytestreams;

import java.io.IOException;
import java.io.InputStream;
import java.io.ByteArrayOutputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class TsvSageParser {
    public List<Sage> parse(Path input, IoMode mode) throws IOException {
        List<Sage> sages = new ArrayList<Sage>();
        try (InputStream reader = mode.openInput(input)) {
            String header = readLine(reader);
            if (header != null && header.startsWith("\uFEFF")) {
                header = header.substring(1);
            }
            if (!"name\tcity\tbirthDate\tdeathDate\tfamousQuote".equals(header)) {
                throw new IOException("Invalid TSV header at line 1");
            }
            String line;
            int lineNumber = 1;
            while ((line = readLine(reader)) != null) {
                lineNumber++;
                String[] fields = line.split("\t", -1);
                if (fields.length != 5) {
                    throw new IOException("Expected 5 TSV fields at line " + lineNumber);
                }
                for (String field : fields) {
                    if (field.trim().isEmpty()) {
                        throw new IOException("Empty TSV field at line " + lineNumber);
                    }
                }
                sages.add(new Sage(sages.size() + 1, fields[0], fields[1],
                        fields[2], fields[3], fields[4]));
            }
        }
        return sages;
    }

    /** Same byte-at-a-time algorithm in both modes; accepts LF and CRLF. */
    private String readLine(InputStream reader) throws IOException {
        ByteArrayOutputStream line = new ByteArrayOutputStream();
        int character;
        while ((character = reader.read()) != -1) {
            if (character == '\n') {
                break;
            }
            line.write(character);
        }
        if (character == -1 && line.size() == 0) {
            return null;
        }
        String text = new String(line.toByteArray(), StandardCharsets.UTF_8);
        return text.endsWith("\r") ? text.substring(0, text.length() - 1) : text;
    }
}
