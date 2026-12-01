package com.Collection;

import java.util.ArrayList;

public class EmployeeMgmgt {
	public static void main(String []args) {
		ArrayList<Integer> employeeIds = new ArrayList<>();
		employeeIds.add(101);
		employeeIds.add(102);
		employeeIds.add(103);
		employeeIds.add(104);
		employeeIds.add(105);
		
//		print all employeeIds
		System.out.println(employeeIds);
//		Remove employee ID 103
		employeeIds.remove(2);
//		check whether employeeIds 103 exist
		System.out.println(employeeIds.contains(103));
//		print the total numbers of employees

//		Add employee ID 106 at index
		employeeIds.add(2, 106);
		System.out.println(employeeIds);
		System.out.println("Total employee: "+ employeeIds.size());
		
		
	}

}
