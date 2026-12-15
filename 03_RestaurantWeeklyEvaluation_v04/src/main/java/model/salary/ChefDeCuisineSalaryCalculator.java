package model.salary;

import model.util.WeeklyStats;

final class ChefDeCuisineSalaryCalculator implements SalaryCalculatorInterface {
	@Override
	public double calculateSalary(double evaluation) {
		double bonus = WeeklyStats.getTotalAvgStars() > 4 ? 0.02 * WeeklyStats.getTotalGain() : 0;
		return 2000 + bonus;
	}
}
