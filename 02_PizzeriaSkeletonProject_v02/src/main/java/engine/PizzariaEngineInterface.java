package engine;

import java.util.Collection;
import java.util.List;

import dom2app.PizzaTypeSummaryInterface;

public interface PizzariaEngineInterface {

	boolean addOrder(String type, int qty);

	List<String> produceConciseReport();

	Collection<PizzaTypeSummaryInterface> produceStructuredReport();

}