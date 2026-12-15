package model;

import java.util.ArrayList;

import model.salary.SalaryCalculatorInterface;
import model.util.EmployeeType;
import model.salary.SalaryCalculatorFactory;

public class Employee {
	private final String firstName;
	private final String middleName;
	private final String lastName;
	private final EmployeeType type;
	private final SalaryCalculatorInterface salaryCalculator;
	private final ArrayList<OrderItem> orders = new ArrayList<>();
	private double salary;
	private double evaluation;

	public Employee(String fName, String mName, String lName, EmployeeType type) {
		firstName = fName;
		middleName = mName;
		lastName = lName;
		this.type = type;
		salaryCalculator = SalaryCalculatorFactory.create(type);
	}

	public EmployeeType getType() {
		return type;
	}

	public double computeSalary() {
		salary = salaryCalculator.calculateSalary(evaluation);
		return salary;
	}

	public void addOrder(OrderItem o){
		orders.add(o);
	}

	/**
 	 * Computes the statistics for an employee
 	 * 
 	 * @return the number of orders
 	 */
	public int computeEmpStats(){
		double sumStars = 0.0;
		int count = 0;
		
		if (orders.isEmpty() == false){
			for (OrderItem o: orders){
				count++;
				sumStars += o.getStars();
			}
		}
		evaluation = sumStars /  (count);
		computeSalary();
		return count;
	}
	
	/**
 	 * 
 	 * @return a short report regarding the employee
 	 */
	public String getShortReport(){
		return getName() + "\t NumOrders: " + orders.size() + "\t Stars: " + evaluation + "\t Salary: " + salary;
	}
	//intentionally just the first name
	public String getName(){
		return firstName;
	}
	public double getSalary() {
		return salary;
	}
	public double getEvaluation() {
		return evaluation;
	}
	public int getNumberOfOrders(){
		return orders.size();
	}


	@Override
	public String toString() {
		return "Employee [firstName=" + firstName + ", middleName=" + middleName + ", lastName=" + lastName + ", type="
				+ type + ", salary=" + salary + ", evaluation=" + evaluation + "]";
	}
}
