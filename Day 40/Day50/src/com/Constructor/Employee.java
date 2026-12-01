package com.Constructor;

public class Employee {
	int employeeId;
	String employeeName;
	String department;
	double salary;
	public Employee(int employeeId, String employeeName, String department, double salary) {
		
		this.employeeId = employeeId;
		this.employeeName = employeeName;
		this.department = department;
		this.salary = salary;
	}
	public void displayEmployeeDetails() {
		System.out.println("Employee ID: "+employeeId);
		System.out.println("Employee Name: "+employeeName);
		System.out.println("Department: "+department);
		System.out.println("Salary: "+salary);
	}

}
