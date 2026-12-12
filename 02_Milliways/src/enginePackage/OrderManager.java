package enginePackage;
import java.util.ArrayList;

import menuPackage.MenuItem;
import commonStructures.*;
import menuPackage.*;

public class OrderManager {
	private ArrayList<Order> orders;
	
	public OrderManager(){
		orders = new ArrayList<Order>();
	
	}
	
	public Order addOrder(RestaurantTable aTable){
		Order o = new Order(aTable);


		Menu m = new Menu();
		ArrayList<MenuItem> mIs = m.getMenuItems();

		
		//spare me the details of "dei3e moy na diale3w", oriste, dialexa		
		OrderItem oi1 = new OrderItem(mIs.get(0), 1);
		OrderItem oi2 = new OrderItem(mIs.get(1), 3);
		OrderItem oi3 = new OrderItem(mIs.get(2), 2);
		o.addItem(oi1);o.addItem(oi2);o.addItem(oi3);
		
		orders.add(o);
		o.show();
		return o;
	}
	
	public Order getOrder(RestaurantTable aTable){
		//return orders.get(0);
		
		
		for (Order o:orders){
			if(aTable == o.getTable())
				return o;
		}
		return null;
		
	}//end getOrder
	
	//public ArrayList<Order> getOrders(){return orders;}
}
