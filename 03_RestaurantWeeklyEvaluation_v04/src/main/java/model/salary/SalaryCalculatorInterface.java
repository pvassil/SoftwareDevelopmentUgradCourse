package model.salary;

/**
 * Interface to materialize according to different salary calculation rules.
 * 
 * @author pvassil
 *
 */
public interface SalaryCalculatorInterface {
	/**
	 * 
	 * @param evaluation current average order rating, ignored for the chef de cuisine
	 * @return the salary for this employee role
	 */
	double calculateSalary(double evaluation);
}
