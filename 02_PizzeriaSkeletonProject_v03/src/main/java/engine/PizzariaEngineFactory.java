package engine;

/** Creates back-end instances without exposing their concrete class. */
public class PizzariaEngineFactory {

	/** @return a new, empty pizzeria engine through its public interface */
	public PizzariaEngineInterface createPizzariaEngine() {
		return new PizzariaEngine();
	}
}
