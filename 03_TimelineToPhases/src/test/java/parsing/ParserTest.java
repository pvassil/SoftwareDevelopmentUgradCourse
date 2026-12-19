package parsing;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;

import java.io.FileNotFoundException;

import org.junit.Before;
import org.junit.Test;

import domain.TimeSeries;
import domain.ValuePair;
//import parsing.IParser;
//import parsing.ParserFactory;
//import parsing.SimpleTextParser;
//import parsing.TestParser;



public class ParserTest {
	
	private ParserFactory parserFactory;
	
	@Before
	public void setUp() throws Exception {
		parserFactory = new ParserFactory();
	}

	@Test
	public void testParserSimpleParserCreation() {
		IParser parser = parserFactory.createParser("SimpleTextParser");
		assertNotNull(parser);
		assertTrue(parser instanceof SimpleTextParser);
	}
	@Test
	public void testParserDummyParserCreation() {
		IParser parser = parserFactory.createParser("TestParser");
		assertNotNull(parser);
		assertTrue(parser instanceof TestParser);
	}

	@Test
	public void testParserHappy() throws FileNotFoundException {
		IParser parser = parserFactory.createParser("SimpleTextParser");
		
		TimeSeries timeseries = parser.parse("src/test/resources/input/smallTestTimeLine.txt");
		assertNotNull(timeseries);
		
		int expectedSize = 6;
		assertEquals(expectedSize,timeseries.getValues().size());
		
		for(ValuePair pair: timeseries.getValues()){
			assertNotEquals(-1, pair.getPos());
			assertNotEquals(-1, pair.getX());
			assertNotEquals(-1, pair.getY());
		}
	}
	
	@Test(expected=FileNotFoundException.class)
	public void testParserNoFile() throws FileNotFoundException {
		IParser parser = parserFactory.createParser("SimpleTextParser");
		@SuppressWarnings("unused")
		TimeSeries timeseries = parser.parse("thereisNobodyHome.txt");
	}
	
	@Test
	public void testParserHappyBrokenRecords() throws FileNotFoundException {
		IParser parser = parserFactory.createParser("SimpleTextParser");
		
		TimeSeries timeseries = parser.parse("src/test/resources/input/erroneousTestTimeLine.txt");
		assertNotNull(timeseries);
		
		int expectedSize = 4;
		assertEquals(expectedSize,timeseries.getValues().size());
		
		for(ValuePair pair: timeseries.getValues()){
			assertNotEquals(-1, pair.getPos());
			assertNotEquals(-1, pair.getX());
			assertNotEquals(-1, pair.getY());
		}
	}

	@Test
	public void builtInParserNeedsNoInputFile() throws FileNotFoundException {
		IParser parser = parserFactory.createParser("TestParser");
		TimeSeries timeseries = parser.parse("unused.txt");
		assertEquals(13, timeseries.getValues().size());
		assertEquals(10.0, timeseries.getValues().get(0).getY(), 0.0);
		assertEquals(9.0, timeseries.getValues().get(12).getY(), 0.0);
	}

	@Test
	public void malformedFieldsDoNotDiscardLaterMeasurements() throws FileNotFoundException {
		IParser parser = parserFactory.createParser("SimpleTextParser");
		TimeSeries timeseries = parser.parse("src/test/resources/input/mixedRecords.txt");
		assertEquals(2, timeseries.getValues().size());
		assertEquals(1, timeseries.getValues().get(0).getPos());
		ValuePair last = timeseries.getValues().get(1);
		assertEquals(6, last.getPos());
		assertEquals(12.5, last.getX(), 0.0);
		assertEquals(-3.25, last.getY(), 0.0);
	}

	@Test
	public void unknownParserReturnsNull() {
		org.junit.Assert.assertNull(parserFactory.createParser("Unknown"));
	}

	@Test
	public void emptyFileProducesEmptySeries() throws FileNotFoundException {
		IParser parser = parserFactory.createParser("SimpleTextParser");
		TimeSeries timeseries = parser.parse("src/test/resources/input/empty.txt");
		assertTrue(timeseries.getValues().isEmpty());
	}

	@Test
	public void fileWithoutValidRecordsProducesEmptySeries() throws FileNotFoundException {
		IParser parser = parserFactory.createParser("SimpleTextParser");
		TimeSeries timeseries = parser.parse("src/test/resources/input/invalidRecords.txt");
		assertTrue(timeseries.getValues().isEmpty());
	}
}