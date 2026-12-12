package reporting;

import static org.junit.Assert.*;

import java.io.File;
import java.io.IOException;
import java.util.Collections;

import org.junit.Rule;
import org.junit.Test;
import org.junit.rules.TemporaryFolder;

public class ReportGeneratorTest {
	@Rule
	public TemporaryFolder output = new TemporaryFolder();

	@Test
	public void textReportsUseSeparateFolders() throws IOException {
		checkFolders("ReportGeneratorForFiles", "empReport.txt", "dishReport.txt");
	}

	@Test
	public void htmlReportsUseSeparateFolders() throws IOException {
		checkFolders("ReportGeneratorForHTML", "Emps.html", "Dishes.html");
	}

	private void checkFolders(String mode, String empFile, String dishFile) throws IOException {
		IReportGenerator reporter = new ReporterFactory().createReporter(mode);
		File employees = output.newFolder("employees");
		File dishes = output.newFolder("dishes");

		assertEquals(0, reporter.reportOnEmps(Collections.emptyList(), employees.getPath()));
		assertEquals(0, reporter.reportOnDishes(Collections.emptyList(), dishes.getPath()));
		assertTrue(new File(employees, empFile).isFile());
		assertTrue(new File(dishes, dishFile).isFile());
	}
}
