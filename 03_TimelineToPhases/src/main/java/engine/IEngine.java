package engine;

import java.io.PrintStream;
import java.util.List;

/**
* <h1>IEngine</h1>
* Interface which provides the basic use cases
* of the system: (a) time series population, (b) phase
* production, (d) reports and visualizations.
*
* @version 1.0
* @since   2017-07-22
*/
public interface IEngine {

	/**
	 * Populates a time series object by reading the 
	 * data from a given input file. A successful load discards previous phases.
	 * A failed load leaves the current series and phases in place.
	 * 
	 * @param filename file name of the input file
	 * @return an int with the size of the produced time series or -1 if sth went wrong
	 */
	public abstract int setTimeSeries(String filename);
	
	/**
	 * Analyses the current series once and reuses the phases until the next load.
	 * @return the number of phases, or zero for an empty series
	 */
	public abstract int producePhases();
	
	/**
	 * Reports the phases textually, producing them first if needed.
	 * 
	 * @return a List of Strings describing the phases with one String per Phase
	 */
	public abstract List<String> reportPhases();
	
	/**
	 * Returns a report for all the values in the 
	 * specific time series.
	 * @return a String with the report 
	 */
	public abstract String consoleVerticalReport();
	
	/**
	 * Initializes the type of visualizer that is needed.
	 * 
	 * @param visualizerType type of visualizer 
	 */
	public abstract void setVisualizer(String visualizerType);
	
	/**
	 * Visualizes the results in the console or in a HTML
	 * file format, depending on the type of visualizer that
	 * is set up.
	 * @return a 2d matrix of chars with the raster to be depicted
	 */
	public abstract char[][] visualize(PrintStream printstream);
}
