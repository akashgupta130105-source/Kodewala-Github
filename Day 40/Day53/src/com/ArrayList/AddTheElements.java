package com.ArrayList;

import java.util.ArrayList;

public class AddTheElements {
	public static void main(String []args) {
		ArrayList<Integer> numbers= new ArrayList<Integer>();
		numbers.add(20);
		numbers.add(30);
		numbers.add(40);
		System.out.println(numbers);
		numbers.add(0,10);
		System.out.println(numbers);
	}

}
