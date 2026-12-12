package mainEngine;
/**
* <h1>MainEngineFactory</h1>
* Class responsible for creating the main engine
*
* @version 1.0
* @since   2017-07-22
*/
public class MainEngineFactory {
	
	/**
 	 * Creates a MainEngine object
 	 * 
 	 * @return MainEngine object
 	 */
	public IMainEngine createMainEngine(){
		return new MainEngine();
	}
}
