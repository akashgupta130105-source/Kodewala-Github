package com.ArrayList;

import java.util.ArrayList;

public class ReplaceElementsConditionally {
	public static void main(String []args) {
		ArrayList<Integer> numbers = new ArrayList<Integer>();
		numbers.add(5);
		numbers.add(-3);
		numbers.add(8);
		numbers.add(-1);
		numbers.add(0);
		numbers.add(-7);
		for(int i=0; i<numbers.size(); i++) {
			if(numbers.get(i)< 0) {
				numbers.set(i, 0);
			}
		}
		System.out.println("Result = " + numbers);
	}

}
