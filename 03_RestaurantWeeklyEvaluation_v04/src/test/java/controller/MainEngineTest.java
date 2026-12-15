package controller;

import static org.junit.Assert.*;

import java.io.File;
import java.util.List;
import java.util.ArrayList;

import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;
import org.junit.Rule;
import org.junit.rules.TemporaryFolder;

import model.MenuDish;
import model.util.WeeklyStats;
import model.Employee;


public class MainEngineTest {
	
	private MainEngine mainEngine;

	@Rule
	public TemporaryFolder output = new TemporaryFolder();
	
	@BeforeClass
	public static void setUpBeforeClass() throws Exception {
	
	}

	@Before
	public void setUp() throws Exception {
		try{
			mainEngine  = new MainEngine("./src/test/resources/input/" + "employees_test.txt", 
					"./src/test/resources/input/" + "dishes_test.txt", 
					"./src/test/resources/input/" + "orders_test.txt");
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
		List<MenuDish> dishes = new ArrayList<MenuDish>();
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
		File folder = output.getRoot();
		mainEngine.performRestaurantAssessment(folder.getPath());

		assertTrue(new File(folder, "empReport.txt").length() > 0);
		assertTrue(new File(folder, "dishReport.txt").length() > 0);
		assertTrue(new File(folder, "Emps.html").length() > 0);
		assertTrue(new File(folder, "Dishes.html").length() > 0);
	}

}
