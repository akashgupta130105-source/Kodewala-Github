package com.Array;

import java.util.ArrayList;

public class ArrayListPrac1 {
	public static void main(String []args) {
		ArrayList<Integer>numbers = new ArrayList<>();
		numbers.add(10);
		numbers.add(20);
		numbers.add(10);
		numbers.add(30);
		numbers.add(25);
		numbers.add(15);
		System.out.println(numbers.indexOf(10));
		
		
//		numbers.removeIf(n->n% 2==0);
//		System.out.println(numbers);
		
	}

}
