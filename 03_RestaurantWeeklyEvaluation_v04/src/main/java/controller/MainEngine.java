package controller;

import java.util.List;
import java.util.ArrayList;
import java.util.Objects;

import reporting.IReportGenerator;
import reporting.ReporterFactory;
import load.IFullDataLoader;
import load.FullDataLoaderFactory;
import model.*;
import model.util.WeeklyStats;

/**
* <h1>Main Engine</h1>
* Class responsible for (a) the load of the input files, (b) the 
* computation of the statistics and (c) the creation
* of reports
*
* The class is final: cannot be subclassed; if need, create a new v. of the class
* and exploit the factory for its generation
*
* Observe the package-private visibility: the class is visible
* to the other classes of its package (tests of the package included)
* but not visible outside the package.
* Only the public interface and its factory are visible to others.
*
* @version 1.0
* @since   2017-07-22
*/
final class MainEngine implements IMainController{
	
	private String INPUT_ORDERITEMS_FILE = "./src/main/resources/input/orders.txt";
	private String INPUT_DISHES_FILE = "./src/main/resources/input/dishes.txt";
	private String INPUT_EMPLOYEES_FILE = "./src/main/resources/input/employees.txt";
	private List<Employee> personnel;
	private List<MenuDish> menu;
	private List<OrderItem> orders;

	
	public MainEngine(){
		personnel = new ArrayList<Employee>();
		menu = new ArrayList<MenuDish>();
		orders = new ArrayList<OrderItem>();
	}

	public MainEngine(String empPath, String dishPath, String orderPath) throws NullPointerException{
		if(Objects.isNull(empPath) || Objects.isNull(dishPath) || Objects.isNull(orderPath)) {
			throw new NullPointerException();
		}
		
		personnel = new ArrayList<Employee>();
		menu = new ArrayList<MenuDish>();
		orders = new ArrayList<OrderItem>();
		INPUT_EMPLOYEES_FILE = empPath; 
		INPUT_DISHES_FILE = dishPath;
		INPUT_ORDERITEMS_FILE = orderPath;
	}

	@Override
	public void performRestaurantAssessment(String targetFolder) {
		int _errorFlag = loadAllData();
		System.out.println("Loading returned: " + (_errorFlag != 0 ? "Failure" : "Success") + "\n");
		computeAllStats();
		System.out.println("Stats computed. \n");
		createReports("ReportGeneratorForFiles", targetFolder);
		createReports("ReportGeneratorForHTML", targetFolder);
		System.out.println("Reports generated. \n");
	}

	
	/**
 	 * Loads the data from the input files
 	 * Package-level visibility
 	 * 
 	 */
	
	int loadAllData(){
		FullDataLoaderFactory dataLoaderFactory = new FullDataLoaderFactory();
		IFullDataLoader dataLoader = dataLoaderFactory.createFullDataLoader("FullDataLoader", INPUT_EMPLOYEES_FILE, INPUT_DISHES_FILE , INPUT_ORDERITEMS_FILE);
		return dataLoader.performFullDataLoad(personnel, menu, orders);		
	}
	
	/**
 	 * Computes the weekly statistics and the statistics
 	 * for each employee and prints the results
 	 * Package-level visibility
 	 * 
 	 */
	void computeAllStats(){
		double totalGain = 0.0;
		double totalNumStars = 0.0;
		
		for(MenuDish d: menu){
			d.computeDishStats();
			totalGain += d.getGain();
			totalNumStars += d.getEvaluation();	
		}

		//MUST compute them BEFORE Emp Stats: Chef De cuisine depends on these numbers!
		WeeklyStats.setNumEmployees(personnel.size());
		WeeklyStats.setNumDishes(menu.size());
		WeeklyStats.setNumOrders(orders.size());
		WeeklyStats.setTotalGain(totalGain);
		WeeklyStats.setTotalAvgStars(totalNumStars/menu.size());  //totalNumStars is double, so the division is OK
		
		for(Employee e: personnel){
			e.computeEmpStats();			
		}

		System.out.println("\n\nEmps: " + WeeklyStats.getNumEmployees() + "\tDishes: "+WeeklyStats.getNumDishes() +"\tOrders: " + WeeklyStats.getNumOrders() + "\tTotalGain: " + WeeklyStats.getTotalGain() + "\tAvgStars: " + WeeklyStats.getTotalAvgStars());
	}
	
	/**
 	 * Creates the different types of reports
 	 * Package-level visibility
 	 */
	int createReports(String mode, String targetFolder){
		ReporterFactory reporterFactory = new ReporterFactory();
		IReportGenerator reporter = reporterFactory.createReporter(mode);
		int dishReportFlag = reporter.reportOnDishes(menu, targetFolder);
		int empsReportFlag = reporter.reportOnEmps(personnel, targetFolder);
		
		if((0 == dishReportFlag) &&(0 == empsReportFlag))
			return 0;
		else
			return -1;
	}
	
	@Override
	public int getEmployees(List<Employee> data){
		if(Objects.isNull(data))
			return -1;
		data.addAll(personnel);
		return data.size();
	}
	
	@Override
	public int getDishes(List<MenuDish> data){
		if(Objects.isNull(data))
			return -1;		
		data.addAll(menu);
		return data.size();
	}


}
