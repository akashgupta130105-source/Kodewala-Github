package com.ArrayList;

import java.util.ArrayList;
import java.util.Arrays;

public class ArrayListToArrayConversion {
	public static void main(String []args) {
		ArrayList<Integer> numbers = new ArrayList<Integer>();
		
		numbers.add(1);
		numbers.add(2);
		numbers.add(3);
		numbers.add(4);
		Integer[] array = numbers.toArray(new Integer[0]);
		System.out.println("Array= "+ Arrays.toString(array));
		
	}

}
