package com.ArrayList;

import java.util.ArrayList;
import java.util.Collections;

public class SortElements {
	public static void main(String []args) {
		ArrayList<Integer> numbers= new ArrayList<Integer>();
		numbers.add(5);
		numbers.add(3);
		numbers.add(8);
		numbers.add(1);
		numbers.add(9);
		Collections.sort(numbers);
		System.out.println("Ascending = "+ numbers);
		Collections.sort(numbers, Collections.reverseOrder());
		System.out.println("Descnding = "+ numbers);
	}

}
