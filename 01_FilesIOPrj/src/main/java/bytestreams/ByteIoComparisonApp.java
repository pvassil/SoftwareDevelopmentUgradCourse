package bytestreams;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Arrays;
import java.util.List;

public class ByteIoComparisonApp {
    public static void main(String[] args) throws IOException {
        if (args.length != 0 && args.length != 2) {
            throw new IllegalArgumentException("Usage: ByteIoComparisonApp [input.tsv output-directory]");
        }
        Path input = Paths.get(args.length == 0
                ? "src/test/resources/ancient_greek_sages.tsv" : args[0]);
        Path directory = Paths.get(args.length == 0 ? "target" : args[1]);
        Path buffered = directory.resolve("sages-buffered.tsv");
        Path unbuffered = directory.resolve("sages-unbuffered.tsv");
        for (Path output : Arrays.asList(buffered, unbuffered)) {
            if (input.toAbsolutePath().normalize().equals(output.toAbsolutePath().normalize())
                    || (Files.exists(output) && Files.isSameFile(input, output))) {
                throw new IOException("Input and output must be different files");
            }
        }
        Files.createDirectories(directory);
        run(input, buffered, IoMode.BUFFERED);
        run(input, unbuffered, IoMode.UNBUFFERED);
        if (!Arrays.equals(Files.readAllBytes(buffered), Files.readAllBytes(unbuffered))) {
            throw new IOException("The two modes produced different reports");
        }
        System.out.println("Reports are identical. Times are illustrative, not a benchmark.");
        System.out.println("Unbuffered means direct FileInputStream/FileOutputStream; the OS may still buffer.");
    }

    private static void run(Path input, Path output, IoMode mode) throws IOException {
        long start = System.nanoTime();
        List<Sage> sages = new TsvSageParser().parse(input, mode);
        long parsed = System.nanoTime();
        new TsvSageReporter().report(output, sages, mode);
        long reported = System.nanoTime();
        System.out.printf("%s: %d sages; read/parse %.3f ms; write/close %.3f ms -> %s%n",
                mode, sages.size(), (parsed - start) / 1_000_000.0,
                (reported - parsed) / 1_000_000.0, output);
    }
}
