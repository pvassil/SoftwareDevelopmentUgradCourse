package client;

import java.util.Collection;
import java.util.List;

import dom2app.PizzaTypeSummaryInterface;
//import engine.PizzariaEngine;
import engine.PizzariaEngineFactory;
import engine.PizzariaEngineInterface;

public class ClientApp {

	public static void main(String[] args) {
		//PizzariaEngineInterface engine = new PizzariaEngine();
		PizzariaEngineFactory factory = new PizzariaEngineFactory();
		PizzariaEngineInterface engine = factory.createPizzariaEngine();
		String type =""; int qty = 0;
		
		type = "super"; qty = 12;
		addOrder(engine, type, qty);
		type = "duper"; qty = 1;
		addOrder(engine, type, qty);
		type = "super"; qty = 1;
		addOrder(engine, type, qty);
		type = "super"; qty = 2;
		addOrder(engine, type, qty);
		type = "duper"; qty = 2;
		addOrder(engine, type, qty);
		type = "duper"; qty = -2;
		addOrder(engine, type, qty);
		type = ""; qty = 2;
		addOrder(engine, type, qty);

		System.out.println("\nSHORT SUMMARIES\n----------------------\n");
		List<String> results = engine.produceConciseReport();
		for(String s : results)
			System.out.println(s);

		System.out.println("\nNICE SUMMARIES\n----------------------\n");
		Collection<PizzaTypeSummaryInterface> resultsAsInterfaces 
			= engine.produceStructuredReport();
		for(PizzaTypeSummaryInterface currentObject: resultsAsInterfaces) {
			System.out.println("type:\t" + currentObject.getTypeName() + "\n\t"
					+ "#orders:\t" + currentObject.getNumberOfOrders() + "\n\t"
					+ "#pizzas:\t" + currentObject.getNumberOfPizzas() + "\n\t"
					+ "sales(E):\t" + currentObject.getTotalRevenue() + "\n");
		}
	}

	private static void addOrder(PizzariaEngineInterface engine, String type, int qty) {
		boolean additionFlag;
		additionFlag = engine.addOrder(type, qty);
		if(additionFlag == false)
			System.out.println("Failed to add " + qty + " of type "+ type);
		else
			System.out.println("Added " + qty + " pizzas of type "+ type);
	}

}
