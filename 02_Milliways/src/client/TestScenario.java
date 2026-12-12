package client;
import commonStructures.*;
import enginePackage.*;



public class TestScenario {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Welcome to the Space Restaurant of (m)astroHector");

		//Part 1. Log in.
		//... instead of connect to engine, here we make new
		MainEngine engine= new MainEngine(5);
		RestaurantTable myTable = engine.getATable(0);
		AuthenticationManager authMgr = engine.getAuthenticationManager();
		myTable.authenticateCustomer(authMgr);
		System.out.println("Kalostone");

		//Part 2. make an Order
		OrderManager oMgr= engine.getOrderManager();
		oMgr.addOrder(myTable);
		Order o = oMgr.getOrder(myTable);
		if(o != null) 
			System.out.println(o.show());

/*		
		//MUST FIX; put stuff at kitchen manager and RestaurantTable
		//Part 3. served OrderItems
		//3.1 RFID reader signaled service
		EPlate pl1 = engine.getNextPlate();
		OrderItem oi = o.getItem("patatoules");
		oi.setPlate(pl1);
		oi.setStatus("comeNgetIt");
		
		//3.2 came and got it, RFIDat Table
		oi = pl1.getOrderItem();
		oi.setStatus("served");
		*/
		
		//3. Serve some stuff
		//3.1 Ektoras fwnazei serviiiiiiiiiiiiiiiiiis
		ServiceManager srvcMgr = engine.getServiceManager();
		srvcMgr.makeOIAvailable(o, "patatoules");
		srvcMgr.makeOIAvailable(o, "nero");
		//TODO: show (check) status of order o: for each orderitem, show what is pending

		//3.2 TODO: put plate on table && check if done with orderItem and Order
		EPlate pl = srvcMgr.getPlateAtPos(0);
		myTable.plateArrivedAtTable(pl);
		
		o.testStatus();
		
		//4.Checkout
		myTable.checkout(engine.getTransactionManager(), o);
	}

}
