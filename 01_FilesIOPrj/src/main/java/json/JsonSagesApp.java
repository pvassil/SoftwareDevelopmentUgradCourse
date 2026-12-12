package json;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

public class JsonSagesApp {
    public static void main(String[] args) throws IOException {
        if (args.length != 0 && args.length != 2) {
            throw new IllegalArgumentException("Usage: JsonSagesApp [input.json output.tsv]");
        }
        Path input = Paths.get(args.length == 0
                ? "src/test/resources/ancient_greek_sages.json" : args[0]);
        Path output = Paths.get(args.length == 0 ? "target/sages-from-json.tsv" : args[1]);
        if (input.toAbsolutePath().normalize().equals(output.toAbsolutePath().normalize())
                || (Files.exists(output) && Files.isSameFile(input, output))) {
            throw new IOException("Input and output must be different files");
        }
        List<Sage> sages = new JsonSageParser().parse(input);
        Files.createDirectories(output.toAbsolutePath().getParent());
        new TsvSageReporter().report(output, sages);
        System.out.println("Wrote " + sages.size() + " sages to " + output);
    }
}
