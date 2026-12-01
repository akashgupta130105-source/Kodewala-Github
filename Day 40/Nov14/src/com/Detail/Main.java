package com.Detail;

import java.io.IOException;

public class Main {
	public static void main(String []args) throws IOException {
		EmployeeSerialization employeeSerialization = new EmployeeSerialization();
		EmployeeDetail employeeDetail = new EmployeeDetail("97464","Akash");
		employeeSerialization.serializEmoloyee(employeeDetail);
		
	}

}
