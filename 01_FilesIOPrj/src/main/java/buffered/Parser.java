package buffered;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class Parser {
    /** Reads title, author and integer year. The delimiter is a regular expression. */
    public List<Book> parse(String inputFilePath, String delimiter) throws IOException {
        List<Book> books = new ArrayList<Book>();
        try (BufferedReader input = new BufferedReader(new FileReader(inputFilePath))) {
            String line;
            int lineNumber = 0;
            while ((line = input.readLine()) != null) {
                lineNumber++;
                String[] fields = line.split(delimiter, -1);
                if (fields.length != 3 || fields[0].trim().isEmpty() || fields[1].trim().isEmpty()) {
                    throw new IOException("Invalid book at line " + lineNumber
                            + ": expected title, author and publication year");
                }
                try {
                    int year = Integer.parseInt(fields[2].trim());
                    books.add(new Book(fields[0].trim(), fields[1].trim(), year));
                } catch (NumberFormatException e) {
                    throw new IOException("Invalid publication year at line " + lineNumber, e);
                }
            }
        }
        return books;
    }
}
