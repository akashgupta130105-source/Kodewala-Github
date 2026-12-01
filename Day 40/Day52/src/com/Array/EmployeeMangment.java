package com.Array;

import java.util.ArrayList;

public class EmployeeMangment {
	public static void main(String []args) {
		ArrayList<Integer> employeeIds= new ArrayList<Integer>();
		employeeIds.add(101);
		employeeIds.add(102);
		employeeIds.add(103);
		employeeIds.add(104);
		employeeIds.add(105);
		for(int i=0; i<employeeIds.length-1; i++) {
			System.out.println(employeeIds.get(i));
		}
		

		employeeIds.remove(2);
		System.out.println(employeeIds);

		}
}
