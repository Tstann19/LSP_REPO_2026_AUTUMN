package org.howard.edu.lsp.midterm.inheritance;

public class Contractor extends Employee {

    public Contractor(double hoursWorked, double hourlyRate) {
        super("CONTRACTOR", hoursWorked, hourlyRate);
    }
    
    @Override 
    public double calculatePay() {
        return hoursWorked * hourlyRate * 1.15;
    }
}
