package bookstore;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class ShoppingCartJUnit5Test {
	
	@BeforeEach
	public void setUp() throws Exception {
		//this runs before _each_ test
		//nothing to set up here
	}

	@Test
	public void testItemManager() {
		ShoppingCart cart = new ShoppingCart();
		assertNotNull(cart.getItems());
		
	}

	@Test
	public void testAddItem() {
		ShoppingCart cart = new ShoppingCart();
		assertEquals(0,cart.getItems().size());
		
		Book bookRef;
		bookRef = new Book("Discours de la methode", "Rene Descartes", 1637, 50.00, 0, 9); 
		cart.addItem(bookRef);
		
		int expectedCartSize = 1; int notExpectedCartSize = 768;
		assertNotEquals(notExpectedCartSize,cart.getItems().size());
		assertEquals(expectedCartSize,cart.getItems().size());
		
	}
	
	@Test
	public void testRemoveItem(){
		//intentionally fails if the last, removal command is used with id different than the one added!
		ShoppingCart cart = new ShoppingCart();
		assertEquals(0,cart.getItems().size());
		
		Book bookRef;
		bookRef = new Book("Discours de la methode", "Rene Descartes", 1637, 50.00, 0, 9); 
		cart.addItem(bookRef);
		int expectedCartSize = 1;
		assertEquals(expectedCartSize,cart.getItems().size());
		
		cart.removeItem(0);
		assertEquals(0,cart.getItems().size());	//intentionally fails. the book has id=9 and not 0.
	}
	
	@Test
	public void testShowItems(){
		ShoppingCart cart = new ShoppingCart();
		
		Item item = new Book("Discours de la methode","Rene Descartes", 1637, 50.00, 0, 0);
		cart.addItem(item);
		item = new Book("The Meditations",   "Marcus Aurelius", 180,30.00, 1,1);
		cart.addItem(item);
		
		String expectedResult = 
				"------------------------\n" +
				"       CART ITEMS       \n" +
				"------------------------\n" +
				"***Item id: 0***\n" +
				"Discours de la methode		 Price:50.0\n" +
				" by Rene Descartes at 1637\n" +
				"with simple packaging.\n" +
				"\n" +
				"***Item id: 1***\n" +
				"The Meditations		 Price:30.0\n" +
				" by Marcus Aurelius at 180\n" +
				"with hard packaging.\n\n" +
				"Total cost: 80.0\n";
		assertEquals(expectedResult, cart.showDetails());
		
	}
	
	
}
