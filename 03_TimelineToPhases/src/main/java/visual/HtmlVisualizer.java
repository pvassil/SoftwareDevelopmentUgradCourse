package visual;

//import java.io.FileNotFoundException;
//import java.io.PrintWriter;
//import java.io.FileOutputStream;
import java.io.PrintStream;

import domain.*;

/**
* <h1>HtmlVisualizer</h1>
* Class responsible for creating a HTML
* page which visualizes a specific time series
* 
* @version 1.0
* @since   2017-07-23
 * 
 */
final class HtmlVisualizer extends AbstractRasterBasedVisualizer implements IVisualizer{

	private String header;

	
	public HtmlVisualizer(TimeSeries timeseries) {
		super(timeseries);
		header = "<!doctype html>" + 
				"\n" + 
				"<html>" + 
				"\n" + 
				"<head>" + 
				"\n" + 
				"<meta http-equiv=\"Content-Type\" content\"text/html; charset=windows-1253\">" + 
				"\n" + 
				"<title>MyNiceTimeSeries</title>" + 
				"\n" + 
				"</head>" + 
				"\n" + 
				"<body>" + 
				"\n";
	
		this.produceRaster(timeseries);

	}


	/**
	 * {@inheritDoc}
	 * 
	 * @see visual.IVisualizer#visualize()
	 */
	@Override
	public char [][] visualize(PrintStream printstream) {
		if (printstream == null) {
			throw new IllegalArgumentException("An output stream is required.");
		}
		printstream.println(header);

			printstream.println("<table>");
			/* column by column print
			 * x-axis print x-axis legend
			 */
			for(int i =0; i < numRows; i++){
				printstream.println("<tr>");
				for(int j =0; j < numCols; j++){
					printstream.print("<td>"+raster[i][j]+"</td>");
				}
				printstream.println("\n</tr>");
			}
			printstream.println("</table>");
			printstream.println("</body>\n</html>");
		return this.raster;
	}// end visualize

}
