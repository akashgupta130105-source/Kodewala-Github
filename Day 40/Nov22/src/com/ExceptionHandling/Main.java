package com.ExceptionHandling;

public class Main {
	public static void main(String []args) {
		EmployeeService employeeService= new EmployeeService();
		try {
			 employeeService.registerEmployee(15,-500);
		} catch (InvalidAgeException  e) {
			
			System.out.println(e.getMessage());
		}catch(InvalidSalaryException e) {
			System.out.println(e.getMessage());
		}
		
	}

}
