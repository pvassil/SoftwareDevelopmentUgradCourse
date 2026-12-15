package model.salary;

final class SousChefSalaryCalculator implements SalaryCalculatorInterface {
	@Override
	public double calculateSalary(double evaluation) {
		return 2000 + 100 * evaluation;
	}
}
