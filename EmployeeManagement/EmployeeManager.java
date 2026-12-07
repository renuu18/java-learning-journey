
package com.employees;

public class EmployeeManager {

    private String employeeManagerName;
    private Employee emp;

    // Constructor
    public EmployeeManager(String employeeManagerName, Employee emp) {
        this.employeeManagerName = employeeManagerName;
        this.emp = emp;
    }

    // Getter methods
    public String getEmployeeManagerName() {
        return employeeManagerName;
    }

    public Employee getEmp() {
        return emp;
    }

    // Setter methods
    public void setEmployeeManagerName(String employeeManagerName) {
        this.employeeManagerName = employeeManagerName;
    }

    public void setEmp(Employee emp) {
        this.emp = emp;
    }

    // Calculate employee salary based on rating
    public void calculateEmpSalary() {

        double salary = emp.getEmpSalary();
        int rating = emp.getRating();

        if (salary > 20000 && rating >= 4 && rating <= 5) {

            System.out.println("Updated Salary: " + (salary + salary * 0.20));

        } else if (salary > 30000 && rating >= 6 && rating <= 7) {

            System.out.println("Updated Salary: " + (salary + salary * 0.30));

        } else if (salary > 50000 && rating >= 8 && rating <= 9) {

            System.out.println("Updated Salary: " + (salary + salary * 0.50));

        } else {

            System.out.println("No Increment");
        }
    }
}
