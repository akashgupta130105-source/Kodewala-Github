package com.ArraysLists;

import java.util.ArrayList;

public class StudentMarks {
	public static void main(String []args) {
		ArrayList<Integer> marks=new ArrayList<Integer>();
		marks.add(70);
		marks.add(85);
		marks.add(90);
		marks.add(65);
		marks.add(80);
		System.out.println(marks);
		marks.set(1,95);
		System.out.println(marks);
		marks.remove(3);
		System.out.println(marks);
		System.out.println("Total students! "+marks.size());
	}

}
