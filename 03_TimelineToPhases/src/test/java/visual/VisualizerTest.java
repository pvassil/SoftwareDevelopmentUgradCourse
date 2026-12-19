package visual;

import static org.junit.Assert.*;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import org.junit.Before;
import org.junit.Test;

import domain.TimeSeries;
import domain.ValuePair;

public class VisualizerTest {
	private VisualizerFactory factory;
	private TimeSeries timeseries;
	private ByteArrayOutputStream output;

	@Before
	public void setUp() {
		factory = new VisualizerFactory();
		timeseries = new TimeSeries();
		timeseries.addValue(new ValuePair(1, 1, 25));
		timeseries.addValue(new ValuePair(2, 2, 0));
		output = new ByteArrayOutputStream();
	}

	@Test
	public void consolePlotsBothEndsOfTheScale() {
		IVisualizer visualizer = factory.createVisualizer("ConsoleVisualizer", timeseries);
		char[][] raster = visualizer.visualize(new PrintStream(output));
		assertEquals('@', raster[0][2]);
		assertEquals('@', raster[12][3]);
		assertTrue(output.toString().contains("v | @"));
		assertTrue(output.toString().contains("~ ~ ~ ~"));
	}

	@Test
	public void htmlContainsChartAndAxesInATable() {
		IVisualizer visualizer = factory.createVisualizer("HtmlVisualizer", timeseries);
		visualizer.visualize(new PrintStream(output));
		String html = output.toString();
		assertTrue(html.contains("<table>"));
		assertTrue(html.contains("<td>v</td><td>|</td><td>@</td>"));
		assertTrue(html.contains("<td>~</td>"));
		assertTrue(html.contains("</table>"));
		assertTrue(html.trim().endsWith("</html>"));
	}

	@Test
	public void emptySeriesHasAxesButNoPoints() {
		IVisualizer visualizer = factory.createVisualizer("ConsoleVisualizer", new TimeSeries());
		char[][] raster = visualizer.visualize(new PrintStream(output));
		assertEquals('|', raster[0][1]);
		assertFalse(output.toString().contains("@"));
	}

	@Test
	public void unknownVisualizerReturnsNull() {
		assertNull(factory.createVisualizer("Unknown", timeseries));
	}

	@Test
	public void emptyHtmlSeriesHasAxesButNoPoints() {
		IVisualizer visualizer = factory.createVisualizer("HtmlVisualizer", new TimeSeries());
		visualizer.visualize(new PrintStream(output));
		assertTrue(output.toString().contains("<td>|</td>"));
		assertFalse(output.toString().contains("@"));
		assertTrue(output.toString().trim().endsWith("</html>"));
	}

	@Test
	public void htmlLeavesOutputOpenForCaller() {
		PrintStream stream = new PrintStream(output);
		factory.createVisualizer("HtmlVisualizer", timeseries).visualize(stream);
		stream.print("After chart");
		assertTrue(output.toString().endsWith("After chart"));
		stream.close();
	}

	@Test(expected = IllegalArgumentException.class)
	public void consoleRejectsNullSeries() {
		factory.createVisualizer("ConsoleVisualizer", null);
	}

	@Test(expected = IllegalArgumentException.class)
	public void consoleRejectsNullStream() {
		factory.createVisualizer("ConsoleVisualizer", timeseries).visualize(null);
	}

	@Test(expected = IllegalArgumentException.class)
	public void consoleRejectsLowMeasurement() {
		timeseries.addValue(new ValuePair(3, 3, -0.1));
		factory.createVisualizer("ConsoleVisualizer", timeseries);
	}

	@Test(expected = IllegalArgumentException.class)
	public void consoleRejectsHighMeasurement() {
		timeseries.addValue(new ValuePair(3, 3, 25.1));
		factory.createVisualizer("ConsoleVisualizer", timeseries);
	}

	@Test(expected = IllegalArgumentException.class)
	public void consoleRejectsNaN() {
		timeseries.addValue(new ValuePair(3, 3, Double.NaN));
		factory.createVisualizer("ConsoleVisualizer", timeseries);
	}

	@Test(expected = IllegalArgumentException.class)
	public void consoleRejectsZeroPosition() {
		timeseries.addValue(new ValuePair(0, 3, 10));
		factory.createVisualizer("ConsoleVisualizer", timeseries);
	}

	@Test(expected = IllegalArgumentException.class)
	public void consoleRejectsPositionBeyondSeries() {
		timeseries.addValue(new ValuePair(4, 3, 10));
		factory.createVisualizer("ConsoleVisualizer", timeseries);
	}

	@Test(expected = IllegalArgumentException.class)
	public void htmlRejectsNullSeries() {
		factory.createVisualizer("HtmlVisualizer", null);
	}

	@Test(expected = IllegalArgumentException.class)
	public void htmlRejectsNullStream() {
		factory.createVisualizer("HtmlVisualizer", timeseries).visualize(null);
	}

	@Test(expected = IllegalArgumentException.class)
	public void htmlRejectsLowMeasurement() {
		timeseries.addValue(new ValuePair(3, 3, -0.1));
		factory.createVisualizer("HtmlVisualizer", timeseries);
	}

	@Test(expected = IllegalArgumentException.class)
	public void htmlRejectsHighMeasurement() {
		timeseries.addValue(new ValuePair(3, 3, 25.1));
		factory.createVisualizer("HtmlVisualizer", timeseries);
	}

	@Test(expected = IllegalArgumentException.class)
	public void htmlRejectsNaN() {
		timeseries.addValue(new ValuePair(3, 3, Double.NaN));
		factory.createVisualizer("HtmlVisualizer", timeseries);
	}

	@Test(expected = IllegalArgumentException.class)
	public void htmlRejectsZeroPosition() {
		timeseries.addValue(new ValuePair(0, 3, 10));
		factory.createVisualizer("HtmlVisualizer", timeseries);
	}

	@Test(expected = IllegalArgumentException.class)
	public void htmlRejectsPositionBeyondSeries() {
		timeseries.addValue(new ValuePair(4, 3, 10));
		factory.createVisualizer("HtmlVisualizer", timeseries);
	}

}