package commonStructures;

public class Customer {
	private String name;
	private RestaurantTable custTable;
	private String creditCard;
	
	//TODO: add data on name and credit card via parameters
	public Customer(){
		custTable =  null;
		name = new String("ToKalyteroPaidi");
		creditCard = new String("NaXameNaDiname");
	}
	
	public Customer(RestaurantTable thisCustTable){
		custTable = thisCustTable; 
		name = new String("ToKalyteroPaidi");
		creditCard = new String("NaXameNaDiname");
	}
	
	public String dummyShowForCheckout(){return (name+ " " + creditCard);}
}
