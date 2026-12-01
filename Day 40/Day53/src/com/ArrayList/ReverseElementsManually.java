package com.ArrayList;

import java.util.ArrayList;

public class ReverseElementsManually {
	public static void main(String []args) {
		ArrayList<Integer> numbers = new ArrayList<Integer>();
		numbers.add(1);
		numbers.add(2);
		numbers.add(3);
		numbers.add(4);
		numbers.add(5);
		System.out.println(numbers.get(3));
		int left = 0;
		int right = numbers.size()-1;
		while(left <right) {
			int temp = numbers.get(left);
			numbers.set(left, numbers.get(right));
			numbers.set(right, temp);
			left++;
			right--;
		}
		System.out.println("Reversed= "+numbers);
		
	}

}
