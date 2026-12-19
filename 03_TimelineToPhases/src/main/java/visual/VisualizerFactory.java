package visual;

import domain.TimeSeries;

/**
* <h1>VisualizerFactory</h1>
* Factory class responsible for creating
* different types of visualizer objects
* Parameterized Factory! Can do better; still this is quite simple!
* 
* @version 1.0
* @since   2017-07-23
 * 
 */
public final class VisualizerFactory {
	
	/**
	 * 
	 * @param concreteClassName name of the class that must be created
	 * @param timeseries time series needed to be visualized
	 * @throws IllegalArgumentException for a null series, missing points,
	 * positions outside 1 through the series size, or measurements outside 0 through 25
	 * @return different types of IVisualizer object, depending on the input parameters
	 */
	public IVisualizer createVisualizer(String concreteClassName, TimeSeries timeseries){
		if (concreteClassName.equals("HtmlVisualizer")){
			return new HtmlVisualizer(timeseries);
		}
		else if (concreteClassName.equals("ConsoleVisualizer")){
			return new ConsoleVisualizer(timeseries);
		}

		System.out.println("If the code got up to here, you passed a wrong argument to AnalyserFactory");
		return null;
	}
}
