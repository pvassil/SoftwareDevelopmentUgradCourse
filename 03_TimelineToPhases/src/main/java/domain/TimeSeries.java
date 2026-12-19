package domain;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
/**
* <h1>TimeSeries</h1>
* Class responsible for handling the data
* regarding a single time series.
*
* @version 2.0
* @since   2017-07-23
* @implNote modified 2023-09-14
*/
public class TimeSeries {
	List<ValuePair> values;
	
	public TimeSeries(){
		values = new ArrayList<ValuePair>();
	}
	
	public List<ValuePair> getValues(){
		return values;
	}
	
	/**
	 * Adds a value pair to the time series
	 * 
	 * @param v the value pair to be added
	 * @return the size of the time series after the addition, or -1 if sth goes wrong
	 */
	public int addValue(ValuePair v){
		if(Objects.nonNull(v)) {
			this.values.add(v);
			return this.values.size();
		}
		return -1;
	}
	
	/**
	 * Prints a report for all the values in the 
	 * specific time series.
	 */
	public String consoleVerticalReport(){
		String result = "--- Time series data---\n";
		
		for (ValuePair v: values){
			result = result + v.getPos() + "\t" + v.getX()+ "\t"+v.getY() + "\n";
		}
		result = result + "\n";
		return result;
	}//end consloeVerticalReport

	
}//end class

