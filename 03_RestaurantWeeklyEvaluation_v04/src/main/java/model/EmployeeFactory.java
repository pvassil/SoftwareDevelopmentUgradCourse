package model;

import model.util.EmployeeType;

/** Converts role names from employee records to model types. */
public class EmployeeFactory {
	public Employee createEmp(String fName, String mName, String lName, String type) {
		EmployeeType role = switch (type) {
			case "Chef" -> EmployeeType.CHEF;
			case "SousChef" -> EmployeeType.SOUS_CHEF;
			case "ChefDeCuisine" -> EmployeeType.CHEF_DE_CUISINE;
			default -> null;
		};
		return role == null ? null : new Employee(fName, mName, lName, role);
	}
}
