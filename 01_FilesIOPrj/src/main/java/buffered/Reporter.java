package buffered;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.List;

public class Reporter {
    /** Writes numbered tab-separated records. An empty list leaves the file untouched. */
    public void reportToTabbedTextFile(String filePath, List<Book> books) throws IOException {
        if (books.isEmpty()) {
            return;
        }
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath, false))) {
            int number = 1;
            for (Book book : books) {
                writer.write(number + ".\t" + book.getTitle() + "\t"
                        + book.getAuthor() + "\t" + book.getPublicationYear());
                writer.newLine();
                number++;
            }
            writer.write("--End--");
            writer.newLine();
        }
    }
}
