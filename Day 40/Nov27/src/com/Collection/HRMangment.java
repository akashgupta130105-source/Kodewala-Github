package com.Collection;

import java.util.ArrayList;

public class HRMangment {
	public static void main(String []args) {
		ArrayList<Integer> employeeIds = new ArrayList<Integer>();
		employeeIds.add(101);
		employeeIds.add(102);
		employeeIds.add(103);
		employeeIds.add(104);
		employeeIds.add(105);
		employeeIds.add(106);
//		Add a new employee with ID 107
		employeeIds.add(107);
//		check whether employee ID 103 exists
		System.out.println(employeeIds.contains(103));
//		Remove employee Id 104
		employeeIds.remove(3);
//		find the second highest employee Ids
		
	}

}
