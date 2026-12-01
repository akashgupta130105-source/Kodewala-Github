package com.Collection;

import java.util.ArrayList;

public class Driver1 {
	public static void main(String []args) {
//		Crating an Array of string type
		ArrayList<String> a1= new ArrayList<>();
//		Adding elements to arraylist at the end
		a1.add("Geeks");
		a1.add("Geeks");
		
		System.out.println("Original List: " +a1);
		
//		Adding elements at the specific index 
		a1.add(1,"For");
		
		System.out.println("After adding elements at index 1: "+ a1);
		
//		Removing elements using the value
		a1.remove("Geeks");
		
		System.out.println("Elements Geeks removed: "+a1);
		
//		updating value at index 0
		a1.set(0, "GFG");
		
		System.out.println("List after updation of value:  "+ a1);
		
	}

}
