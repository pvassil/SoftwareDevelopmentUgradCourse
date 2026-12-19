package application;

import static org.junit.Assert.assertTrue;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.PrintStream;

import org.junit.Test;

public class InteractiveCLIAppTest {
	@Test
	public void reportBeforeAnalysisThenExit() {
		InputStream keyboard = System.in;
		PrintStream console = System.out;
		ByteArrayOutputStream output = new ByteArrayOutputStream();
		String answers = "src/test/resources/input/smallTestTimeLine.txt\n3\n1\n0\n";
		try {
			System.setIn(new ByteArrayInputStream(answers.getBytes()));
			System.setOut(new PrintStream(output));
			InteractiveCLIApp.main(new String[0]);
		} finally {
			System.setIn(keyboard);
			System.setOut(console);
		}
		String text = output.toString();
		assertTrue(text.contains("New Phase: Flat"));
		assertTrue(text.contains("4 phases were produced"));
		assertTrue(text.contains("Exiting now"));
	}
}
