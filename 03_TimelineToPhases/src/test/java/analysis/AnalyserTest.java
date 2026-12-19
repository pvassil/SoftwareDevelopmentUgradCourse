package analysis;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;

import java.io.FileNotFoundException;

import org.junit.Before;
import org.junit.Test;

import parsing.IParser;
import parsing.ParserFactory;
import domain.TimeSeries;
import domain.Phase;
import domain.ValuePair;
import java.util.List;
import static org.junit.Assert.assertNull;
//import analysis.AnalyserFactory;
//import analysis.IAnalyser;
//import analysis.NaiveAnalyser;

public class AnalyserTest {
	
	private AnalyserFactory analyserFactory;
	
	@Before
	public void setUp() throws Exception {
		analyserFactory = new AnalyserFactory();
	}

	@Test
	public void testAnalyzerCreation() {
		IAnalyser analyser = analyserFactory.createAnalyser("NaiveAnalyser");
		assertNotNull(analyser);
		assertTrue(analyser instanceof NaiveAnalyser);
	}

	@Test
	public void testPhaseProduction() throws FileNotFoundException {
		ParserFactory parserFactory = new ParserFactory();
		IParser parser = parserFactory.createParser("SimpleTextParser");
		// assertNotNull(parser);		
		//we tested this at ParserTest; if the test fails it should be due to the analyzer object that we test
		TimeSeries timeseries = parser.parse("src/test/resources/input/smallTestTimeLine.txt");
		
		IAnalyser analyser = analyserFactory.createAnalyser("NaiveAnalyser");
		
		int expectedNumPhases = 4; 
		assertEquals(expectedNumPhases,analyser.producePhasesFromTimeSeries(timeseries).size());
	}

	@Test
	public void emptySeriesHasNoPhases() {
		IAnalyser analyser = analyserFactory.createAnalyser("NaiveAnalyser");
		assertTrue(analyser.producePhasesFromTimeSeries(new TimeSeries()).isEmpty());
	}

	@Test
	public void repeatedAnalysisKeepsPreviousResultsIndependent() {
		IAnalyser analyser = analyserFactory.createAnalyser("NaiveAnalyser");
		TimeSeries timeseries = new TimeSeries();
		timeseries.addValue(new ValuePair(1, 1, 10));
		List<Phase> first = analyser.producePhasesFromTimeSeries(timeseries);
		timeseries.addValue(new ValuePair(2, 2, 12));
		List<Phase> second = analyser.producePhasesFromTimeSeries(timeseries);

		assertEquals(1, first.size());
		assertEquals("From 1 to 1 with NoTrend\n", first.get(0).toString());
		assertEquals(1, second.size());
		assertEquals("From 1 to 2 with Up\n", second.get(0).toString());
	}

	@Test
	public void singlePointDipStartsItsOwnPhase() {
		IAnalyser analyser = analyserFactory.createAnalyser("NaiveAnalyser");
		TimeSeries timeseries = new TimeSeries();
		timeseries.addValue(new ValuePair(1, 1, 12));
		timeseries.addValue(new ValuePair(2, 2, 16));
		timeseries.addValue(new ValuePair(3, 3, 15));
		timeseries.addValue(new ValuePair(4, 4, 17));
		List<Phase> phases = analyser.producePhasesFromTimeSeries(timeseries);

		assertEquals(3, phases.size());
		assertEquals("From 1 to 2 with Up\n", phases.get(0).toString());
		assertEquals("From 3 to 3 with Down\n", phases.get(1).toString());
		assertEquals("From 4 to 4 with Up\n", phases.get(2).toString());
	}

	@Test
	public void unknownAnalyserReturnsNull() {
		assertNull(analyserFactory.createAnalyser("Unknown"));
	}
}
