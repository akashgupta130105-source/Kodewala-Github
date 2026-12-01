package com.EmployeeSalaryProcessing;

public class EmployeeSalaryLimitExceededException extends Exception {
	
	private static final long serialVersionUID = 1L;

	public EmployeeSalaryLimitExceededException(String msg) {
		super(msg);
	}

}
