package bookstorecounterexample;

public class SimpleBookstoreApplication {

	public static void main(String args[]){
		ItemManager amazon = new ItemManager();
		Book bookRef;
		bookRef = new Book("Discours de la methode", "Rene Descartes", 1637, 50.00, 0); amazon.addItem(bookRef);
		bookRef = new Book("The Meditations", "Marcus Aurelius", 180, 30.00, 1); amazon.addItem(bookRef);
		bookRef = new Book("The Bacchae","Euripides", -405, 30.00, 1);	amazon.addItem(bookRef);
		bookRef =  new Book("The Trojan Women","Euripides",-415, 40.00, 0);	amazon.addItem(bookRef);
		
		CD cdRef;
		cdRef = new CD("Piece of Mind", 10.0,"Iron Maiden",4.0);	amazon.addItem(cdRef);
		cdRef = new CD("Matter of Life and Death", 12.0,"Iron Maiden",2.0);	amazon.addItem(cdRef);
		cdRef = new CD("Perfect Strangers", 12.00, "Deep Purple",1.0);	amazon.addItem(cdRef);	
		
		amazon.reportAllItems();
		
		
		ShoppingCart cart = new ShoppingCart();
		
		cart.addItem(amazon.getItem(0));
		cart.addItem(amazon.getItem(2));
		cart.addItem(amazon.getItem(3));
		cart.showDetails();
		
		cart.removeItem(0);
		cart.showDetails();
	}
}


