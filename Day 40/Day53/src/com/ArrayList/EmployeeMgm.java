package com.ArrayList;

import java.util.ArrayList;

public class EmployeeMgm {
	public static void main(String []args) {
		ArrayList<Integer> employeeIds= new ArrayList<Integer>();
		employeeIds.add(101);
		employeeIds.add(102);
		employeeIds.add(103);
		employeeIds.add(104);
		employeeIds.add(105);
		System.out.println(employeeIds);
		employeeIds.remove(Integer.valueOf(103));
		System.out.println(employeeIds);
		
		System.out.println(employeeIds.size());
	}

}
