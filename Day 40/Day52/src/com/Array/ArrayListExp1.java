package com.Array;

import java.util.ArrayList;

public class ArrayListExp1 {
	public static void main(String []args) {
//		default capacity : 10;
		ArrayList<String> list = new ArrayList<String>(100);
		list.add("Banglore");
		list.add("Chennai");
		list.add("Mysore");
		list.add("Hyderabad");
		list.add("Delhi");
		
		list.add("Banglore");
		list.add("Chennai");
		list.add("Mysore");
		list.add("Hyderabad");
		list.add("Delhi");
		
		list.add("jaipur");
		
		System.out.println(list);
		
		
		
		
	}

}
