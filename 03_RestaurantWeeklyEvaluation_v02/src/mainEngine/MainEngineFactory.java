package mainEngine;
/**
* <h1>MainEngineFactory</h1>
* Class responsible for creating the main engine
*
* Extremely simple, intentionally:should be extended with modifiers
* in the case that a new variant of MainEngine is added. 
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
