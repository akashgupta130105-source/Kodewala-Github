package com.EmployeeSalaryProcessing;

public class EmployeeSalary {
	public double processSalary(double salary)throws EmployeeSalaryLimitExceededException{
		if(salary<=0) {
			throw new IllegalArgumentException("Invalid salary");
		}
		if(salary>100000) {
			throw new EmployeeSalaryLimitExceededException(" Salary limit exceeded");
		}
		System.out.println("Salary processed");
		return salary;
	}

}
