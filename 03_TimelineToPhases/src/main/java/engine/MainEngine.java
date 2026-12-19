package engine;

import domain.*;
import parsing.IParser;
import parsing.ParserFactory;
import analysis.IAnalyser;

import java.io.FileNotFoundException;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.List;

import analysis.AnalyserFactory;
import visual.IVisualizer;
import visual.VisualizerFactory;

/**
* Coordinates loading, analysis and reporting for the current time series.
*
* @version 1.0
* @since   2017-07-22
*/
final class MainEngine implements IEngine{
	private IParser parser;
	private IAnalyser analyser;
	private IVisualizer visualizer;

	private TimeSeries timeseries;
	// null means the current series has not yet been analysed.
	private List<Phase> phases;
	
	public MainEngine(){
		AnalyserFactory analyserF = new AnalyserFactory();
		ParserFactory parserF = new ParserFactory();
		
		parser = parserF.createParser("SimpleTextParser");
		analyser = analyserF.createAnalyser("NaiveAnalyser");
 
		timeseries = new TimeSeries();

	}

	public IParser getParser(){return parser;}
	public IAnalyser getAnalyzer(){return analyser;}
	public IVisualizer getVisualizer(){return visualizer;}
	
	
	/**
	 * {@inheritDoc}
	 */
	@Override
	public int setTimeSeries(String fileName){
		TimeSeries newTimeSeries;
		try {
			newTimeSeries = parser.parse(fileName);
		} catch (FileNotFoundException e) {
			System.out.println("Problem opening file " + fileName + "\n");
			return -1;
		}
		if (newTimeSeries == null) {
			System.out.println("Sth went wrong in setting the TimeSeries");
			return -1;
		}
		timeseries = newTimeSeries;
		phases = null;
		return timeseries.getValues().size();
	}//end setTimeSeries
	
	/**
	 * {@inheritDoc}
	 */
	@Override
	public int producePhases() {
		if (phases == null) {
			phases = analyser.producePhasesFromTimeSeries(timeseries);
		}
		return phases.size();
	}
	
	/**
	 * {@inheritDoc}
	 */
	@Override
	public List<String> reportPhases(){
		producePhases();
		List<String> descriptions = new ArrayList<String>();
		for (Phase phase : phases) {
			descriptions.add(phase.consoleVerticalReport());
		}
		return descriptions;
	}
	
	/**
	 * {@inheritDoc}
	 */
	@Override
	public String consoleVerticalReport(){
		return timeseries.consoleVerticalReport();
	}
	
	/**
	 * {@inheritDoc} 
	 */
	@Override
	public void setVisualizer(String className){
		VisualizerFactory visualF = new VisualizerFactory();
		visualizer = visualF.createVisualizer(className, timeseries); 
	}
	
	/**
	 * {@inheritDoc}
	 */
	@Override
	public char[][] visualize(PrintStream printstream){
		return visualizer.visualize(printstream);
	}
	
	//public TimeSeries getTimeSeries(){return timeseries;}

}//end MainEngine
