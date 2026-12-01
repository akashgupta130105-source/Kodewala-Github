package com.ArraysLists;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.Set;

public class IdMangment {
	public static void main(String []args) {
		ArrayList<Integer>employeeIds=new ArrayList<Integer>();
		employeeIds.add(101);
		employeeIds.add(102);
		employeeIds.add(103);
		employeeIds.add(101);
		employeeIds.add(104);
		employeeIds.add(102);
		System.out.println(employeeIds);
		employeeIds.contains(103);
		if(employeeIds.contains(103)) {
			System.out.println("103 is available");
		}else {
			System.out.println("Not found");
		}
		System.out.println(employeeIds.indexOf(104));
		
		Set<Integer> uniqueIds = new LinkedHashSet<>(employeeIds);

		employeeIds.clear();
		employeeIds.addAll(uniqueIds);
		System.out.println(employeeIds);
		
	}

}
