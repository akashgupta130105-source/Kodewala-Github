package com.PayrollMangment;

public class Main {
	public static void main(String []args)
	{
		Employee employee= new Employee("Rahul", 25, 101, 45000, "IT");
		employee.displayDetails();
		Employee employee1= new Employee("Akash", 24, 102, 100000, "IT");
		employee1.displayDetails();
		
	}
}
