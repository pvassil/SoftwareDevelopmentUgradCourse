package application;

import static org.junit.Assert.*;

import java.io.File;
import java.nio.file.Files;
import java.util.List;

import org.junit.Rule;
import org.junit.Test;
import org.junit.rules.TemporaryFolder;

public class DemoAppTest {
	@Rule
	public TemporaryFolder folder = new TemporaryFolder();

	@Test
	public void demoWritesTextAndHtmlWithoutUserInput() throws Exception {
		// Run in a separate folder because DemoApp uses fixed output filenames.
		File input = folder.newFolder("src", "test", "resources", "input");
		File output = folder.newFolder("src", "test", "resources", "output");
		File demo = new File("src/test/resources/input/demoTimeLine.txt");
		Files.copy(demo.toPath(), new File(input, demo.getName()).toPath());

		File java = new File(System.getProperty("java.home"), "bin/java");
		File classes = new File(DemoApp.class.getProtectionDomain().getCodeSource().getLocation().toURI());
		ProcessBuilder command = new ProcessBuilder(java.getPath(), "-cp", classes.getPath(), "application.DemoApp");
		command.directory(folder.getRoot());
		command.redirectErrorStream(true);
		command.redirectOutput(new File(folder.getRoot(), "demo.log"));
		Process demoApp = command.start();
		demoApp.getOutputStream().close();
		assertEquals(0, demoApp.waitFor());

		List<String> text = Files.readAllLines(new File(output, "demoTimeLine.txt").toPath());
		int phaseCount = 0;
		for (String line : text) {
			if (line.contains("New Phase:")) {
				phaseCount++;
			}
		}
		assertEquals(7, phaseCount);

		List<String> html = Files.readAllLines(new File(output, "demoTimeLine.html").toPath());
		assertTrue(html.contains("<table>"));
		assertTrue(html.contains("</html>"));
	}
}
