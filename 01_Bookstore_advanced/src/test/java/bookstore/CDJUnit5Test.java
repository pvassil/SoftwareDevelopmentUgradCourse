package bookstore;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

public class CDJUnit5Test {

	private static CD cdToTest;	//attn, must be static because we will use it at beforeClass!
	
	
	@BeforeAll
	public static void setUpBeforeClass() throws Exception {
		//this runs once, before _all_ tests. Here we create a single object (to save time)
		//and use it in all tests.
		cdToTest = new CD("Piece of Mind", 10.0,"Iron Maiden",4.0, 7);
	}
	
	@BeforeEach
	public void setUp() throws Exception {
		//see BookJUnit5Test for explanations. 
	}

	//Also here, we omit the tests for null / invalid construction values, as we did in Book
	
	@Test
	public final void testGetFinalPrice() {
		//CD cdToTest = new CD("Piece of Mind", 10.0,"Iron Maiden",4.0);	
		assertEquals(6.00, cdToTest.getFinalPrice(), 3, "test if getFinalPrice() works OK");

		//fail("Not yet implemented"); // TODO
	}

	@Test
	public final void testGetPrice() {
		//CD cdToTest = new CD("Piece of Mind", 10.0,"Iron Maiden",4.0);	
		assertEquals(10.00, cdToTest.getOriginalPrice(), 3, "test if getPrice() of the ITEM CLASS works OK");

		//fail("Not yet implemented"); // TODO
	}

}
