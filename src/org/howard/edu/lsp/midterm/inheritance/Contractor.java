package org.howard.edu.lsp.midterm.inheritance;

/**
 * Represents a contractor employee.
 */
public class Contractor extends Employee {

    /**
     * Constructs a new Contractor with the given hours worked and hourly rate.
     * @param hoursWorked
     * @param hourlyRate
     */
    public Contractor(double hoursWorked, double hourlyRate) {
        super("CONTRACTOR", hoursWorked, hourlyRate);
    }
    
    /**
     * Calculates the pay for the contractor, including a 15% bonus.
     * @return pay for the contractor
     */
    @Override 
    public double calculatePay() {
        return hoursWorked * hourlyRate * 1.15;
    }
}
