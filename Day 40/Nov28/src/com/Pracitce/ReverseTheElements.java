package com.Pracitce;

import java.util.ArrayList;
import java.util.Collections;

public class ReverseTheElements {
	public static void main(String []args) {
		ArrayList<Integer> numbers = new ArrayList<Integer>();
		numbers.add(1);
		numbers.add(2);
		numbers.add(3);
		numbers.add(4);
		numbers.add(5);
		System.out.println("Original numbers = "+numbers);
		int left = 0;
		int right= numbers.size()-1;
		while(left<right) {
			int temp = numbers.get(left);
			numbers.set(left, numbers.get(right));
			numbers.set(right, temp);
			left++;
			right--;
			
		}
		System.out.println("Reversed = "+ numbers);
		Collections.sort(numbers);
		System.out.println("This is sorted in an Ascending =" + numbers);
		Collections.sort(numbers, Collections.reverseOrder());
		System.out.println("This is sorted in an Dscending = " + numbers);
	}

}
