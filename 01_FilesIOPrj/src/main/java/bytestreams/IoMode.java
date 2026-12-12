package bytestreams;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.IOException;
import java.nio.file.Path;

/** Explicit byte buffering versus direct file streams. */
public enum IoMode {
    BUFFERED, UNBUFFERED;

    public InputStream openInput(Path path) throws IOException {
        InputStream input = new FileInputStream(path.toFile());
        return this == BUFFERED ? new BufferedInputStream(input) : input;
    }

    public OutputStream openOutput(Path path) throws IOException {
        OutputStream output = new FileOutputStream(path.toFile());
        return this == BUFFERED ? new BufferedOutputStream(output) : output;
    }
}
