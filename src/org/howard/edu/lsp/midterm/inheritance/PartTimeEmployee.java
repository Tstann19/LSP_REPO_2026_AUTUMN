package org.howard.edu.lsp.midterm.inheritance;

/**
 * Represents a part-time employee.
 */
public class PartTimeEmployee extends Employee {

    /**
     * Constructs a new PartTimeEmployee with the given hours worked and hourly rate.
     * @param hoursWorked
     * @param hourlyRate
     */
    public PartTimeEmployee(double hoursWorked, double hourlyRate) {
        super("PART_TIME", hoursWorked, hourlyRate);
    } 

    /**
     * Calculates the pay for the part-time employee.
     * @return pay for the part-time employee
     */
    @Override 
    public double calculatePay() {
        return hoursWorked * hourlyRate;
    }
}
