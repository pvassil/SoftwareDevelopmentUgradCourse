package reporting;

import java.io.File;


import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.PrintWriter;

import java.util.List;
import java.util.Objects;

import model.MenuDish;
import model.Employee;

/**
* <h1>ReportGeneratorForFiles</h1>
* Responsible for saving the restaurant statistics 
* in plain text format
*
* Observe that the class has package-private visibility:
* clients should only use the public Interface for work-to-be-done
* and the factory for object creation
* 
* The class is final: cannot be subclassed; if need, create a new v. of the class
* and exploit the factory for its generation
* 
* @version 1.0
* @since   2017-07-22
*/
 final class ReportGeneratorForFiles implements IReportGenerator {

	/**
 	 * Saves the statistics for the employees
 	 * 
 	 * @param personnel: list of employees
 	 * @param targetFolder existing folder for the report
 	 * @return 0 if all goes well, a negative number if sth goes wrong
 	 */
	@Override
	public int reportOnEmps(List<Employee> personnel, String targetFolder){
		if(Objects.isNull(personnel) || targetFolder == null) {
			System.err.println("ReportGeneratorForFiles: null object in report for Emps");
			return -1;
		}

		PrintWriter outputStream = null;
		File outputFileName = new File(targetFolder, "empReport.txt");

		//Opening files for read and write, checking exception
		try {
			outputStream = new PrintWriter(new FileOutputStream(outputFileName));
		} catch (FileNotFoundException e) {
			System.err.println("Problem opening Emp report.");
			return -1;
			//System.exit(0);
		}

		for(Employee e: personnel){
			outputStream.println(e.getShortReport());
		}
		
		outputStream.close();
		return 0;
	}
	
	/**
 	 * Saves the statistics for the dishes
 	 * 
 	 * @param menu: list of dishes
 	 * @param targetFolder existing folder for the report
 	 * @return 0 if all goes well, a negative number if sth goes wrong 
 	 */
	@Override
	public int reportOnDishes(List<MenuDish> menu, String targetFolder){
		if(Objects.isNull(menu) || targetFolder == null) {
			System.err.println("ReportGeneratorForFiles: null object in report for Dishes");
			return -1;
		}
		PrintWriter outputStream = null;
		File outputFileName = new File(targetFolder, "dishReport.txt");

		//Opening files for read and write, checking exception
		try {
			outputStream = new PrintWriter(new FileOutputStream(outputFileName));
		} catch (FileNotFoundException e) {
			System.err.println("Problem opening Dish report.");
			return -1;
			//System.exit(0);
		}

		for(MenuDish d: menu){
			outputStream.println(d.getShortReport());
		}
		
		outputStream.close();
		return 0;
	}

}
