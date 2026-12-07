
package com.employees;

public class EmployeeMain {

    public static void main(String[] args) {

      
        Employee emp = new Employee(1, "Renu", 900000.0, 5);

       
        EmployeeManager manager = new EmployeeManager("Surendra", emp);

        
        emp.getDetails();

        manager.calculateEmpSalary();
    }
}
