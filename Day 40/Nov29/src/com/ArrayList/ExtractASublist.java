package com.ArrayList;

import java.util.ArrayList;
import java.util.List;

public class ExtractASublist {
	public static void main(String []args) {
		ArrayList<Integer> numbers= new ArrayList<Integer>();
		numbers.add(10);
		numbers.add(20);
		numbers.add(30);
		numbers.add(40);
		numbers.add(50);
		numbers.add(60);
		numbers.add(70);
		numbers.add(80);
		
		List<Integer> sublist = new ArrayList<>(numbers.subList(2, 7));
		System.out.println("Sublist = "+ sublist);
	}

}
