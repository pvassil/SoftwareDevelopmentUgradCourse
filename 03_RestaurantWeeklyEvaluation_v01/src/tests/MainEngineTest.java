package tests;

import static org.junit.Assert.*;

import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;

import dataModel.Dish;
import dataModel.Employee;
import dataModel.WeeklyStats;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import mainEngine.MainEngine;


public class MainEngineTest {
	
	private MainEngine mainEngine;
	
	@BeforeClass
	public static void setUpBeforeClass() throws Exception {
	
	}

	@Before
	public void setUp() throws Exception {
		mainEngine  = new MainEngine("./input/employees_test.txt", "./input/dishes_test.txt", "./input/orders_test.txt");
	}
	@Test
	public final void testLoadAllData() {
		mainEngine.loadAllData();
		ObservableList<Employee> emps = FXCollections.observableArrayList();
		ObservableList<Dish> dishes = FXCollections.observableArrayList();
		mainEngine.getDishes(dishes);
		mainEngine.getEmployees(emps);
		assertEquals(emps.size(), 2);
		assertEquals(dishes.size(), 4);
	}
	
	@Test
	public final void testComputeAllStats() {
		mainEngine.loadAllData();
		mainEngine.computeAllStats();
		
		assertEquals(WeeklyStats.getNumEmployees(), 2);
		assertEquals(WeeklyStats.getNumDishes(), 4);
		assertEquals(WeeklyStats.getNumOrders(), 4);
		assertEquals(WeeklyStats.getTotalGain(), 11.5, 2);
		assertEquals(WeeklyStats.getTotalAvgStars(), 4.25, 2);
	}

	@Test
	public final void testCreateReports() {
		//fail("Not yet implemented"); // TODO
	}

}
