package org.howard.edu.lsp.midterm.inheritance;

/**
 * Represents a generic employee. This class is intended to be extended by specific types of employees.
 * Employee
 */
public class Employee {
    String employeeType;
    double hoursWorked;
    double hourlyRate;

    /**
     * Constructs a new Employee with the given type, hours worked, and hourly rate.
     * @param employeeType
     * @param hoursWorked
     * @param hourlyRate
     */
    public Employee(String employeeType, double hoursWorked, double hourlyRate) {
        this.employeeType = employeeType;
        this.hoursWorked = hoursWorked;
        this.hourlyRate = hourlyRate;
    }

    /**
    * Calculates the pay for the employee. This method should be overridden by subclasses.
    * @return pay for the employee
    */
    public double calculatePay() {
        return 0.0;
    }
}
