package controller;

import java.util.List;

import model.Employee;
import model.MenuDish;

/**
 * * <h1>IMainEngine</h1>
 * Interface which provides a contract to the clients regarding 
 * (a) the assessment of the restaurant, and, 
 * (b) getting the details of the data
 * 
 * @version 1.0
 * @since   2026-11-30
 * @author pvassil
 *
 */
public interface IMainController {

	/**
 	 * Performs: 
 	 * (a) the load of the input files, 
 	 * (b) the computation of the statistics  
 	 * (c) computes the weekly statistics and the statistics
 	 *     for each employee and 
 	 * (d) the creation the respective reports
 	 * 
 	 */
	default void performRestaurantAssessment() {
		performRestaurantAssessment("./src/main/resources/output");
	}

	/** Runs the assessment and writes both report formats to an existing folder. */
	void performRestaurantAssessment(String targetFolder);
	
	/**
	 * Accepts an Observable List of Employees and fills it
	 *  
	 * @param data an Observable List of Employees
	 * @return the size of the list, if all is OK, -1 otherwise
	 */
	public int getEmployees(List<Employee> data);

	/**
	 * Accepts an Observable List of Dishes and fills it
	 *  
	 * @param data an Observable List of Dishes
	 * @return the size of the list, if all is OK, -1 otherwise
	 */
	public int getDishes(List<MenuDish> data);
}
