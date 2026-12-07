
package com.employees;

public class Employee {

    private int empId;
    private String name;
    private double empSalary;
    private int rating;

    // Constructor
    public Employee(int empId, String name, double empSalary, int rating) {
        this.empId = empId;
        this.name = name;
        this.empSalary = empSalary;
        this.rating = rating;

        System.out.println("Employee account created successfully");
    }

    // Getter methods
    public int getEmpId() {
        return empId;
    }

    public String getEmpName() {
        return name;
    }

    public double getEmpSalary() {
        return empSalary;
    }

    public int getRating() {
        return rating;
    }

    // Setter methods
    public void setEmpId(int empId) {
        this.empId = empId;
    }

    public void setEmpName(String name) {
        this.name = name;
    }

    public void setEmpSalary(double empSalary) {
        this.empSalary = empSalary;
    }

    public void setRating(int rating) {
        this.rating = rating;
    }

    // Display employee details
    public void getDetails() {
        System.out.println("Employee ID: " + this.empId);
        System.out.println("Employee Name: " + this.name);
        System.out.println("Employee Salary: " + this.empSalary);
        System.out.println("Employee Rating: " + this.rating);
    }
}
