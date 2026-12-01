package com.ArraysLists;

import java.util.ArrayList;
import java.util.Collections;

public class EmployeeSalary {
	public static void main(String []args) {
		ArrayList<Integer> salaries=new ArrayList<Integer>();
		salaries.add(25000);
		salaries.add(45000);
		salaries.add(30000);
		salaries.add(60000);
		salaries.add(45000);
		salaries.add(55000);
		System.out.println(salaries);

		int max=Collections.max(salaries);
		System.out.println(max);
	    
	}

}
