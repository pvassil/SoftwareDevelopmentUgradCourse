package model.salary;

import model.util.EmployeeType;

public final class SalaryCalculatorFactory {
	private SalaryCalculatorFactory() {}

	public static SalaryCalculatorInterface create(EmployeeType type) {
		return switch (type) {
			case CHEF -> new ChefSalaryCalculator();
			case SOUS_CHEF -> new SousChefSalaryCalculator();
			case CHEF_DE_CUISINE -> new ChefDeCuisineSalaryCalculator();
		};
	}
}
