package load;

//import java.io.IOException;
import java.util.List;



import model.*;
/**
* <h1>FullDataLoader</h1>
* Class responsible for reading the data from
* all input files.
*
* The class is final: cannot be subclassed; if need, create a new v. of the class
* and exploit the factory for its generation
*
* Observe the package-private visibility: the class is visible
* to the other classes of its package (tests of the package included)
* but not visible outside the package.
* Only the public interface and its factory are visible to others.
* 
* @version 1.1
* @since   2026-11-30
*/
 final class FullDataLoader implements IFullDataLoader {
	private String empFile;
	private String menuDishFile;
	private String orderItemFile;
	
	private MenuDishLoader menuDishLoader;
	private RosterLoader empLoader;
	private OrderItemLoader orderItemLoader;
	
	/*public FullDataLoader(){
		empFile = "./src/main/resources/input/employees.txt";
		empLoader = new EmployeeLoader();

		dishFile = "./src/main/resources/input/dishes.txt";
		dishLoader = new DishLoader();

		orderFile = "./src/main/resources/input/orders.txt";
		orderLoader = new OrderLoader();
	}*/
	
	public FullDataLoader(String empPath, String dishPath, String orderPath){
		this.empFile = empPath;
		empLoader = new RosterLoader();
		this.menuDishFile = dishPath;
		menuDishLoader = new MenuDishLoader();
		this.orderItemFile = orderPath;
		orderItemLoader = new OrderItemLoader();
	}
	/**
 	 * Creates the mapping between the three different entities
 	 * (Employee, Dish, OrderItem)
 	 * 
 	 * @param personnel: list holding information about employees
 	 * @param menu: list holding information about dishes
 	 * @param orders: list holding information about orders
 	 * 
 	 */
	
	public void assignOrders(List<Employee> personnel, List<MenuDish> menu, List<OrderItem> orders){
		for (OrderItem o: orders){
			String empName = o.getEmpName();
			String dishName = o.getDishName();
			for (Employee e: personnel){
				if (e.getName().equals(empName)){
					e.addOrder(o);
					o.setOrderEmp(e);
				}
			}
			for (MenuDish d: menu){
				if (d.getDishName().equals(dishName)){
					d.addOrder(o);
					o.setOrderDish(d);
				}
			}
		}
	}
	
	/**
 	 * Loads the three different types of files and stores
 	 * the data in the three different lists that receives 
 	 * as parameters.
 	 * 
 	 * @param personnel: empty list holding information about employees
 	 * @param menu: empty list holding information about dishes
 	 * @param orders: empty list holding information about orders
 	 * 
 	 * @return 0 if all works out well, negative otherwise
 	 */
	@Override
	public int performFullDataLoad(List<Employee> personnel, List<MenuDish> menu,List<OrderItem> orders) {
		empLoader.load(empFile, "\t", true, 4, personnel);
		menuDishLoader.load(menuDishFile, "\t", true, 4, menu);
		orderItemLoader.load(orderItemFile, "\t", true, 5, orders);
		assignOrders(personnel, menu, orders);

		return 0;
	}

	

}//end class
