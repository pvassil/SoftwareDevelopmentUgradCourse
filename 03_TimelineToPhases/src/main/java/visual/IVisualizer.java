package visual;

import java.io.PrintStream;

/**
* <h1>IVisualizer</h1>
* Interface which provides a contract to the clients
* regarding visualization
*
* @version 1.0
* @since   2017-07-22
*/
public interface IVisualizer {
	/**
	 * Visualizes a specific time series as a raster, which is represented by a char[][]
	 * 
	 * @param printstream output stream owned by the caller
	 * @throws IllegalArgumentException if the stream is null
	 * @return a 2D raster of char, describing the raster to be visualized
	 */
	public abstract char[][] visualize(PrintStream printstream);// end visualize
}