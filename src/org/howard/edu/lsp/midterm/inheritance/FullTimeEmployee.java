package org.howard.edu.lsp.midterm.inheritance;

/**
 * Represents a full-time employee.
 * FullTimeEmployee
 */
public class FullTimeEmployee extends Employee {

    /**
     * Constructs a new FullTimeEmployee with the given hours worked and hourly rate.
     * @param hoursWorked
     * @param hourlyRate
     */
    public FullTimeEmployee(double hoursWorked, double hourlyRate) {
        super("FULL_TIME", hoursWorked, hourlyRate);
    }

    /**
     * Calculates the pay for the full-time employee, including overtime pay for hours worked over 40.
     * @return pay for the full-time employee
     */
    @Override 
    public double calculatePay() {
        if (hoursWorked <= 40) {
            return hoursWorked * hourlyRate;
        } else {
            return (40 * hourlyRate) + ((hoursWorked - 40) * hourlyRate * 1.5);
        }
    }
}
