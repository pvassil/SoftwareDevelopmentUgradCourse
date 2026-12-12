package dataLoad;

import java.util.ArrayList;

import dataModel.*;
/**
* <h1>IFullDataLoader</h1>
* Interface responsible for reading the data from
* all input files.
*
* @version 1.0
* @since   2017-07-22
*/
public interface IFullDataLoader {
	public abstract int fullDataLoad(ArrayList<Employee> personnel, ArrayList<Dish> menu, ArrayList<Order> orders);
}
