package com.EmployeeSalaryProcessing;

public class Main {
	public static void main(String []args)  {
		EmployeeSalary employeeSalary =new EmployeeSalary();
		try {
			double result =employeeSalary.processSalary(100000);
			System.out.println("This month employee salary: "+result);
		} catch (EmployeeSalaryLimitExceededException e) {
			System.out.println(e.getMessage());
		} catch(IllegalArgumentException e) {
		    System.out.println(e.getMessage());	
		}
	}

}
