package visual;

import java.io.PrintStream;

import domain.*;
/**
* <h1>ConsoleVisualizer</h1>
* Class responsible for visualizing a specific 
* time series in the console
* 
* @version 1.0
* @since   2017-07-23
 * 
 */
final class ConsoleVisualizer extends AbstractRasterBasedVisualizer implements IVisualizer {


	public ConsoleVisualizer(TimeSeries timeseries) {
		super(timeseries);
		this.produceRaster(timeseries);
	}

	/**
	 * {@inheritDoc}
	 * 
	 * @see visual.IVisualizer#visualize()
	 */
	@Override
	public char[][] visualize(PrintStream printstream) {
		if (printstream == null) {
			throw new IllegalArgumentException("An output stream is required.");
		}
		
		printstream.println("\n\n--------------------NOW YOU SEE IT---------------");
		/*
		 * column by column print x-axis print x-axis legend
		 */
		for (int i = 0; i < numRows; i++) {
			printstream.println();
			for (int j = 0; j < numCols; j++) {
				printstream.printf("%2c", raster[i][j]);
			}
			
			// outputStream.println("\n</tr>");
		}
		printstream.println();
		return this.raster;
	}// end visualize

}
