package com.ArrayList;

import java.util.ArrayList;

public class CheckTheEmpty {
	public static void main(String []args) {
		ArrayList<Integer> numbers= new ArrayList<Integer>();
		numbers.add(1);
		numbers.add(2);
		numbers.add(3);
		System.out.println(numbers.isEmpty());
		numbers.clear();
		System.out.println(numbers.isEmpty());
		
		}

}
