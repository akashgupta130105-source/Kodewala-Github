package com.Array;

import java.util.ArrayList;

public class ArrayListPract {
	public static void main(String []args) {
		ArrayList<Integer> list1 = new ArrayList<>();
		list1.add(10);
		list1.add(20);
		ArrayList<Integer>list2 = new ArrayList<>(list1);
		System.out.println(list2);
	}

}
