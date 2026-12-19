package analysis;

import java.util.ArrayList;
import java.util.List;

import domain.Phase;
import domain.TimeSeries;
import domain.ValuePair;

final class NaiveAnalyser implements IAnalyser {
	@Override
	public List<Phase> producePhasesFromTimeSeries(TimeSeries timeseries) {
		List<Phase> phases = new ArrayList<Phase>();
		List<ValuePair> values = timeseries.getValues();
		if (values.isEmpty()) {
			return phases;
		}

		Phase currentPhase = new Phase(values.get(0), "NoTrend");
		phases.add(currentPhase);
		for (int i = 1; i < values.size(); i++) {
			ValuePair nextValue = values.get(i);
			if (currentPhase.checkIfAppendable(nextValue)) {
				currentPhase.appendValuePair(nextValue);
			} else {
				// The change from the previous point determines the new trend.
				String trend = currentPhase.decideNewTrend(nextValue);
				currentPhase = new Phase(nextValue, trend);
				phases.add(currentPhase);
			}
		}
		return phases;
	}
}
