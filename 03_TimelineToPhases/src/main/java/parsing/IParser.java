package parsing;

import java.io.FileNotFoundException;

import domain.TimeSeries;
/**
* <h1>IParser</h1>
* Interface which provides a contract to the clients
* regarding the parsing of the input files.
*
* @version 1.0
* @since   2017-07-23
*/
public interface IParser {
	/**
	* Reads the given input file and populates a TimeSeries
	* object with data.
	*
	* @param fileName name of the input file
	* @return TimeSeries object loaded with the data from the file
	* @throws FileNotFoundException if the filename is not valid
	*/
	public abstract TimeSeries parse (String fileName) throws FileNotFoundException ;

}