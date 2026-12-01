package com.ExceptionHandling;

public class EmployeeService {
	public void registerEmployee(int age, double salary)throws InvalidAgeException ,InvalidSalaryException{
		if(age<18) {
			throw new InvalidAgeException("InvalidAgeException");
		}
		if(salary<=0) {
			throw new InvalidSalaryException("InvalidSalaryExcption");
		}
		System.out.println("Registration successful");
	}

}
