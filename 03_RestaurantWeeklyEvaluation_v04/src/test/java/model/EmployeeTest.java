package model;

import static org.junit.Assert.*;

import org.junit.Test;

import model.util.EmployeeType;
import model.util.WeeklyStats;

public class EmployeeTest {
	private final EmployeeFactory factory = new EmployeeFactory();

	@Test
	public void chefUsesCurrentAverageAfterEachUpdate() {
		Employee chef = factory.createEmp("Joe", "", "Doe", "Chef");
		assertEquals(EmployeeType.CHEF, chef.getType());
		chef.addOrder(new OrderItem(1, "Soup", "Joe", 10, 4));
		chef.computeEmpStats();
		assertEquals(1600, chef.getSalary(), 0.001);
		chef.addOrder(new OrderItem(2, "Soup", "Joe", 10, 5));
		chef.computeEmpStats();
		assertEquals(1800, chef.getSalary(), 0.001);
	}

	@Test
	public void sousChefEarnsBasePlusRatingPay() {
		Employee sous = factory.createEmp("Jack", "", "Doe", "SousChef");
		assertEquals(EmployeeType.SOUS_CHEF, sous.getType());
		sous.addOrder(new OrderItem(1, "Soup", "Jack", 10, 3));
		sous.computeEmpStats();
		assertEquals(2300, sous.getSalary(), 0.001);
		sous.addOrder(new OrderItem(2, "Soup", "Jack", 10, 4));
		sous.computeEmpStats();
		assertEquals(2350, sous.getSalary(), 0.001);
	}

	@Test
	public void chefDeCuisineEarnsBonusOnlyAboveFourStars() {
		Employee head = factory.createEmp("William", "", "Doe", "ChefDeCuisine");
		assertEquals(EmployeeType.CHEF_DE_CUISINE, head.getType());
		double stars = WeeklyStats.getTotalAvgStars();
		double gain = WeeklyStats.getTotalGain();
		try {
			WeeklyStats.setTotalGain(1500);
			WeeklyStats.setTotalAvgStars(4);
			assertEquals(2000, head.computeSalary(), 0.001);
			WeeklyStats.setTotalAvgStars(4.1);
			assertEquals(2030, head.computeSalary(), 0.001);
		} finally {
			WeeklyStats.setTotalAvgStars(stars);
			WeeklyStats.setTotalGain(gain);
		}
	}

	@Test
	public void unknownRoleReturnsNull() {
		assertNull(factory.createEmp("Averell", "", "Doe", "WrongType"));
	}
}
