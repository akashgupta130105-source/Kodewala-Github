package com.ArrayList;

import java.util.ArrayList;

public class ArrayListts {
	//creating a container(Box) so that i can store String object
	public static void main(String []args) {
		ArrayList<String> cities = new ArrayList<String>();
		cities.add("Bangalore");
		cities.add("Mysore");
		cities.add("HYD");
		cities.add("Ahm");
		cities.add("DL");
		cities.add("Mumbai");
//		this case it be a best a case because in this time we access 
		System.out.println(cities.get(1));
		System.out.println(cities.get(4));
//		this case is also a worst case
		cities.add(3, "GGN");//removing an element from 3rd index
//		in this case it be a worst case because in this time we insert in the middle
		cities.remove(3);//worst
		cities.remove(5);//best
	
//		this is the best case because this time things not disturb in this case
		cities.remove(4);//best
		System.out.println(cities);
	}

}
