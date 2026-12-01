package com.ArrayList;

import java.util.ArrayList;
import java.util.Collections;

public class ShufflesAList {
	public static void main(String []args) {
		ArrayList<Integer> numbers = new ArrayList<Integer>();
		numbers.add(1);
		numbers.add(2);
		numbers.add(3);
		numbers.add(4);
		numbers.add(5);
		System.out.println(numbers);
		Collections.shuffle(numbers);
		System.out.println(numbers);
		Collections.shuffle(numbers);
		System.out.println(numbers);
	}

}
