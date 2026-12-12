package characterstreams;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Arrays;
import java.util.List;

/** The original string-list example, separate from the book workflow. */
public class SagesApp {
    public static void main(String[] args) throws IOException {
        Files.createDirectories(Paths.get("target"));
        List<String> sages = Arrays.asList(
                "Chilon", "Anacharsis", "Cleobulus", "Pittacus", "Bias", "Thales", "Solon");
        new StringReporter().reportToTabbedTextFile("target/ReportOfStrings.txt", sages);
    }
}
