# File I/O examples

## Start here: reading and writing files

A Java program keeps its objects in memory while it runs. Files let us keep data
after the program ends and exchange it with other programs. **Input** means
reading data into the program; **output** means writing data out. Together these
operations are called **I/O**.

These examples show how to open a file, read or write its contents, and close it.
You can study the Java classes first; Maven and project setup are explained later.

### Bytes and characters

Every file stores bytes. A **byte stream**, such as `FileInputStream` or
`FileOutputStream`, reads or writes those bytes. Byte streams can handle text
files as well as images and other binary files. For text, we need an **encoding**
to translate between bytes and characters. UTF-8 is the encoding used explicitly
in the JSON and byte-stream examples. One character can occupy several bytes.

A **character stream**, such as `FileReader` or `FileWriter`, handles text as
characters. This makes it convenient to work with words and lines. The reader
or writer handles the conversion to or from bytes. The older book and string-list
examples use these classes with the computer's default encoding.

### What buffering changes

A **buffer** is a temporary area in memory. Instead of passing each small read or
write directly to the underlying stream, a buffered stream collects or fetches
larger groups of data. This can reduce the overhead of many small operations.

Java provides buffering for both kinds of stream:

| Working with | Basic file classes | Buffering wrappers |
| --- | --- | --- |
| Bytes | `FileInputStream`, `FileOutputStream` | `BufferedInputStream`, `BufferedOutputStream` |
| Characters | `FileReader`, `FileWriter` | `BufferedReader`, `BufferedWriter` |

For example, `new BufferedWriter(new FileWriter(filePath))` puts a character
buffer around a file writer. `BufferedReader` also provides `readLine()`,
which returns one line of text at a time.

Buffering is a separate choice from bytes versus characters: both can be
buffered. It changes how data is transferred, not what the report should contain.

### From file contents to Java objects

Reading text and understanding its meaning are separate steps. **Parsing**
means interpreting the input: for example, splitting a book record into its
title, author and publication year.

Most examples here follow this sequence:

```text
Input file -> parser -> List of objects -> reporter -> output file
```

A `Book` or `Sage` is a simple class holding the data for one record. A
`List<Book>` or `List<Sage>` holds several records in order. The reporter reads
the objects' fields and formats them for the output file. This keeps file
reading, data storage and report writing in separate classes.

The files use several formats:

- **Pipe-separated text:** the book input uses `title|author|year`.
- **TSV (tab-separated values):** each line is a record, and actual tab
  characters separate its fields. The sages TSV begins with a header naming
  the columns. In a Java string, `\t` represents a tab.
- **JSON:** fields have names, such as `"name": "Chilon"`. The sages file
  contains an array of objects. Gson, a library used by this project, reads
  JSON syntax so we do not have to implement a JSON reader ourselves.

JSON is a data format, not a third kind of stream. The JSON example reads text
through a character reader and then interprets that text as JSON.

### Closing files and handling errors

Close streams when finished. Closing an output stream also flushes buffered
data: it sends any pending output to the underlying stream. Most examples use
`try (...)`, called **try-with-resources**, to close the stream automatically,
including when an error occurs. The original string-list example calls
`close()` explicitly.

File operations can fail, for example when an input file does not exist or an
output location cannot be written. Java reports these problems using exceptions
such as `IOException`. The parsers also report incorrectly formatted records.

## What each package teaches

A package groups related Java classes. A useful reading order is
`characterstreams`, `buffered`, `bytestreams`, then `json`.

### `characterstreams`: write a list of strings

Start with `SagesApp`. It creates a `List<String>` of ancient sages' names
directly in the program; this example does not read an input file.
`StringReporter` uses `FileWriter` wrapped in `BufferedWriter` to write the
names with increasing numbers and a final `--End--` marker.

Output: `target/ReportOfStrings.txt`.

### `buffered`: read books, store objects, write a report

Start with `MainApp`, then read `Book`, `Parser` and `Reporter`.
`Parser` uses a buffered character reader to read
`src/main/resources/Books.txt`. It creates one `Book` per line and returns
a `List<Book>`. `Reporter` uses a buffered character writer to write the
books as numbered, tab-separated records followed by `--End--`.

Titles and authors keep their original casing. Publication years are integers,
including negative years. An empty input produces an empty list; reporting an
empty list leaves the output file untouched.

Output: `target/ReportOfBooks.txt`. `MainApp` also deliberately tries to read
a nonexistent file to demonstrate error handling.

Despite its short name, this package demonstrates **buffered character
streams**, not buffered byte streams.

### `bytestreams`: compare direct and buffered byte I/O

Start with `ByteIoComparisonApp`. It reads
`src/test/resources/ancient_greek_sages.tsv` twice, using the two choices
defined in `IoMode`:

- `UNBUFFERED`: direct `FileInputStream` and `FileOutputStream`.
- `BUFFERED`: the same kinds of file streams wrapped in
  `BufferedInputStream` and `BufferedOutputStream`.

Both runs use the same parser and reporter. The parser reads bytes one at a
time, decodes each complete line as UTF-8, and creates a `List<Sage>`.
This package's `Sage` holds an ID, name, city, birth date, death date and famous
quote. IDs are assigned from 1 in input order. Approximate dates remain strings.

The reporter adds an `id` column, encodes rows as UTF-8, and writes their bytes.
Outputs: `target/sages-buffered.tsv` and `target/sages-unbuffered.tsv`.

The client checks that the two reports are identical and prints read/parse and
write/close times. These single-run timings illustrate the code's operation;
seven records are too few for a reliable performance comparison. Even without
Java's buffering wrappers, the operating system may cache file data.

### `json`: read structured data and produce TSV

Start with `JsonSagesApp`, then read `JsonSageParser`, `Sage` and
`TsvSageReporter`. Gson reads
`src/test/resources/ancient_greek_sages.json`; the parser checks its fields
and builds a `List<Sage>`. This package's `Sage` has the same five descriptive
fields as the JSON records, without the extra ID used by `bytestreams`.

The reporter writes a header and one tab-separated row per object.
Output: `target/sages-from-json.tsv`, with the same five columns as the
supplied TSV input.

Each TSV example defines its own header and formats rows locally using simple
string concatenation. Empty lists produce header-only TSV reports. These
examples use unquoted fields: tabs or line breaks inside a field are rejected
to avoid introducing accidental columns or rows.

There is no dedicated `nio` example yet. Some clients already use helpers such
as `Path` and `Files` for paths and directories; a separate NIO lesson can be
added later.

## Where the files are

```text
src/main/java/                 Java classes for the examples
src/main/resources/            Sample book and CD inputs
src/test/java/                 Automated tests
src/test/resources/            Test inputs, including the two sages files
src/test/resources/expected/   Preserved sample outputs
target/                       Generated reports and build output
```

The sages clients use the supplied files in `src/test/resources` by default
and leave them unchanged. All clients should run with this project directory
as their **working directory**, the starting point for relative paths such as
`src/main/resources/Books.txt`.

## Maven: building and running the project

Maven is a tool that compiles Java source files, obtains required libraries,
and runs automated tests. Its project settings are in `pom.xml`. This project
uses Maven's standard folder layout and targets Java 8.

The extra libraries are Gson for JSON handling and JUnit for automated tests.
You do not need to understand Maven's configuration to study the I/O examples.

With Maven and a JDK installed, run these commands from the project directory:

```sh
mvn clean test
java -cp target/classes characterstreams.SagesApp
java -cp target/classes buffered.MainApp
java -cp target/classes bytestreams.ByteIoComparisonApp
mvn exec:java "-Dexec.mainClass=json.JsonSagesApp"
```

`mvn clean test` removes old build output, compiles the code, and runs the
tests. It also removes generated reports under `target`; running the clients
creates them again. Use it after package moves to discard old compiled classes.
In the `java` commands, `-cp target/classes` tells Java where to find compiled
classes. The JSON client is launched through Maven so Gson is available too.

Tests load their inputs from the test resources and use temporary directories
for report output. The files under `expected` are preserved samples and are
not regenerated by tests.

Optional arguments select another input and output destination:

```sh
mvn exec:java "-Dexec.mainClass=json.JsonSagesApp" "-Dexec.args=src/test/resources/ancient_greek_sages.json target/custom-sages.tsv"
java -cp target/classes bytestreams.ByteIoComparisonApp src/test/resources/ancient_greek_sages.tsv target/comparison
```

## Eclipse setup

Import `pom.xml` via **File > Import > Maven > Existing Maven Projects** with
m2e installed, or refresh the existing project and use **Maven > Update Project**.
The Maven classpath container supplies Gson and JUnit. Main/test source and
resource folders have separate outputs under `target`.

After setup, open a client class such as `characterstreams.SagesApp` and select
**Run As > Java Application**. Set its working directory to the project directory.
The old `bin` directory is no longer used and is ignored.
