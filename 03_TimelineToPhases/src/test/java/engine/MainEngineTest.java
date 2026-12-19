package engine;

import static org.junit.Assert.*;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.List;

import org.junit.Before;
import org.junit.Test;

//import engine.MainEngine;


public class MainEngineTest {
	private IEngine mainEngine;
	private int timeseriesSize;
	private int engineNumPhases; 
	
	@Before
	public void setUp() throws Exception {
		mainEngine = new EngineFactory().createMainEngine();
		engineNumPhases = 0;
		timeseriesSize = 0;
	}

	@Test
	public final void testSetTimeSeriesHappy() {
		timeseriesSize = mainEngine.setTimeSeries("src/test/resources/input/smallTestTimeLine.txt");		
		int expectedTimeSeriesSize = 6;
		assertEquals(expectedTimeSeriesSize, timeseriesSize); 
	}
	
	@Test
	public final void testSetTimeSeriesNoInputFile() {
		int actualResult = mainEngine.setTimeSeries("YouCantCatchMe.txt");		
		int expectedResult = -1;
		assertEquals(expectedResult, actualResult); 
	}
	

	@Test
	public final void testProducePhasesHappy() {
		mainEngine.setTimeSeries("src/test/resources/input/smallTestTimeLine.txt");
		engineNumPhases = mainEngine.producePhases();
		int expectedNumPhases = 4;
		assertEquals(expectedNumPhases, engineNumPhases); 
		//fail("Not yet implemented"); 
	}

	@Test
	public final void testHtmlVisualize() {
//		char referenceRaster[][] = {{'v', '|', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' '},
//		{'a', '|', ' ', ' ', ' ', ' ', ' ', ' ', '@', ' ', ' ', ' ', ' ', ' ', ' '},
//		{'l', '|', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' '},
//		{'u', '|', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' '},
//		{'e', '|', ' ', ' ', ' ', '@', ' ', '@', ' ', ' ', ' ', ' ', ' ', ' ', ' '},
//		{' ', '|', ' ', ' ', ' ', ' ', '@', ' ', '@', ' ', ' ', ' ', ' ', ' ', ' '},
//		{' ', '|', ' ', ' ', '@', ' ', ' ', ' ', ' ', '@', '@', ' ', ' ', ' ', ' '},
//		{' ', '|', '@', '@', ' ', ' ', ' ', ' ', ' ', ' ', ' ', '@', '@', ' ', ' '},
//		{' ', '|', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', '@', ' '},
//		{' ', '|', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' '},
//		{' ', '|', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' '},
//		{' ', '|', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' '},
//		{' ', '|', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' '},
//		{'~', '~', '~', '~', '~', '~', '~', '~', '~', '~', '~', '~', '~', '~', '~'},
//		{' ', '|', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', 'T', 'i', 'm', 'e'}};

		char referenceRaster[][] = {{'v', '|', ' ', ' ', ' ', ' ', ' ', ' '},
		{'a', '|', ' ', ' ', ' ', ' ', ' ', ' '},
		{'l', '|', ' ', ' ', ' ', ' ', ' ', ' '},
		{'u', '|', ' ', ' ', ' ', ' ', ' ', ' '},
		{'e', '|', ' ', ' ', ' ', '@', ' ', '@'},
		{' ', '|', ' ', ' ', ' ', ' ', '@', ' '},
		{' ', '|', ' ', ' ', '@', ' ', ' ', ' '},
		{' ', '|', '@', '@', ' ', ' ', ' ', ' '},
		{' ', '|', ' ', ' ', ' ', ' ', ' ', ' '},
		{' ', '|', ' ', ' ', ' ', ' ', ' ', ' '},
		{' ', '|', ' ', ' ', ' ', ' ', ' ', ' '},
		{' ', '|', ' ', ' ', ' ', ' ', ' ', ' '},
		{' ', '|', ' ', ' ', ' ', ' ', ' ', ' '},
		{'~', '~', '~', '~', '~', '~', '~', '~'},
		{' ', '|', ' ', ' ', 'T', 'i', 'm', 'e'}};

		timeseriesSize = mainEngine.setTimeSeries("src/test/resources/input/smallTestTimeLine.txt");
		mainEngine.setVisualizer("HtmlVisualizer");
		PrintStream output = new PrintStream(new ByteArrayOutputStream());
		char[][] actualResult = mainEngine.visualize(output);
		output.close();

		Boolean testSuccess = true;
		for (int i=0; i< referenceRaster.length; i++)
			for(int j = 0; j < referenceRaster[0].length; j++ )
				if (actualResult[i][j] != referenceRaster[i][j])
					testSuccess = false;
		assertTrue(testSuccess);
	}

	
	@Test
	public final void testConsolelVisualize() {
		char referenceRaster[][] = {{'v', '|', ' ', ' ', ' ', ' ', ' ', ' '},
		{'a', '|', ' ', ' ', ' ', ' ', ' ', ' '},
		{'l', '|', ' ', ' ', ' ', ' ', ' ', ' '},
		{'u', '|', ' ', ' ', ' ', ' ', ' ', ' '},
		{'e', '|', ' ', ' ', ' ', '@', ' ', '@'},
		{' ', '|', ' ', ' ', ' ', ' ', '@', ' '},
		{' ', '|', ' ', ' ', '@', ' ', ' ', ' '},
		{' ', '|', '@', '@', ' ', ' ', ' ', ' '},
		{' ', '|', ' ', ' ', ' ', ' ', ' ', ' '},
		{' ', '|', ' ', ' ', ' ', ' ', ' ', ' '},
		{' ', '|', ' ', ' ', ' ', ' ', ' ', ' '},
		{' ', '|', ' ', ' ', ' ', ' ', ' ', ' '},
		{' ', '|', ' ', ' ', ' ', ' ', ' ', ' '},
		{'~', '~', '~', '~', '~', '~', '~', '~'},
		{' ', '|', ' ', ' ', 'T', 'i', 'm', 'e'}};

		timeseriesSize = mainEngine.setTimeSeries("src/test/resources/input/smallTestTimeLine.txt");
		mainEngine.setVisualizer("ConsoleVisualizer");
		char actualResult [][] = mainEngine.visualize(System.out);

		Boolean testSuccess = true;
		for (int i=0; i< referenceRaster.length; i++)
			for(int j = 0; j < referenceRaster[0].length; j++ )
				if (actualResult[i][j] != referenceRaster[i][j])
					testSuccess = false;
		assertTrue(testSuccess);
	}

	
	@Test
	public final void testReportPhases() {
		mainEngine.setTimeSeries("src/test/resources/input/smallTestTimeLine.txt");
		engineNumPhases = mainEngine.producePhases();
		List<String> als = mainEngine.reportPhases();
		int reporterPhases = als.size();
		assertEquals(engineNumPhases, reporterPhases);
		//fail("Not yet implemented"); 
	}	
	@Test
	public void testReportBeforeAnalysisAndRepeatedCalls() {
		mainEngine.setTimeSeries("src/test/resources/input/smallTestTimeLine.txt");
		List<String> report = mainEngine.reportPhases();
		assertEquals(4, report.size());
		assertTrue(report.get(0).contains("New Phase: Flat"));
		assertEquals(4, mainEngine.producePhases());
		assertEquals(report, mainEngine.reportPhases());
		assertEquals(4, report.size());
	}

	@Test
	public void testLoadReplacesPhasesOnlyOnSuccess() {
		mainEngine.setTimeSeries("src/test/resources/input/smallTestTimeLine.txt");
		assertEquals(4, mainEngine.producePhases());
		assertEquals(-1, mainEngine.setTimeSeries("YouCantCatchMe.txt"));
		assertEquals(4, mainEngine.reportPhases().size());
		mainEngine.setTimeSeries("src/test/resources/input/demoTimeLine.txt");
		assertEquals(7, mainEngine.reportPhases().size());
	}

	@Test
	public void testBeforeLoadingSeries() {
		assertEquals(0, mainEngine.producePhases());
		assertTrue(mainEngine.reportPhases().isEmpty());
	}

	@Test
	public void enginesKeepSeparateSeries() {
		IEngine otherEngine = new EngineFactory().createMainEngine();
		mainEngine.setTimeSeries("src/test/resources/input/smallTestTimeLine.txt");
		otherEngine.setTimeSeries("src/test/resources/input/demoTimeLine.txt");
		assertEquals(4, mainEngine.producePhases());
		assertEquals(7, otherEngine.producePhases());
		assertTrue(mainEngine.consoleVerticalReport().contains("6\t6.0\t17.0"));
	}

	@Test
	public void reportIncludesPointsAndCanBeRequestedAgain() {
		mainEngine.setTimeSeries("src/test/resources/input/smallTestTimeLine.txt");
		List<String> report = mainEngine.reportPhases();
		assertTrue(report.get(0).contains("1\t1.0\t10.0\n2\t2.0\t10.0\n"));
		assertTrue(report.get(2).contains("New Phase: Down"));
		assertTrue(report.get(2).contains("5\t5.0\t15.0"));
		report.clear();
		assertEquals(4, mainEngine.reportPhases().size());
	}
}
