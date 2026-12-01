package com.Blank;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;

public class Deserializaion {
	public static void main(String []args) throws IOException, ClassNotFoundException {
		FileInputStream fis=new FileInputStream("D:\\Java course\\Day 40\\Nov14\\employeeDetail.txt");
	    ObjectInputStream ois = new ObjectInputStream(fis);
	    EmployeeDetail employeeDetail =(EmployeeDetail)ois.readObject();
	    System.out.println(employeeDetail.getEmpId());
	}


}
