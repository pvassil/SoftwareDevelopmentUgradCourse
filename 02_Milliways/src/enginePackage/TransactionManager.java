package enginePackage;
import commonStructures.*;

public class TransactionManager {
	public int checkout(Order o, Customer c){
		System.out.println("Typically, here I would connect to the bank wit the data of people and the amount. I just print them though");
		System.out.println(c.dummyShowForCheckout()+ "\n" + o.show() + "Total price: " + o.getPrice());
		return 1;
	}
}
