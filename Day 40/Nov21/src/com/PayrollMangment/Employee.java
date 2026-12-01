package com.PayrollMangment;

public class Employee extends Person{
	int employeeId;
	double salary;
	String department;
	public Employee(String name, int age, int employeeId, double salary, String department) {
		super(name, age);
		this.employeeId = employeeId;
		this.salary = salary;
		this.department = department;
		if(salary<=0) {
			throw new IllegalArgumentException("Salary is not be negaitive or zero");
		}
	}
	public void displayDetails() {
		System.out.println("Name: "+name);
		System.out.println("Age: "+age);
		System.out.println("Employee ID: "+employeeId);
		System.out.println("Salary: "+salary);
		System.out.println("Department: "+department);
	}
	
}


