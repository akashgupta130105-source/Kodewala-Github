package com.Collection;

import java.util.ArrayList;
import java.util.Collection;

public class Driver {
	public static void main(String []args) {
//		Create a collection using Arraylist
		Collection<String> fruits = new ArrayList<>();
//		Add elements
		fruits.add("Apple");
		fruits.add("Mango");
		fruits.add("Banana");
//		Remove an elements
		fruits.remove("Banana");
		System.out.println("After Remove1: " + fruits);
		System.out.println("Contains apple: "+ fruits.contains("Apple"));
		System.out.println("Size: "+ fruits.size());
//		Iterate over elements
		for(String fruit : fruits) {
			System.out.println(fruit);
		}
	}

}
