package com.ArrayList;

import java.util.ArrayList;

public class Driver1 {
	public static void main(String []args) {
//		creating a container (box) so that i can store String objects
		ArrayList<String> cities = new ArrayList<String>();
		cities.add("Banglore");
		cities.add("Mysore");
		cities.add("Mumbai");
		cities.add("DL");
		cities.add("HYD");
		cities.add("CH");
		System.out.println(cities);
		cities.remove(3);
//		this is the worst case because it disturb the elements 
		System.out.println(cities);
//		this is the best case because it not disturb the elements or its the end elements
		cities.remove(4);
//		this is the best case because it not disturb the elements or its the end elements
		System.out.println(cities);
		cities.remove(3);
		System.out.println(cities);
		}

}
