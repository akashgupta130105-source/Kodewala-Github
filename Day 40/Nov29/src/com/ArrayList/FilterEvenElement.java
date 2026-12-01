package com.ArrayList;

import java.util.ArrayList;

public class FilterEvenElement {
	public static void keepEvens(ArrayList<Integer> numbers) {
//	numbers.removeIf(numbers - numbers % 2 != 0);
}
	public static void main(String []args) {
		ArrayList<Integer> numbers = new ArrayList<>();
		
		numbers.add(1);
		numbers.add(2);
		numbers.add(3);
		numbers.add(4);
		numbers.add(5);
		numbers.add(6);
		numbers.add(7);
		numbers.add(8);
//		KeepEvens.(numbers);
		System.out.println("Result = "+ numbers);
	}

}
