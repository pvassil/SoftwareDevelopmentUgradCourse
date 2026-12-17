package dom2app;

public interface PizzaTypeSummaryInterface {

	/**
	 * Each class implementing the interface comes with objects, each of which corresponds to a particular pizza type.
	 * This is the method that reports the type of pizza tracked by each of these objects.
	 *  
	 * @return a String with the type of pizza being reported
	 */
	String getTypeName();

	/**
	 * @return an int with the total number of orders pertaining to the respective pizza type
	 */
	int getNumberOfOrders();

	/**
	 * @return an int with the total number of pizzas of the respective pizza type having being ordered
	 */
	int getNumberOfPizzas();

	/**
	 * @return an int with the total amount of money made from the orders pertaining to the respective pizza type
	 */
	int getTotalRevenue();

	/**
	 * @return a String describing the state of the object 
	 */
	String toString();
}