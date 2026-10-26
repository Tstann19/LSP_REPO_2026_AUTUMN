package org.howard.edu.lsp.midterm.inheritance;

/*public class EmployeePayCalculator {
    public double calculatePay(String employeeType,
                               double hoursWorked,
                               double hourlyRate) {
        if (employeeType.equals("FULL_TIME")) {
            return hoursWorked * hourlyRate;
        }
        if (employeeType.equals("PART_TIME")) {
            return hoursWorked * hourlyRate;
        }
        if (employeeType.equals("CONTRACTOR")) {
            return hoursWorked * hourlyRate * 1.15;
        }
        return 0.0;
    }
}
 */
public class Employee {
    String employeeType;
    double hoursWorked;
    double hourlyRate;

    public Employee(String employeeType, double hoursWorked, double hourlyRate) {
        this.employeeType = employeeType;
        this.hoursWorked = hoursWorked;
        this.hourlyRate = hourlyRate;
    }

    public double calculatePay() {
        return 0.0;
    }
}
