package tests;

import static org.junit.Assert.*;

import java.util.List;
import java.util.ArrayList;

import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;

import dataModel.Dish;
import dataModel.Employee;
import dataModel.WeeklyStats;
import mainEngine.MainEngine;


public class MainEngineTest {
	
	private MainEngine mainEngine;
	
	@BeforeClass
	public static void setUpBeforeClass() throws Exception {
	
	}

	@Before
	public void setUp() throws Exception {
		try{
			mainEngine  = new MainEngine("./input/employees_test.txt", "./input/dishes_test.txt", "./input/orders_test.txt");
		}
		catch(NullPointerException e) {
			System.err.println("Cannot create main engine due to the absence of input files, exiting!");
			System.exit(0);
		}
	}
	@Test
	public final void testLoadAllData() {
		mainEngine.loadAllData();
		List<Employee> emps = new ArrayList<Employee>();
		List<Dish> dishes = new ArrayList<Dish>();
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
