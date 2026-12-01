package com.ArrayList;

import java.util.ArrayList;

public class JoinTwoClass {
	public static void main(String []args) {
		ArrayList<String> listA = new ArrayList<>();
		listA.add("Apple");
		listA.add("Banana");
		
		ArrayList<String> listB= new ArrayList<>();
		listB.add("Cherry");
		listB.add("Date");
		
		ArrayList<String> combined = new ArrayList<>();
		combined.addAll(listA);
		combined.addAll(listB);
		System.out.println("Combined = "+ combined);
	}

}
