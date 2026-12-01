package com.Array;

import java.util.ArrayList;
import java.util.Arrays;

public class ArrayListPrac2 {
	public static void main(String []args) {
		ArrayList<Integer>list1 = 
				new ArrayList<>(Arrays.asList(10,20 ,30,40));
		ArrayList<Integer> list2 =
				new ArrayList<>(Arrays.asList(20,40));
		list1.retainAll(list2);
		System.out.println(list1);
	}

}
