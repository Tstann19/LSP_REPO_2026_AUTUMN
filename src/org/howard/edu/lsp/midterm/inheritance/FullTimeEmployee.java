package org.howard.edu.lsp.midterm.inheritance;

public class FullTimeEmployee extends Employee {

    public FullTimeEmployee(double hoursWorked, double hourlyRate) {
        super("FULL_TIME", hoursWorked, hourlyRate);
    }

    @Override 
    public double calculatePay() {
        if (hoursWorked <= 40) {
            return hoursWorked * hourlyRate;
        } else {
            return (40 * hourlyRate) + ((hoursWorked - 40) * hourlyRate * 1.5);
        }
    }
}
