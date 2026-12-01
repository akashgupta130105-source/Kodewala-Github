package com.Detail;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;

public class EmployeeSerialization {
	public void serializEmoloyee(EmployeeDetail employeeDetail) throws IOException {
		FileOutputStream fos= new FileOutputStream("employeeDetail.txt");
		ObjectOutputStream oos=new ObjectOutputStream(fos);
		oos.writeObject(employeeDetail);
		oos.close();
	}

}
