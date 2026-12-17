package engine;

public class PizzariaEngineFactory {

	public PizzariaEngineInterface createPizzariaEngine() {
		return new PizzariaEngine();
	}
}
