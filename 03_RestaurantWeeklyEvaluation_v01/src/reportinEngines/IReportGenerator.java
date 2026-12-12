package reportinEngines;

import java.util.ArrayList;
import dataModel.*;
/**
* <h1>IReportGenerator</h1>
* Interface which provides a contract to the clients
* regarding (a) reports for employees and (b) reports
* for dishes
*
* @version 1.0
* @since   2017-07-22
*/
public interface IReportGenerator {
	public abstract void reportOnEmps(ArrayList<Employee> personnel);
	public abstract void reportOnDishes(ArrayList<Dish> menu);
}
