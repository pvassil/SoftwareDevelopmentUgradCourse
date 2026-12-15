package model.salary;

final class ChefSalaryCalculator implements SalaryCalculatorInterface {
	@Override
	public double calculateSalary(double evaluation) {
		return 400 * evaluation;
	}
}
