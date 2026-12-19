package analysis;

import java.util.List;

import domain.Phase;
import domain.TimeSeries;

public interface IAnalyser {
	/** Returns a new list of phases in time order, empty for an empty series. */
	public abstract List<Phase> producePhasesFromTimeSeries(TimeSeries timeseries);
}
