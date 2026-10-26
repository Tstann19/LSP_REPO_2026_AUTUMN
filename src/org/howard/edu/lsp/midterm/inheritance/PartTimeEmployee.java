package org.howard.edu.lsp.midterm.inheritance;

public class PartTimeEmployee extends Employee {

    public PartTimeEmployee(double hoursWorked, double hourlyRate) {
        super("PART_TIME", hoursWorked, hourlyRate);
    } 

    @Override 
    public double calculatePay() {
        return hoursWorked * hourlyRate;
    }
}
