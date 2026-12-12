package characterstreams;

import static org.junit.Assert.*;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.junit.Test;
import org.junit.Rule;
import org.junit.rules.TemporaryFolder;

public class StringReporterTest {

	@Rule
	public TemporaryFolder temporaryFolder = new TemporaryFolder();

	@Test
	public final void testReportToTabbedTextFileHappyDay() throws IOException {
		File testFile = new File(temporaryFolder.getRoot(), "ReportOfStrings.txt");
		assertFalse(testFile.exists());
		
		//then, produce actual output = create the file
		String reportFilePath = testFile.getPath();
		List<String> sages = new ArrayList<String>(Arrays.asList("Chilon", "Anacharsis", "Cleobulus", "Pittacus", "Bias", "Thales",  "Solon"));
		StringReporter reporter = new StringReporter();
		reporter.reportToTabbedTextFile(reportFilePath, sages);
		
		//then, check that the file has actually been produced
		assertTrue(testFile.exists());
		assertEquals("ReportOfStrings.txt", testFile.getName());
		//System.out.println(testFile.getCanonicalPath() + "\n" + testFile.getPath());
	}

	@Test
	public final void testReportToTabbedTextFileRainyDay() throws IOException {
		File testFile = new File(temporaryFolder.getRoot(), "ReportOfStrings.txt");
		assertFalse(testFile.exists());
		
		//then, produce actual output = create the file
		String reportFilePath = testFile.getPath();
		StringReporter reporter = new StringReporter();
		List<String> sages = new ArrayList<String>(); //EMPTY List
		reporter.reportToTabbedTextFile(reportFilePath, sages);
		
		//then, check that the file has actually been produced
		assertFalse(testFile.exists());
	}
	
	
}
